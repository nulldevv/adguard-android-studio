package U4;

/** LogcatLogger.java */
public class c implements com.airbnb.lottie.G {
    public static final java.util.Set a;

    static {
        java.util.HashSet hashSet = new java.util.HashSet();
        a = hashSet;
    }

    public c() {}

    public void a(String text, Throwable throwable) {
        java.util.Set set = U4.c.a;
        boolean flag = set.contains((Object) text);
        if (!flag) {
            io.sentry.android.core.w0.g("LOTTIE", text, throwable);
            set.add((Object) text);
            return;
        }
    }

    public void b(String text) {
        this.a(text, (Throwable) null);
    }

    public void c(String text, Throwable throwable) {
        boolean flag = com.airbnb.lottie.c.a;
        if (!flag) {
            return;
        }
        android.util.Log.d("LOTTIE", text, throwable);
    }

    public void debug(String text) {
        this.c(text, (Throwable) null);
    }

    public void error(String text, Throwable throwable) {
        boolean flag = com.airbnb.lottie.c.a;
        if (!flag) {
            return;
        }
        android.util.Log.d("LOTTIE", text, throwable);
    }
}
