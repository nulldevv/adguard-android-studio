package N4;

/** LottieCompositionCache.java */
public class g {
    public static final N4.g b;
    public final androidx.collection.LruCache a;

    static {
        N4.g item = new N4.g();
        b = item;
    }

    public g() {
        androidx.collection.LruCache lruCache = new androidx.collection.LruCache(20);
        this.a = lruCache;
    }

    public static N4.g b() {
        return N4.g.b;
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
