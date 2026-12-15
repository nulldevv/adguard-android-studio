package lowered.G;

/** FilteringLogManager.kt (G.n$k) */
public final class FilteringLogManager$k {
    /** LG/n; */
    public Object e;
    /** Landroid/net/Uri; */
    public Object i;

    /** <init>(LG/n;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$k) self).e = arg1;
        ((api.G.FilteringLogManager$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.FilteringLogManager$k) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G.FilteringLogManager$d.class;
                    o1 = api.G.FilteringLogManager$g.$allocate();
                    o2 = ((api.G.FilteringLogManager$k) self).e;
                    o2 = api.G.FilteringLogManager.yb(o2);
                    ((api.G.FilteringLogManager$g) o1).$init(o2);
                case 1:
                    try {
                        o2 = ((api.G.FilteringLogManager$k) self).i;
                        if (o2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.G.FilteringLogManager$k) self).e;
                        o2 = api.G.FilteringLogManager.Ab(o2);
                        o3 = ((api.G.FilteringLogManager$k) self).i;
                        o2 = ((api.l4.FileSystemAdapter) o2).e(o3);
                        o3 = ((api.G.FilteringLogManager$k) self).e;
                        o4 = ((api.G.FilteringLogManager$k) self).i;
                        api.G.FilteringLogManager.xb(o3, o4, o1);
                        o3 = ((api.G.FilteringLogManager$k) self).e;
                        o3 = api.G.FilteringLogManager.yb(o3);
                        o4 = api.G.FilteringLogManager$d.Success;
                        o5 = ((api.G.FilteringLogManager$k) self).i;
                        o2 = ((api.G.FilteringLogManager$d) o4).with(o2, o5);
                        o4 = api.kotlin.jvm.internal.Reflection.b(o0);
                        ((api.m3.Bus$e) o3).a(o4, o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o2 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = api.java.io.IOException.$allocate();
                        o3 = "Unable to export recent activity: uri is null";
                        ((api.java.io.IOException) o2).$init(o3);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    o3 = api.G.FilteringLogManager.Db();
                    o4 = "Failed to export recent activity";
                    ((api.C3.Logger) o3).error(o4, o2);
                    ((api.G.FilteringLogManager$g) o1).b();
                    o1 = ((api.G.FilteringLogManager$k) self).i;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.G.FilteringLogManager$k) self).e;
                    o2 = api.G.FilteringLogManager.Ab(o2);
                    ((api.l4.FileSystemAdapter) o2).l(o1);
                case 7:
                    o1 = ((api.G.FilteringLogManager$k) self).e;
                    o1 = api.G.FilteringLogManager.yb(o1);
                    o2 = api.G.FilteringLogManager$d.Fail;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) o1).a(o0, o2);
                    return;
            }
        }
    }
}
