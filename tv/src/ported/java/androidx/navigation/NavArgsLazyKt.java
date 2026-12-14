package androidx.navigation;

/** NavArgsLazy.kt */
public final class NavArgsLazyKt {
    private static final androidx.collection.ArrayMap methodMap;
    private static final Class[] methodSignature;

    private NavArgsLazyKt() {}

    static {
        Class type = android.os.Bundle.class;
        Class[] array = new Class[] {type};
        methodSignature = array;
        androidx.collection.ArrayMap arrayMap = new androidx.collection.ArrayMap();
        methodMap = arrayMap;
    }

    public static final androidx.collection.ArrayMap getMethodMap() {
        return androidx.navigation.NavArgsLazyKt.methodMap;
    }

    public static final Class[] getMethodSignature() {
        return androidx.navigation.NavArgsLazyKt.methodSignature;
    }
}
