package lowered.G;

/** G.n$j */
public final class n$j {
    /** LG/n; */
    public Object e;

    /** <init>(LG/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G.n$j) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Ljava/util/ArrayDeque; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o0).$init();
                    o1 = ((api.G.n$j) self).e;
                case 1:
                    try {
                        o2 = api.G.n$j$a.$allocate();
                        ((api.G.n$j$a) o2).$init(o0, o1);
                        i3 = 0;
                        o3 = null;
                        api.G.n.Hb(o1, o3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.G.n.Db();
                    o3 = "Can\'t init events, when get filtering log data, return empty list";
                    ((api.C3.n) o2).error(o3, o1);
                case 4:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n$j) self).a();
        return o0;
    }
}
