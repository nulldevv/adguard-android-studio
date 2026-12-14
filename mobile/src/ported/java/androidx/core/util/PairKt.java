package androidx.core.util;

/** Pair.kt */
public final class PairKt {
    private PairKt() {}

    public static final Object component1(android.util.Pair pair) {
        return pair.first;
    }

    public static final Object component1(androidx.core.util.Pair pair) {
        return pair.first;
    }

    public static final Object component2(android.util.Pair pair) {
        return pair.second;
    }

    public static final Object component2(androidx.core.util.Pair pair) {
        return pair.second;
    }

    public static final android.util.Pair toAndroidPair(e7.n item) {
        Object object = item.c();
        Object object2 = item.d();
        return new android.util.Pair(object, object2);
    }

    public static final androidx.core.util.Pair toAndroidXPair(e7.n item) {
        Object object = item.c();
        Object object2 = item.d();
        return new androidx.core.util.Pair(object, object2);
    }

    public static final e7.n toKotlinPair(android.util.Pair pair) {
        Object object = pair.first;
        Object object2 = pair.second;
        return new e7.n(object, object2);
    }

    public static final e7.n toKotlinPair(androidx.core.util.Pair pair) {
        Object object = pair.first;
        Object object2 = pair.second;
        return new e7.n(object, object2);
    }
}
