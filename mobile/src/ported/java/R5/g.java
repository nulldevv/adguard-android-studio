package R5;

/** LottieCompositionCache.java */
public class g {
    public static final R5.g b;
    public final androidx.collection.LruCache a;

    static {
        R5.g item = new R5.g();
        b = item;
    }

    public g() {
        androidx.collection.LruCache lruCache = new androidx.collection.LruCache(20);
        this.a = lruCache;
    }

    public static R5.g b() {
        return R5.g.b;
    }

    public com.airbnb.lottie.h a(String text) {
        if (text != null) {
            androidx.collection.LruCache lruCache = this.a;
            Object object = lruCache.get((Object) text);
            return (com.airbnb.lottie.h) object;
        }
        return null;
    }

    public void c(String text, com.airbnb.lottie.h item) {
        if (text != null) {
            androidx.collection.LruCache lruCache = this.a;
            lruCache.put((Object) text, (Object) item);
            return;
        }
    }
}
