package lowered.R4;

/** DefaultLottieNetworkFetcher.java (R4.b) */
public final class DefaultLottieNetworkFetcher {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LR4/d; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.net.URL.$allocate();
        ((api.java.net.URL) o0).$init(arg1);
        arg1 = ((api.java.net.URL) o0).openConnection();
        arg1 = bridge.Runtime.cast(arg1, api.java.net.HttpURLConnection.class);
        o0 = "GET";
        ((api.java.net.HttpURLConnection) arg1).setRequestMethod(o0);
        ((api.java.net.URLConnection) arg1).connect();
        o0 = api.R4.DefaultLottieFetchResult.$allocate();
        ((api.R4.DefaultLottieFetchResult) o0).$init(arg1);
        return o0;
    }
}
