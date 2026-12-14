package lowered.K4;

/** K4.b */
public final class b {
    /** Ljava/util/List; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.K4.b) self).a = o0;
        return;
    }

    /** a(LK4/u;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.b) self).a;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** b(Landroid/graphics/Path;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.b) self).a;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.K4.b) self).a;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.K4.u.class);
                    api.U4.h.b(arg1, o1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
