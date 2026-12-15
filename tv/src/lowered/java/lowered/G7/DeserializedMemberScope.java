package lowered.G7;

/** DeserializedMemberScope.kt (G7.h) */
public abstract class DeserializedMemberScope {
    /** [LI6/k; */
    public static Object[] f;
    /** LE7/m; */
    public Object b;
    /** LG7/h$a; */
    public Object c;
    /** LH7/i; */
    public Object d;
    /** LH7/j; */
    public Object e;

    /** i(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V */
    public abstract void i(Object arg1, Object arg2);

    /** m(Lq7/f;)Lq7/b; */
    public abstract Object m(Object arg1);

    /** s()Ljava/util/Set; */
    public abstract Object s();

    /** t()Ljava/util/Set; */
    public abstract Object t();

    /** u()Ljava/util/Set; */
    public abstract Object u();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.G7.DeserializedMemberScope.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "classNames";
        o4 = "getClassNames$deserialization()Ljava/util/Set;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "classifierNamesLazy";
        o4 = "getClassifierNamesLazy()Ljava/util/Set;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.Reflection.h(o2);
        i2 = 2;
        o2 = new api.I6.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.G7.DeserializedMemberScope.f = o2;
        return;
    }

    /** <init>(LE7/m;Ljava/util/List;Ljava/util/List;Ljava/util/List;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "functionList";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "propertyList";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "typeAliasList";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = "classNames";
        api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
        ((api.B7.MemberScopeImpl) self).$init();
        ((api.G7.DeserializedMemberScope) self).b = arg1;
        arg2 = ((api.G7.DeserializedMemberScope) self).n(arg2, arg3, arg4);
        ((api.G7.DeserializedMemberScope) self).c = arg2;
        arg2 = ((api.E7.m) arg1).h();
        arg3 = api.G7.DeserializedMemberScope$d.$allocate();
        ((api.G7.DeserializedMemberScope$d) arg3).$init(arg5);
        arg2 = ((api.H7.StorageManager) arg2).a(arg3);
        ((api.G7.DeserializedMemberScope) self).d = arg2;
        arg1 = ((api.E7.m) arg1).h();
        arg2 = api.G7.DeserializedMemberScope$e.$allocate();
        ((api.G7.DeserializedMemberScope$e) arg2).$init(self);
        arg1 = ((api.H7.StorageManager) arg1).d(arg2);
        ((api.G7.DeserializedMemberScope) self).e = arg1;
        return;
    }

    /** h(LG7/h;)LG7/h$a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.G7.DeserializedMemberScope) arg1).c;
        return arg1;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.G7.DeserializedMemberScope) self).c;
        arg1 = ((api.G7.DeserializedMemberScope$a) o0).a(arg1, arg2);
        return arg1;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope) self).c;
        o0 = ((api.G7.DeserializedMemberScope$a) o0).b();
        return o0;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.G7.DeserializedMemberScope) self).c;
        arg1 = ((api.G7.DeserializedMemberScope$a) o0).c(arg1, arg2);
        return arg1;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope) self).c;
        o0 = ((api.G7.DeserializedMemberScope$a) o0).d();
        return o0;
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    iA2 = ((api.G7.DeserializedMemberScope) self).w(arg1);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.G7.DeserializedMemberScope) self).o(arg1);
                    block = 5; continue;
                case 2:
                    arg2 = ((api.G7.DeserializedMemberScope) self).c;
                    arg2 = ((api.G7.DeserializedMemberScope$a) arg2).f();
                    iA2 = ((api.java.util.Set) arg2).contains(arg1);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.G7.DeserializedMemberScope) self).v(arg1);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope) self).r();
        return o0;
    }

    /** j(LB7/d;Lkotlin/jvm/functions/Function1;LZ6/b;)Ljava/util/Collection; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = api.B7.MemberScope$d.c;
                    i2 = ((api.B7.MemberScope$a$d$a) o1).g();
                    i2 = ((api.B7.MemberScope$d) arg1).a(i2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    ((api.G7.DeserializedMemberScope) self).i(o0, arg2);
                case 2:
                    o2 = ((api.G7.DeserializedMemberScope) self).c;
                    ((api.G7.DeserializedMemberScope$a) o2).e(o0, arg1, arg2, arg3);
                    iA3 = ((api.B7.MemberScope$a$d$a) o1).c();
                    iA3 = ((api.B7.MemberScope$d) arg1).a(iA3);
                    if (iA3 == 0) { block = 7; continue; }
                case 3:
                    arg3 = ((api.G7.DeserializedMemberScope) self).q();
                    arg3 = ((api.java.util.Set) arg3).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg3).next();
                    o1 = bridge.Runtime.cast(o1, api.q7.Name.class);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    o1 = ((api.G7.DeserializedMemberScope) self).o(o1);
                    api.S7.a.a(o0, o1);
                    block = 4; continue;
                case 7:
                    arg3 = api.B7.MemberScope$d.c;
                    iA3 = ((api.B7.MemberScope$a$d$a) arg3).h();
                    iA1 = ((api.B7.MemberScope$d) arg1).a(iA3);
                    if (iA1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.G7.DeserializedMemberScope) self).c;
                    arg1 = ((api.G7.DeserializedMemberScope$a) arg1).f();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 9:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 12; continue; }
                case 10:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.q7.Name.class);
                    o1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg3);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 9; continue; }
                case 11:
                    o1 = ((api.G7.DeserializedMemberScope) self).c;
                    arg3 = ((api.G7.DeserializedMemberScope$a) o1).g(arg3);
                    api.S7.a.a(o0, arg3);
                    block = 9; continue;
                case 12:
                    arg1 = api.S7.a.c(o0);
                    return arg1;
            }
        }
    }

    /** k(Lq7/f;Ljava/util/List;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "functions";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        return;
    }

    /** l(Lq7/f;Ljava/util/List;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "descriptors";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        return;
    }

    /** n(Ljava/util/List;Ljava/util/List;Ljava/util/List;)LG7/h$a; */
    public static Object n(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.DeserializedMemberScope) self).b;
                    o0 = ((api.E7.m) o0).c();
                    o0 = ((api.E7.k) o0).g();
                    i0 = ((api.E7.DeserializationConfiguration) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.G7.DeserializedMemberScope$b.$allocate();
                    ((api.G7.DeserializedMemberScope$b) o0).$init(self, arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    o0 = api.G7.DeserializedMemberScope$c.$allocate();
                    ((api.G7.DeserializedMemberScope$c) o0).$init(self, arg1, arg2, arg3);
                case 3:
                    return o0;
            }
        }
    }

    /** o(Lq7/f;)LR6/e; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope) self).b;
        o0 = ((api.E7.m) o0).c();
        arg1 = ((api.G7.DeserializedMemberScope) self).m(arg1);
        arg1 = ((api.E7.k) o0).b(arg1);
        return arg1;
    }

    /** p()LE7/m; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope) self).b;
        return o0;
    }

    /** q()Ljava/util/Set; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.G7.DeserializedMemberScope) self).d;
        o1 = api.G7.DeserializedMemberScope.f;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** r()Ljava/util/Set; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.G7.DeserializedMemberScope) self).e;
        o1 = api.G7.DeserializedMemberScope.f;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.b(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** v(Lq7/f;)LR6/f0; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope) self).c;
        arg1 = ((api.G7.DeserializedMemberScope$a) o0).g(arg1);
        return arg1;
    }

    /** w(Lq7/f;)Z */
    public static int w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.G7.DeserializedMemberScope) self).q();
        iA1 = ((api.java.util.Set) o0).contains(arg1);
        return iA1;
    }

    /** x(LR6/a0;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "function";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA1 = 1;
        return iA1;
    }
}
