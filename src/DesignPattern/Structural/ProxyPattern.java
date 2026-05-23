package DesignPattern.Structural;

import java.util.HashMap;
import java.util.Map;

interface VideoDownloader{
    String downloadVideo(String url);
}


class RealVideoDownloader implements VideoDownloader{

    @Override
    public String downloadVideo(String url) {
        return "Download the video "+url;
    }
}

class CacheVideoDownloader implements  VideoDownloader{

    RealVideoDownloader realVideoDownloader;
    Map<String,String> hashMap;

    CacheVideoDownloader(){
        realVideoDownloader = new RealVideoDownloader();
        hashMap = new HashMap<>();
    }


    @Override
    public String downloadVideo(String url) {
        if(hashMap.containsKey(url)){
            return hashMap.get(url);
        }
        return realVideoDownloader.downloadVideo(url);
    }
}
public class ProxyPattern  {
    public static void main(String[] args) {
        CacheVideoDownloader cacheVideoDownloader = new CacheVideoDownloader();

        System.out.println(cacheVideoDownloader.downloadVideo("IPL"));
        System.out.println(cacheVideoDownloader.downloadVideo("IPL"));



    }
}
