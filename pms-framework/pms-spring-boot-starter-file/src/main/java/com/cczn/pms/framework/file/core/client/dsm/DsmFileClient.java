package com.cczn.pms.framework.file.core.client.dsm;

import static cn.hutool.http.webservice.SoapUtil.createClient;

import clients.DsmFileStationClient;
import com.cczn.pms.framework.file.core.client.AbstractFileClient;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;
import requests.DsmAuth;
import responses.Response;
import responses.filestation.action.DsmCreateFolderResponse;
import responses.filestation.lists.DsmListFolderResponse;
import responses.filestation.transfert.DsmDownloadStreamResponse;
import responses.filestation.transfert.DsmUploadResponse;

@Slf4j
public class DsmFileClient extends AbstractFileClient<DsmFileClientConfig> {

    private DsmFileStationClient client;

    public DsmFileClient(Long id, DsmFileClientConfig config) {
      super(id, config);
    }

    @Override
    protected void doInit() {
      getClient();
    }

    public synchronized DsmFileStationClient getClient() {
      long currentTime = System.currentTimeMillis();
      if (client == null || (currentTime - config.getLastLoginTime()) / 1000 > config.getSidRefreshInterval()) {
        log.info("SID expired or client not initialized, attempting to re-login...");
        this.client = login();
      }
      return client;
    }

    private DsmFileStationClient login() {
      DsmAuth dsmAuth = DsmAuth.of(config.getHost(), config.getPort(), config.getUsername(), config.getPassword());
      DsmFileStationClient client = DsmFileStationClient.login(dsmAuth);
      if (client.getDsmAuth().getSid() != null || !client.getDsmAuth().getSid().trim().isEmpty()){
        log.info("DsmFileStationClient init success");
        //this.client = client;
        config.setLastLoginTime(System.currentTimeMillis()); // Initialize lastLoginTime on successful login
        return client;
      }

      log.error("Failed to initialize DsmFileStationClient");
      return null;
    }

    @Override
    public String upload(byte[] content, String path, String type) throws Exception {

      DsmFileStationClient dsmFileStationClient = ensureClient();

      String dir = createDirectoryIfNotExists();
      Response<DsmUploadResponse> dsmUploadRequest = dsmFileStationClient.upload(dir, new ByteArrayInputStream(content), path).call();

      if (!dsmUploadRequest.isSuccess()) {
        throw new RuntimeException("Failed to upload file: " + dsmUploadRequest.getError().toString());
      }

      return super.formatFileUrl(config.getDomain(), path);
    }

    @Override
    public void delete(String path) throws Exception {

      DsmFileStationClient dsmFileStationClient = ensureClient();

      String filePath = config.getDestinationPath() + config.getBucket() + path;

      dsmFileStationClient.simpleDelete(filePath);

    }

    @Override
    public byte[] getContent(String path) throws Exception {

      DsmFileStationClient dsmFileStationClient = ensureClient();

      //目标文件地址
      String filePath = buildDirectoryPath() + "/" + path;

      Response<DsmDownloadStreamResponse> dsmDownloadResponseResponse = dsmFileStationClient.download(filePath, config.getDestinationTempPath()).call();
      if (!dsmDownloadResponseResponse.isSuccess()) {
        throw new RuntimeException("Failed to download file: " + dsmDownloadResponseResponse.getError().toString());
      }

      ByteArrayOutputStream outStream = new ByteArrayOutputStream();

      try {
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = dsmDownloadResponseResponse.getData().getInputStream().read(buffer)) != -1) {
          outStream.write(buffer, 0, bytesRead);
        }
        outStream.flush();
      } catch (IOException e) {
        return new byte[0];
      }
      return outStream.toByteArray();
    }


    private String createDirectoryIfNotExists() {

      if (!isFolderExists(buildDirectoryPath())) {
        createFolder(config.getDestinationPath(), config.getBucket());
      }

      return buildDirectoryPath();
    }


    private String buildDirectoryPath() {
      return config.getDestinationPath() + config.getBucket();
    }

    private boolean isFolderExists(String path) {

      DsmFileStationClient dsmFileStationClient = ensureClient();

      Response<DsmListFolderResponse> response = dsmFileStationClient.ls(path).call();
      return response.isSuccess();
    }

    private void createFolder(String parentPath, String newFolderName) {

      DsmFileStationClient dsmFileStationClient = ensureClient();

      Response<DsmCreateFolderResponse> response = dsmFileStationClient.createFolder(parentPath, newFolderName).forceCreateParentFolder(true).call();
      if (!response.isSuccess()) {
        throw new RuntimeException("Failed to create folder: " + response.getError().toString());
      }
    }


    private DsmFileStationClient ensureClient() {
      DsmFileStationClient dsmFileStationClient = this.getClient();
      if (dsmFileStationClient == null) {
        throw new RuntimeException("DsmFileStationClient is not logged in or is null");
      }
      return dsmFileStationClient;
    }



}
