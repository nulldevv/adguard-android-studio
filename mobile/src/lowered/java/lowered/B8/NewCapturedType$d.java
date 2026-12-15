package lowered.B8;

/** NewCapturedType.kt (B8.j$d) */
public final class NewCapturedType$d {
    /** LB8/j; */
    public Object e;
    /** LB8/g; */
    public Object i;

    /** <init>(LB8/j;LB8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.B8.NewCapturedType$d) self).e = arg1;
        ((api.B8.NewCapturedType$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewCapturedType$d) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B8.NewCapturedType$d) self).e;
                    o0 = ((api.B8.NewCapturedType$j) o0).d();
                    o1 = ((api.B8.NewCapturedType$d) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$w0.class);
                    o3 = ((api.A8.KotlinType$w0) o3).O0(o1);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    return o2;
            }
        }
    }
}
