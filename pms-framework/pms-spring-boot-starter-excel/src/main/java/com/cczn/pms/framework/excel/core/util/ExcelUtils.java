package com.cczn.pms.framework.excel.core.util;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

/**
 * Excel 工具类
 * <p>
 * PMS
 */
@Slf4j
public class ExcelUtils {

    /**
     * 将列表以 Excel 响应给前端
     *
     * @param response  响应
     * @param filename  文件名
     * @param sheetName Excel sheet 名
     * @param head      Excel head 头
     * @param data      数据列表哦
     * @param <T>       泛型，保证 head 和 data 类型的一致性
     * @throws IOException 写入失败的情况
     */
    public static <T> void write(HttpServletResponse response, String filename, String sheetName,
                                 Class<T> head, List<T> data) throws IOException {
        // 输出 Excel
        EasyExcel.write(response.getOutputStream(), head)
                .autoCloseStream(false) // 不要自动关闭，交给 Servlet 自己处理
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy()) // 基于 column 长度，自动适配。最大 255 宽度
                .sheet(sheetName).doWrite(data);
        // 设置 header 和 contentType。写在最后的原因是，避免报错时，响应 contentType 已经被修改了
        response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(filename, "UTF-8"));
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
    }



    public static <T1,T2> void write2(String fileName, String sheetName1,
                                  Class<T1> head1, List<T1> data1,
                                  String sheetName2,
                                  Class<T2> head2, List<T2> data2) throws IOException {

        try (ExcelWriter excelWriter = EasyExcel.write(fileName).build()) {
            {
                WriteSheet writeSheet;
                writeSheet = EasyExcel.writerSheet(sheetName1).head(head1).build();
                excelWriter.write(data1, writeSheet);
            }
            {
                WriteSheet writeSheet;
                writeSheet =
                        EasyExcel.writerSheet(sheetName2).head(head2).build();
                excelWriter.write(data2, writeSheet);
            }
            excelWriter.finish();
        } catch (Exception e) {
            log.error("write error", e);
        }
    }

    public static <T> List<T> read(MultipartFile file, Class<T> head) throws IOException {
        return EasyExcel.read(file.getInputStream(), head, null)
                .autoCloseStream(true)  // 不要自动关闭，交给 Servlet 自己处理
                .doReadAllSync();
    }

}
