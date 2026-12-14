package lowered.I2;

/** I2.G$j */
public final class G$j {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;
    /** Lg5/l; */
    public Object c;
    /** Ljava/util/LinkedList; */
    public Object d;
    public boolean e;
    public boolean f;

    /** <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "onConfigProcessed";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dispatch";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.G$j) self).a = arg1;
        ((api.I2.G$j) self).b = arg2;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.G$j) self).c = arg1;
        arg1 = api.java.util.LinkedList.$allocate();
        ((api.java.util.LinkedList) arg1).$init();
        ((api.I2.G$j) self).d = arg1;
        return;
    }

    /** a(LI2/G$j;)Ljava/util/LinkedList; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.G$j) arg1).d;
        return arg1;
    }

    /** b(LI2/G$j;)Lkotlin/jvm/functions/Function1; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.G$j) arg1).a;
        return arg1;
    }

    /** c(LI2/G$j;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.G$j) arg1).f;
        return iA0;
    }

    /** d(LI2/G$j;Z)V */
    public static void d(Object arg1, int arg2) throws Throwable {
        ((api.I2.G$j) arg1).e = arg2;
        return;
    }

    /** e(LI2/G$j;Z)V */
    public static void e(Object arg1, int arg2) throws Throwable {
        ((api.I2.G$j) arg1).f = arg2;
        return;
    }

    /** f(LI2/G$j;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.I2.G$j) arg1).m();
        return;
    }

    /** g(LI2/G$i;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "config";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.G$j) self).b;
        o1 = api.I2.G$j$a.$allocate();
        ((api.I2.G$j$a) o1).$init(self, arg1);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.G$j) self).c;
        return o0;
    }

    /** i()LI2/G$i; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.G$j) self).d;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.I2.G$i.class);
                    o3 = ((api.I2.G$i) o3).a();
                    o3 = ((api.t7.a) o3).invoke();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I2.G$i.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.I2.G$j) self).d;
                    ((api.java.util.LinkedList) o0).remove(o1);
                    o2 = o1;
                case 7:
                    return o2;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.G$j) self).b;
        o1 = api.I2.G$j$b.$allocate();
        ((api.I2.G$j$b) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** k(LI2/G$i;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "config";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.G$j) self).b;
        o1 = api.I2.G$j$c.$allocate();
        ((api.I2.G$j$c) o1).$init(self, arg1);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.G$j) self).b;
        o1 = api.I2.G$j$d.$allocate();
        ((api.I2.G$j$d) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.G$j) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.I2.G$j) self).i();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = 1;
                    ((api.I2.G$j) self).e = i1;
                    o1 = ((api.I2.G$j) self).c;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
            }
        }
    }
}
