package com.cczn.pms.module.system.util;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import javax.servlet.http.HttpServletRequest;

public class AndroidIpUtils {


    public static String getDownLoadAnroidUrl(HttpServletRequest request) {
        String scheme = request.getScheme();
        String host = getIntranetIP();
        return scheme + "://" + host + "/downloads";
    }

    public static String getIntranetIP() {
        String intranetIP = null;

        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = networkInterfaces.nextElement();
                if (networkInterface.isVirtual()) {
                    continue;
                }
                Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                int ipIndex = 0;
                while (inetAddresses.hasMoreElements()) {
                    if (ipIndex > 0) {
                        break;
                    }

                    InetAddress inetAddress = inetAddresses.nextElement();
                    if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && inetAddress.isSiteLocalAddress()) {
                        intranetIP = inetAddress.getHostAddress();
                        break;
                    }
                    ipIndex++;
                }
                if (intranetIP != null) {
                    break;
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }

        return intranetIP;
    }

}
