package lowered.I7;

/** TypeAttributes.kt (I7.d0) */
public final class TypeAttributes$d0 {
    /** LI7/d0$a; */
    public static Object i;
    /** LI7/d0; */
    public static Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I7.TypeAttributes$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I7.TypeAttributes$a) o0).$init(o1);
        api.I7.TypeAttributes$d0.i = o0;
        o0 = api.I7.TypeAttributes$d0.$allocate();
        o1 = api.n6.q.m();
        ((api.I7.TypeAttributes$d0) o0).$init(o1);
        api.I7.TypeAttributes$d0.j = o0;
        return;
    }

    /** <init>(LI7/b0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        arg1 = api.n6.q.e(arg1);
        ((api.I7.TypeAttributes$d0) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.P7.AttributeArrayOwner) self).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.TypeAttributes$b0.class);
                    o1 = ((api.I7.TypeAttributes$b0) o0).b();
                    ((api.P7.ArrayMapOwner$a) self).d(o1, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Ljava/util/List;Lkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.I7.TypeAttributes$d0) self).$init(arg1);
        return;
    }

    /** e()LI7/d0; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.I7.TypeAttributes$d0.j;
        return o0;
    }

    /** b()LP7/s; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.I7.TypeAttributes$d0.i;
        return o0;
    }

    /** g(LI7/d0;)LI7/d0; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.P7.ArrayMapOwner$a) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.P7.ArrayMapOwner$a) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = self;
                    block = 12; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.I7.TypeAttributes$d0.i;
                    o1 = api.I7.TypeAttributes$a.g(o1);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.P7.AttributeArrayOwner) self).a();
                    o3 = ((api.P7.ArrayMap$c) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.I7.TypeAttributes$b0.class);
                    o4 = ((api.P7.AttributeArrayOwner) arg1).a();
                    o2 = ((api.P7.ArrayMap$c) o4).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.I7.TypeAttributes$b0.class);
                    if (o3 != null) { block = 9; continue; }
                case 6:
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.I7.TypeAttributes$b0) o2).a(o3);
                    block = 10; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                    block = 10; continue;
                case 9:
                    o2 = ((api.I7.TypeAttributes$b0) o3).a(o2);
                case 10:
                    api.S7.a.a(o0, o2);
                    block = 4; continue;
                case 11:
                    arg1 = api.I7.TypeAttributes$d0.i;
                    arg1 = ((api.I7.TypeAttributes$a) arg1).h(o0);
                case 12:
                    return arg1;
            }
        }
    }

    /** h(LI7/b0;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attribute";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.I7.TypeAttributes$d0.i;
                    arg1 = ((api.I7.TypeAttributes$b0) arg1).b();
                    iA1 = ((api.P7.ArrayMapOwner$s) o0).e(arg1);
                    o0 = ((api.P7.AttributeArrayOwner) self).a();
                    arg1 = ((api.P7.ArrayMap$c) o0).get(iA1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** j(LI7/d0;)LI7/d0; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.P7.ArrayMapOwner$a) self).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.P7.ArrayMapOwner$a) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = self;
                    block = 12; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.I7.TypeAttributes$d0.i;
                    o1 = api.I7.TypeAttributes$a.g(o1);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.P7.AttributeArrayOwner) self).a();
                    o3 = ((api.P7.ArrayMap$c) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.I7.TypeAttributes$b0.class);
                    o4 = ((api.P7.AttributeArrayOwner) arg1).a();
                    o2 = ((api.P7.ArrayMap$c) o4).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.I7.TypeAttributes$b0.class);
                    if (o3 != null) { block = 9; continue; }
                case 6:
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.I7.TypeAttributes$b0) o2).c(o3);
                    block = 10; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                    block = 10; continue;
                case 9:
                    o2 = ((api.I7.TypeAttributes$b0) o3).c(o2);
                case 10:
                    api.S7.a.a(o0, o2);
                    block = 4; continue;
                case 11:
                    arg1 = api.I7.TypeAttributes$d0.i;
                    arg1 = ((api.I7.TypeAttributes$a) arg1).h(o0);
                case 12:
                    return arg1;
            }
        }
    }

    /** k(LI7/b0;)LI7/d0; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attribute";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.I7.TypeAttributes$d0) self).h(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.P7.ArrayMapOwner$a) self).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.I7.TypeAttributes$d0.$allocate();
                    ((api.I7.TypeAttributes$d0) o0).$init$2(arg1);
                    return o0;
                case 4:
                    o0 = api.n6.q.Z0(self);
                    arg1 = api.n6.q.I0(o0, arg1);
                    o0 = api.I7.TypeAttributes$d0.i;
                    arg1 = ((api.I7.TypeAttributes$a) o0).h(arg1);
                    return arg1;
            }
        }
    }

    /** l(LI7/b0;)LI7/d0; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attribute";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.P7.ArrayMapOwner$a) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.P7.AttributeArrayOwner) self).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I7.TypeAttributes$b0.class);
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, arg1);
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    iA1 = ((api.java.util.List) o1).size();
                    o0 = ((api.P7.AttributeArrayOwner) self).a();
                    i0 = ((api.P7.ArrayMap$c) o0).a();
                    if (iA1 != i0) { block = 8; continue; }
                case 7:
                    return self;
                case 8:
                    arg1 = api.I7.TypeAttributes$d0.i;
                    arg1 = ((api.I7.TypeAttributes$a) arg1).h(o1);
                    return arg1;
            }
        }
    }
}
