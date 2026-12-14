package lowered.y6;

/** y6.a$b */
public final class a$b {
    /** Ly6/a; */
    public Object a;

    /** <init>(Ly6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.y6.a$b) self).a = arg1;
        ((api.v6.a) self).$init();
        return;
    }

    /** i(Lu6/e;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayer";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y6.a$b) self).a;
                    i1 = 1;
                    ((api.y6.a) o0).setYouTubePlayerReady$core_release(i1);
                    o0 = ((api.y6.a$b) self).a;
                    o0 = api.y6.a.c(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.v6.c.class);
                    ((api.v6.c) o1).a(arg1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.y6.a$b) self).a;
                    o0 = api.y6.a.c(o0);
                    ((api.java.util.Set) o0).clear();
                    ((api.u6.e) arg1).g(self);
                    return;
            }
        }
    }
}
