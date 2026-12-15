package lowered.B7;

/** StaticScopeForKotlinEnum.kt (B7.l) */
public final class StaticScopeForKotlinEnum {
    /** [LI6/k; */
    public static Object[] f;
    /** LR6/e; */
    public Object b;
    public boolean c;
    /** LH7/i; */
    public Object d;
    /** LH7/i; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.B7.StaticScopeForKotlinEnum.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "functions";
        o4 = "getFunctions()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "properties";
        o4 = "getProperties()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.Reflection.h(o2);
        i2 = 2;
        o2 = new api.I6.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.B7.StaticScopeForKotlinEnum.f = o2;
        return;
    }

    /** <init>(LH7/n;LR6/e;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "containingClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.B7.MemberScopeImpl) self).$init();
        ((api.B7.StaticScopeForKotlinEnum) self).b = arg2;
        ((api.B7.StaticScopeForKotlinEnum) self).c = arg3;
        ((api.R6.ClassDescriptor) arg2).j();
        arg2 = api.R6.ClassKind.CLASS;
        arg2 = api.B7.StaticScopeForKotlinEnum$a.$allocate();
        ((api.B7.StaticScopeForKotlinEnum$a) arg2).$init(self);
        arg2 = ((api.H7.StorageManager) arg1).a(arg2);
        ((api.B7.StaticScopeForKotlinEnum) self).d = arg2;
        arg2 = api.B7.StaticScopeForKotlinEnum$b.$allocate();
        ((api.B7.StaticScopeForKotlinEnum$b) arg2).$init(self);
        arg1 = ((api.H7.StorageManager) arg1).a(arg2);
        ((api.B7.StaticScopeForKotlinEnum) self).e = arg1;
        return;
    }

    /** h(LB7/l;)LR6/e; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.B7.StaticScopeForKotlinEnum) arg1).b;
        return arg1;
    }

    /** i(LB7/l;)Z */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.B7.StaticScopeForKotlinEnum) arg1).c;
        return iA0;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.B7.StaticScopeForKotlinEnum) self).l(arg1, arg2);
        return arg1;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = ((api.B7.StaticScopeForKotlinEnum) self).n();
                    o0 = api.S7.SmartList.$allocate();
                    ((api.S7.SmartList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.PropertyDescriptor.class);
                    o2 = ((api.R6.Named) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.B7.StaticScopeForKotlinEnum) self).j(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.R6.ClassifierDescriptor.class);
        return arg1;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.B7.StaticScopeForKotlinEnum) self).k(arg1, arg2);
        return arg1;
    }

    /** j(Lq7/f;LZ6/b;)Ljava/lang/Void; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** k(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = ((api.B7.StaticScopeForKotlinEnum) self).m();
        arg2 = ((api.B7.StaticScopeForKotlinEnum) self).n();
        arg1 = api.n6.q.H0(arg1, arg2);
        return arg1;
    }

    /** l(Lq7/f;LZ6/b;)LS7/f; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = ((api.B7.StaticScopeForKotlinEnum) self).m();
                    o0 = api.S7.SmartList.$allocate();
                    ((api.S7.SmartList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.SimpleFunctionDescriptor.class);
                    o2 = ((api.R6.Named) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** m()Ljava/util/List; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.B7.StaticScopeForKotlinEnum) self).d;
        o1 = api.B7.StaticScopeForKotlinEnum.f;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** n()Ljava/util/List; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.B7.StaticScopeForKotlinEnum) self).e;
        o1 = api.B7.StaticScopeForKotlinEnum.f;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }
}
