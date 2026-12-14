package lowered.P5;

/** P5.h */
public final class h {
    /** Ljava/util/List; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.P5.h) self).c = arg1;
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.P5.h) self).a = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.P5.h) self).b = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.P5.h) self).a;
                    o2 = ((api.java.util.List) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.T5.h.class);
                    o2 = ((api.T5.h) o2).b();
                    o2 = ((api.S5.h) o2).a();
                    ((api.java.util.List) o1).add(o2);
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.T5.h.class);
                    o1 = ((api.T5.h) o1).c();
                    o2 = ((api.P5.h) self).b;
                    o1 = ((api.S5.d) o1).m();
                    ((api.java.util.List) o2).add(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.h) self).a;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.h) self).c;
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P5.h) self).b;
        return o0;
    }
}
