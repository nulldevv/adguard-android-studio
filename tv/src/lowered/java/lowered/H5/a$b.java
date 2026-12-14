package lowered.H5;

/** H5.a$b */
public final class a$b {
    /** LH5/a; */
    public Object a;

    /** <init>(LH5/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.H5.a$b) self).a = arg1;
        ((api.E5.a) self).$init();
        return;
    }

    /** h(LD5/e;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youTubePlayer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.H5.a$b) self).a;
                    i1 = 1;
                    ((api.H5.a) o0).setYouTubePlayerReady$core_release(i1);
                    o0 = ((api.H5.a$b) self).a;
                    o0 = api.H5.a.c(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E5.c.class);
                    ((api.E5.c) o1).a(arg1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.H5.a$b) self).a;
                    o0 = api.H5.a.c(o0);
                    ((api.java.util.Set) o0).clear();
                    ((api.D5.e) arg1).c(self);
                    return;
            }
        }
    }
}
