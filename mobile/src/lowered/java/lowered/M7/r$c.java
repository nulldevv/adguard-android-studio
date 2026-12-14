package lowered.M7;

/** M7.r$c */
public final class r$c {
    /** LM7/r; */
    public Object e;

    /** <init>(LM7/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.M7.r$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Lt8/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.r$c) self).e;
                    i0 = ((api.M7.r) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.t8.h$b.b;
                    block = 6; continue;
                case 2:
                    o0 = ((api.M7.r$c) self).e;
                    o0 = ((api.M7.r) o0).H();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.L.class);
                    o2 = ((api.J7.L) o2).p();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    o0 = api.M7.H.$allocate();
                    o2 = ((api.M7.r$c) self).e;
                    o2 = ((api.M7.r) o2).H0();
                    o3 = ((api.M7.r$c) self).e;
                    o3 = ((api.M7.r) o3).d();
                    ((api.M7.H) o0).$init(o2, o3);
                    o0 = api.f7.q.I0(o1, o0);
                    o1 = api.t8.b.d;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "package view scope for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.M7.r$c) self).e;
                    o3 = ((api.M7.r) o3).d();
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o3 = " in ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.M7.r$c) self).e;
                    o3 = ((api.M7.r) o3).H0();
                    o3 = ((api.M7.j) o3).getName();
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o0 = ((api.t8.b$a) o1).a(o2, o0);
                case 6:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.r$c) self).a();
        return o0;
    }
}
