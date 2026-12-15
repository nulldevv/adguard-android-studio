package lowered.com.adguard.mobile.multikit.common.utils;

/** CommonNativeJniLoader.kt (com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader) */
public final class CommonNativeJniLoader {
    /** LC3/n; */
    public Object log;
    /** Lkotlin/jvm/functions/Function1; */
    public Object errorLoggerCallback;

    /** nativeInitialize()V */
    public native void nativeInitialize();

    /** nativeSetErrorCallback(Lkotlin/jvm/functions/Function1;)V */
    public native void nativeSetErrorCallback(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.C3.LoggerFactory.a;
                    o1 = api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o0 = ((api.C3.LoggerFactory) o0).b(o1);
                    ((api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader) self).log = o0;
                    o0 = api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader) self).errorLoggerCallback = o0;
                case 1:
                    try {
                        o1 = "common_native_jni";
                        api.java.lang.System.loadLibrary(o1);
                        ((api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader) self).nativeInitialize();
                        ((api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader) self).nativeSetErrorCallback(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader) self).log;
                    o2 = "The error occurred while loading \'common_native_jni\' lib";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 4:
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;)LC3/n; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader) arg1).log;
        return arg1;
    }
}
