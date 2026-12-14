package Y5;

/** Logger.java */
public class d {
    public static com.airbnb.lottie.G a;

    static {
        Y5.c item = new Y5.c();
        a = item;
    }

    public d() {}

    public static void a(String text) {
        com.airbnb.lottie.G item = Y5.d.a;
        item.debug(text);
    }

    public static void b(String text, Throwable throwable) {
        com.airbnb.lottie.G item = Y5.d.a;
        item.error(text, throwable);
    }

    public static void c(String text) {
        com.airbnb.lottie.G item = Y5.d.a;
        item.b(text);
    }

    public static void d(String text, Throwable throwable) {
        com.airbnb.lottie.G item = Y5.d.a;
        item.a(text, throwable);
    }
}
