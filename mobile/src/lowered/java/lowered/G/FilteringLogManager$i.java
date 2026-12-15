package lowered.G;

/** FilteringLogManager.kt (G.n$i) */
public final class FilteringLogManager$i {
    /** LG/n; */
    public Object e;

    /** <init>(LG/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$i) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.FilteringLogManager$i) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G.FilteringLogManager.Db();
                    o1 = "Request \'clear all filtering logs\' received";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.G.FilteringLogManager$i) self).e;
                    o0 = api.G.FilteringLogManager.zb(o0);
                    ((api.java.util.ArrayDeque) o0).clear();
                case 1:
                    try {
                        o0 = ((api.G.FilteringLogManager$i) self).e;
                        o0 = api.G.FilteringLogManager.Fb(o0);
                        ((api.A1.FilteringLogStorage) o0).L1();
                        o0 = ((api.G.FilteringLogManager$i) self).e;
                        i1 = 0;
                        o1 = null;
                        api.G.FilteringLogManager.Jb(o0, o1);
                        o0 = ((api.G.FilteringLogManager$i) self).e;
                        o0 = api.G.FilteringLogManager.yb(o0);
                        o1 = api.G.FilteringLogUpdatedEvent.$allocate();
                        o2 = "";
                        ((api.G.FilteringLogUpdatedEvent) o1).$init(o2);
                        o2 = api.G.FilteringLogUpdatedEvent.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.m3.Bus$e) o0).a(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.G.FilteringLogManager.Db();
                    o2 = "Can\'t clear all filtering logs";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 4:
                    return;
            }
        }
    }
}
