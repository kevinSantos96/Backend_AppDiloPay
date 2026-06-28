package com.dilopay.Backend.util;

public class VersionUtil {

    public static boolean compararVersiones(String versionMovilApp, String versionMinRequerida){
        if (versionMovilApp==null || versionMinRequerida==null){
           return false;
        }
        String[] parteMovilApp = versionMovilApp.split("\\.");
        String[] partesMinReq = versionMinRequerida.split("\\.");

        int longitud = Math.max(parteMovilApp.length,partesMinReq.length);

        for (int i=0; i<longitud; i++){
            int vApp = i < parteMovilApp.length ? Integer.parseInt(parteMovilApp[i]):0;
            int vReq = i < partesMinReq.length ? Integer.parseInt(partesMinReq[i]):0;

            if(vApp < vReq) return false;
            if(vApp > vReq) return true;
        }
        return true;
    }

}
