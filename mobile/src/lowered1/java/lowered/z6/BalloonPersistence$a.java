package lowered.z6;

/** BalloonPersistence.kt (z6.h$a) */
public final class BalloonPersistence$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.z6.BalloonPersistence$a) self).$init();
        return;
    }

    /** a(Landroid/content/Context;)Lz6/h; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.z6.BalloonPersistence.a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        o0 = api.z6.BalloonPersistence.a();
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o0 = api.z6.BalloonPersistence.$allocate();
                        ((api.z6.BalloonPersistence) o0).$init();
                        api.z6.BalloonPersistence.b(o0);
                        o1 = "com.skydoves.balloon";
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.android.content.Context) arg1).getSharedPreferences(o1, i2);
                        o1 = "context.getSharedPrefere\u2026n\", Context.MODE_PRIVATE)";
                        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                        api.z6.BalloonPersistence.c(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                case 7:
                    return o0;
                case 8:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "SHOWED_UP";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(name);
        name = ((api.java.lang.StringBuilder) o0).$toString();
        return name;
    }
}
