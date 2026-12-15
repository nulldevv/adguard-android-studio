package lowered.q0;

/** LogDataManager.kt (q0.a$q) */
public final class LogDataManager$q {
    /** Lq0/a; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;
    /** Landroid/net/Uri; */
    public Object j;

    /** <init>(Lq0/a;Landroid/content/Context;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.q0.LogDataManager$q) self).e = arg1;
        ((api.q0.LogDataManager$q) self).i = arg2;
        ((api.q0.LogDataManager$q) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.q0.LogDataManager$q) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q0.LogDataManager$e.class;
                    o7 = api.q0.LogDataManager$g.$allocate();
                    o4 = api.q0.LogDataManager$q$a.$allocate();
                    o1 = ((api.q0.LogDataManager$q) self).e;
                    o1 = api.q0.LogDataManager.c(o1);
                    ((api.q0.LogDataManager$q$a) o4).$init(o1);
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    l2 = 0L;
                    o1 = o7;
                    ((api.q0.LogDataManager$g) o1).$init(l2, o4, i5, o6);
                case 1:
                    try {
                        o1 = ((api.q0.LogDataManager$q) self).i;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.q0.LogDataManager$q) self).j;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.q0.LogDataManager$q) self).e;
                        o1 = api.q0.LogDataManager.d(o1);
                        o2 = ((api.q0.LogDataManager$q) self).j;
                        o1 = ((api.l4.FileSystemAdapter) o1).e(o2);
                        o2 = api.g5.FileValidator.a;
                        o3 = api.B5.FileType.Zip;
                        o3 = ((api.B5.FileType) o3).getExtension();
                        ((api.g5.FileValidator) o2).a(o1, o3);
                        o2 = ((api.q0.LogDataManager$q) self).e;
                        o3 = ((api.q0.LogDataManager$q) self).i;
                        o4 = ((api.q0.LogDataManager$q) self).j;
                        api.q0.LogDataManager.a(o2, o3, o4, o7);
                        o2 = ((api.q0.LogDataManager$q) self).e;
                        o2 = api.q0.LogDataManager.c(o2);
                        o3 = api.q0.LogDataManager$e.Success;
                        o4 = ((api.q0.LogDataManager$q) self).j;
                        o1 = ((api.q0.LogDataManager$e) o3).with(o1, o4);
                        o3 = api.kotlin.jvm.internal.Reflection.b(o0);
                        ((api.m3.Bus$e) o2).a(o3, o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.io.IOException.$allocate();
                        o2 = "Unable to export db";
                        ((api.java.io.IOException) o1).$init(o2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    o2 = api.q0.LogDataManager.e();
                    o3 = "Failed to export DB";
                    ((api.C3.Logger) o2).error(o3, o1);
                    o1 = ((api.q0.LogDataManager$q) self).j;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.q0.LogDataManager$q) self).e;
                    o2 = api.q0.LogDataManager.d(o2);
                    ((api.l4.FileSystemAdapter) o2).l(o1);
                case 8:
                    ((api.q0.LogDataManager$g) o7).b();
                    o1 = ((api.q0.LogDataManager$q) self).e;
                    o1 = api.q0.LogDataManager.c(o1);
                    o2 = api.q0.LogDataManager$e.Fail;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) o1).a(o0, o2);
                    return;
            }
        }
    }
}
