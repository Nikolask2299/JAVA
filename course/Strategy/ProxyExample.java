import java.util.HashMap;

interface ThirdPartyVideoLib {
    HashMap<String, Video> popularVideos();
    Video getVideo(String IDvideo);
}

class ThirdPartyVideoService implements ThirdPartyVideoLib {

    @Override
    public HashMap<String, Video> popularVideos(){
        connectToServer("https://www.videoservice.com");
        return getRandomVideos();

    }

    @Override
    public Video getVideo(String IDvideo){
        connectToServer("https://www.videoservice.com");
        return getSomeVideo(IDvideo);
    }

    private void experienceNetworkLatency() {
         for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void connectToServer(String server){
        System.err.println("Connecting to " + server + "...");
        experienceNetworkLatency();
        System.err.println("Connected!");
    }

    private HashMap<String, Video> getRandomVideos(){
        System.err.println("Downloading popular videos...");

        experienceNetworkLatency();

        HashMap <String, Video> video = new HashMap<>();
        video.put("sweetcat",new Video("errt434rerg", "SweetCat.avi"));
        video.put("mkafksangasj", new Video("mkafksangasj", "Dog play with ball.mp4"));
        video.put("dancesvideoo", new Video("asdfas3ffasd", "Dancing video.mpq"));
        video.put("dlsdk5jfslaf", new Video("dlsdk5jfslaf", "Barcelona vs RealM.mov"));
        video.put("3sdfgsd1j333", new Video("3sdfgsd1j333", "Programing lesson#1.avi"));

        System.err.println("Done!");
        return  video;
    }

    private Video getSomeVideo(String IdVideo){
        System.out.println("Downloading video...");
        experienceNetworkLatency();
        Video video = new Video(IdVideo, "Some video");
        System.err.println("Done!");
        return video;
    }
}

class VideoCacheProxy implements ThirdPartyVideoLib {
    private ThirdPartyVideoService videoService;
    private HashMap<String, Video> cachePopular = new HashMap<>();
    private HashMap<String, Video> cacheAll = new HashMap<>();

    public VideoCacheProxy() {
        this.videoService = new ThirdPartyVideoService();
    }

    @Override
    public HashMap<String, Video> popularVideos() {
        if (cachePopular.isEmpty()) {
            cachePopular = videoService.popularVideos();
        } else {
            System.err.println("Retrived list from cache.");
        }

        return cachePopular;
    }

    @Override
    public Video getVideo(String videoID) {
        Video video = cacheAll.get(videoID);
        if (video == null){
            video = videoService.getVideo(videoID);
            cacheAll.put(videoID, video);
        } else {
            System.err.println("Retrieved video " + videoID + " from cache.");
        }

        return video;
    }

    public void reset() {
        cacheAll.clear();
        cachePopular.clear();
    }
}

class VideoDownLoader {
    private ThirdPartyVideoLib api;

    public VideoDownLoader(ThirdPartyVideoLib api){
        this.api = api;
    }

    public void renderVideoPage(String videoID){
        Video video = api.getVideo(videoID);

        System.out.println("\n-------------------------------");
        System.out.println("Video page (imagine fancy HTML)");
        System.out.println("ID: " + video.id);
        System.out.println("Title: " + video.title);
        System.out.println("Video: " + video.data);
        System.out.println("-------------------------------\n");

    }

    public void renderPopularVideos(){
        HashMap<String, Video> list = api.popularVideos();
        System.out.println("\n-------------------------------");
        System.out.println("Most popular videos on YouTube (imagine fancy HTML)");
        for (Video video : list.values()) {
            System.out.println("ID: " + video.id + " / Title: " + video.title);
        }
        System.out.println("-------------------------------\n");
    }


}

class Video {
    public String id;
    public String title;
    public String data;

    public Video(String id, String title) {
        this.id = id;
        this.title = title;
        this.data = "Random video.";
    }
}

public class ProxyExample {
    public static void main(String[] args) {
        VideoDownLoader naiveDownloader = new VideoDownLoader(new ThirdPartyVideoService());
        VideoDownLoader smartDownloader = new VideoDownLoader(new VideoCacheProxy());

        long naive = test(naiveDownloader);
        long smart = test(smartDownloader);
        System.out.print("Time saved by caching proxy: " + (naive - smart) + "ms");
    }

    private static long test(VideoDownLoader downloader) {
        long startTime = System.currentTimeMillis();

        downloader.renderPopularVideos();
        downloader.renderVideoPage("catzzzzzzzzz");
        downloader.renderPopularVideos();
        downloader.renderVideoPage("dancesvideoo");
        downloader.renderVideoPage("catzzzzzzzzz");
        downloader.renderVideoPage("someothervid");

        long estimatedTime = System.currentTimeMillis() - startTime;
        System.out.print("Time elapsed: " + estimatedTime + "ms\n");
        return estimatedTime;
    }
}