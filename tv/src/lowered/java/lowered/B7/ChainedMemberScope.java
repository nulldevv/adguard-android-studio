package lowered.B7;

/** ChainedMemberScope.kt (B7.b) */
public final class ChainedMemberScope {
    /** LB7/b$a; */
    public static Object d;
    public String b;
    /** [LB7/h; */
    public Object[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.B7.ChainedMemberScope$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B7.ChainedMemberScope$a) o0).$init(o1);
        api.B7.ChainedMemberScope.d = o0;
        return;
    }

    /** <init>(Ljava/lang/String;[LB7/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.B7.ChainedMemberScope) self).b = arg1;
        ((api.B7.ChainedMemberScope) self).c = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;[LB7/h;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.B7.ChainedMemberScope) self).$init(arg1, arg2);
        return;
    }

    /** h(LB7/b;)[LB7/h; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.B7.ChainedMemberScope) arg1).c;
        return arg1;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.B7.ChainedMemberScope) self).c;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == i3) { block = 7; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) o0)[i2];
                    o4 = ((api.B7.MemberScope$h) o4).a(arg1, arg2);
                    o3 = api.R7.a.a(o3, o4);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    if (o3 != null) { block = 9; continue; }
                case 6:
                    o3 = api.n6.V.d();
                    block = 9; continue;
                case 7:
                    o0 = ((Object[]) o0)[i2];
                    o3 = ((api.B7.MemberScope$h) o0).a(arg1, arg2);
                    block = 9; continue;
                case 8:
                    o3 = api.n6.q.m();
                case 9:
                    return o3;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B7.ChainedMemberScope) self).c;
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.B7.MemberScope$h) o4).b();
                    api.n6.q.C(o1, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.B7.ChainedMemberScope) self).c;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == i3) { block = 7; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) o0)[i2];
                    o4 = ((api.B7.MemberScope$h) o4).c(arg1, arg2);
                    o3 = api.R7.a.a(o3, o4);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    if (o3 != null) { block = 9; continue; }
                case 6:
                    o3 = api.n6.V.d();
                    block = 9; continue;
                case 7:
                    o0 = ((Object[]) o0)[i2];
                    o3 = ((api.B7.MemberScope$h) o0).c(arg1, arg2);
                    block = 9; continue;
                case 8:
                    o3 = api.n6.q.m();
                case 9:
                    return o3;
            }
        }
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B7.ChainedMemberScope) self).c;
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.B7.MemberScope$h) o4).d();
                    api.n6.q.C(o1, o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.B7.ChainedMemberScope) self).c;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 9; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.B7.ResolutionScope) o4).e(arg1, arg2);
                    if (o4 == null) { block = 8; continue; }
                case 3:
                    i5 = (o4 instanceof api.R6.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 4:
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.R6.ClassifierDescriptorWithTypeParameters.class);
                    i5 = ((api.R6.MemberDescriptor) o5).I();
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    if (o2 != null) { block = 8; continue; }
                case 6:
                    o2 = o4;
                    block = 8; continue;
                case 7:
                    o2 = o4;
                    block = 9; continue;
                case 8:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 9:
                    return o2;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B7.ChainedMemberScope) self).c;
        o0 = api.n6.i.x(o0);
        o0 = api.B7.MemberScope$j.a(o0);
        return o0;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.B7.ChainedMemberScope) self).c;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == i3) { block = 7; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) o0)[i2];
                    o4 = ((api.B7.ResolutionScope) o4).g(arg1, arg2);
                    o3 = api.R7.a.a(o3, o4);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    if (o3 != null) { block = 9; continue; }
                case 6:
                    o3 = api.n6.V.d();
                    block = 9; continue;
                case 7:
                    o0 = ((Object[]) o0)[i2];
                    o3 = ((api.B7.ResolutionScope) o0).g(arg1, arg2);
                    block = 9; continue;
                case 8:
                    o3 = api.n6.q.m();
                case 9:
                    return o3;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B7.ChainedMemberScope) self).b;
        return o0;
    }
}
