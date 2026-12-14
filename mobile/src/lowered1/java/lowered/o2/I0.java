package lowered.o2;

/** o2.I0 */
public final class I0 {
    /** Lo2/I0$a; */
    public static Object b;
    /** LC3/a; */
    public static Object c;
    /** Ljava/util/List; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.o2.I0$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o2.I0$a) o0).$init(o1);
        api.o2.I0.b = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.o2.I0.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.o2.I0.c = o0;
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "catalogs";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.I0) self).a = arg1;
        return;
    }

    /** a(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o3 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.o2.A0.class);
                    i4 = ((api.java.util.HashSet) o0).add(o3);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o2 = api.o2.I0.c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Duplicate setting key ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    o3 = "; keeping the first descriptor";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    i4 = 0;
                    o4 = null;
                    ((api.C3.a) o2).warn(o3, o4);
                    block = 1; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "store";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.o2.I0) self).a;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o2.G0.class);
                    o2 = ((api.o2.G0) o2).b(arg1);
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    arg1 = api.o2.I0$b.e;
                    arg1 = ((api.o2.I0) self).a(o1, arg1);
                    return arg1;
            }
        }
    }
}
