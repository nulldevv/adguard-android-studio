package lowered.x5;

/** PlatformSpecificAssetsProvider.android.kt (x5.p) */
public final class PlatformSpecificAssetsProvider {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object filePath) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filePath";
                    api.kotlin.jvm.internal.Intrinsics.g(filePath, o0);
                    o0 = api.x5.Resources.a;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "/assets";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(filePath);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.x5.Resources) o0).get_LOG();
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = api.x5.Resources.class;
                        o3 = ((api.java.lang.Class) o3).getResourceAsStream(o1);
                        if (o3 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o4 = api.N8.Charsets.b;
                        o4 = api.x3.InputStreamExtensions.a(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        api.q7.Closeable.a(o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 13; continue;
                case 6:
                    o3 = caughtError;
                    block = 11; continue;
                case 7:
                    o4 = caughtError;
                case 8:
                    try {
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    o5 = caughtError;
                case 10:
                    try {
                        api.q7.Closeable.a(o3, o4);
                        throw (Throwable) o5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "The error occurred while getting the APK resource as a string by the \'";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = "\' path";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o0).error(o1, o3);
                case 12:
                    o4 = o2;
                case 13:
                    if (o4 != null) { block = 15; continue; }
                case 14:
                    o0 = api.x5.AssetsProvider.a;
                    o0 = ((api.x5.AssetsProvider) o0).c();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "The asset file \'";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(filePath);
                    filePath = "\' hasn\'t been found, can\'t read it, returning null";
                    ((api.java.lang.StringBuilder) o1).append(filePath);
                    filePath = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(filePath);
                    block = 16; continue;
                case 15:
                    o2 = o4;
                case 16:
                    return o2;
            }
        }
    }

    /** b(Ljava/lang/String;)[B */
    public static Object b(Object self, Object filePath) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filePath";
                    api.kotlin.jvm.internal.Intrinsics.g(filePath, o0);
                    o0 = api.x5.Resources.a;
                    o0 = ((api.x5.Resources) o0).a(filePath);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.x5.AssetsProvider.a;
                    o0 = ((api.x5.AssetsProvider) o0).c();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The asset file \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(filePath);
                    filePath = "\' hasn\'t been found, can\'t read it, returning null";
                    ((api.java.lang.StringBuilder) o1).append(filePath);
                    filePath = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(filePath);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }
}
