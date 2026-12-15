package lowered.y8;

/** DeserializedClassDescriptor.kt (y8.d$a) */
public final class DeserializedClassDescriptor$a {
    /** LB8/g; */
    public Object g;
    /** Lz8/i; */
    public Object h;
    /** Lz8/i; */
    public Object i;
    /** Ly8/d; */
    public Object j;

    /** <init>(Ly8/d;LB8/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.y8.DeserializedClassDescriptor$a) self).j = arg1;
                    o2 = ((api.y8.DeserializedClassDescriptor) arg1).W0();
                    o0 = ((api.y8.DeserializedClassDescriptor) arg1).X0();
                    o3 = ((api.d8.ProtoBuf$c) o0).I0();
                    o0 = "getFunctionList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                    o0 = ((api.y8.DeserializedClassDescriptor) arg1).X0();
                    o4 = ((api.d8.ProtoBuf$c) o0).W0();
                    o0 = "getPropertyList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o0 = ((api.y8.DeserializedClassDescriptor) arg1).X0();
                    o5 = ((api.d8.ProtoBuf$c) o0).e1();
                    o0 = "getTypeAliasList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    o0 = ((api.y8.DeserializedClassDescriptor) arg1).X0();
                    o0 = ((api.d8.ProtoBuf$c) o0).T0();
                    o1 = "getNestedClassNameList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    arg1 = ((api.y8.DeserializedClassDescriptor) arg1).W0();
                    arg1 = ((api.w8.m) arg1).g();
                    o1 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o0, i6);
                    ((api.java.util.ArrayList) o1).$init(i6);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    o6 = api.w8.NameResolverUtil.b(arg1, i6);
                    ((api.java.util.Collection) o1).add(o6);
                    block = 1; continue;
                case 3:
                    o6 = api.y8.DeserializedClassDescriptor$a$a.$allocate();
                    ((api.y8.DeserializedClassDescriptor$a$a) o6).$init(o1);
                    o1 = self;
                    ((api.y8.DeserializedMemberScope) o1).$init(o2, o3, o4, o5, o6);
                    ((api.y8.DeserializedClassDescriptor$a) self).g = arg2;
                    arg1 = ((api.y8.DeserializedMemberScope) self).p();
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.y8.DeserializedClassDescriptor$a$b.$allocate();
                    ((api.y8.DeserializedClassDescriptor$a$b) arg2).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.y8.DeserializedClassDescriptor$a) self).h = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope) self).p();
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.y8.DeserializedClassDescriptor$a$d.$allocate();
                    ((api.y8.DeserializedClassDescriptor$a$d) arg2).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.y8.DeserializedClassDescriptor$a) self).i = arg1;
                    return;
            }
        }
    }

    /** y(Ly8/d$a;)Ly8/d; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedClassDescriptor$a) arg1).B();
        return arg1;
    }

    /** z(Ly8/d$a;)LB8/g; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedClassDescriptor$a) arg1).g;
        return arg1;
    }

    /** A(Li8/f;Ljava/util/Collection;Ljava/util/List;)V */
    public static void A(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o3 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o3).$init(arg3);
        o0 = ((api.y8.DeserializedMemberScope) self).p();
        o0 = ((api.w8.m) o0).c();
        o0 = ((api.w8.k) o0).n();
        o0 = ((api.B8.NewKotlinTypeChecker$l) o0).a();
        o4 = ((api.y8.DeserializedClassDescriptor$a) self).B();
        o5 = api.y8.DeserializedClassDescriptor$a$c.$allocate();
        ((api.y8.DeserializedClassDescriptor$a$c) o5).$init(arg3);
        o1 = arg1;
        o2 = arg2;
        ((api.m8.OverridingUtil) o0).v(o1, o2, o3, o4, o5);
        return;
    }

    /** B()Ly8/d; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedClassDescriptor$a) self).j;
        return o0;
    }

    /** C(Li8/f;LR7/b;)V */
    public static void C(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.y8.DeserializedMemberScope) self).p();
        o0 = ((api.w8.m) o0).c();
        o0 = ((api.w8.k) o0).p();
        o1 = ((api.y8.DeserializedClassDescriptor$a) self).B();
        api.Q7.a.a(o0, arg2, o1, arg1);
        return;
    }

    /** a(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.y8.DeserializedClassDescriptor$a) self).C(arg1, arg2);
        arg1 = ((api.y8.DeserializedMemberScope) self).$parent$a(arg1, arg2);
        return arg1;
    }

    /** c(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.y8.DeserializedClassDescriptor$a) self).C(arg1, arg2);
        arg1 = ((api.y8.DeserializedMemberScope) self).$parent$c(arg1, arg2);
        return arg1;
    }

    /** e(Li8/f;LR7/b;)LJ7/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.y8.DeserializedClassDescriptor$a) self).C(arg1, arg2);
                    o0 = ((api.y8.DeserializedClassDescriptor$a) self).B();
                    o0 = api.y8.DeserializedClassDescriptor.N0(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.y8.DeserializedClassDescriptor$c) o0).f(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    arg1 = ((api.y8.DeserializedMemberScope) self).$parent$e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = ((api.y8.DeserializedClassDescriptor$a) self).h;
        arg1 = ((api.t7.Functions$a) arg1).invoke();
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
        return arg1;
    }

    /** i(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.y8.DeserializedClassDescriptor$a) self).B();
                    arg2 = api.y8.DeserializedClassDescriptor.N0(arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.y8.DeserializedClassDescriptor$c) arg2).d();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.f7.q.m();
                case 5:
                    ((api.java.util.Collection) arg1).addAll(arg2);
                    return;
            }
        }
    }

    /** k(Li8/f;Ljava/util/List;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "functions";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.y8.DeserializedClassDescriptor$a) self).i;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o2).p();
                    o3 = api.R7.LookupLocation$d.FOR_ALREADY_TRACKED;
                    o2 = ((api.t8.MemberScope$h) o2).c(arg1, o3);
                    ((api.java.util.ArrayList) o0).addAll(o2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.y8.DeserializedMemberScope) self).p();
                    o1 = ((api.w8.m) o1).c();
                    o1 = ((api.w8.k) o1).c();
                    o2 = ((api.y8.DeserializedClassDescriptor$a) self).j;
                    o1 = ((api.L7.AdditionalClassPartsProvider) o1).b(arg1, o2);
                    ((api.java.util.List) arg2).addAll(o1);
                    ((api.y8.DeserializedClassDescriptor$a) self).A(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** l(Li8/f;Ljava/util/List;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "descriptors";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.y8.DeserializedClassDescriptor$a) self).i;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o2).p();
                    o3 = api.R7.LookupLocation$d.FOR_ALREADY_TRACKED;
                    o2 = ((api.t8.MemberScope$h) o2).a(arg1, o3);
                    ((api.java.util.ArrayList) o0).addAll(o2);
                    block = 1; continue;
                case 3:
                    ((api.y8.DeserializedClassDescriptor$a) self).A(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** m(Li8/f;)Li8/b; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y8.DeserializedClassDescriptor$a) self).j;
        o0 = api.y8.DeserializedClassDescriptor.M0(o0);
        arg1 = ((api.i8.ClassId) o0).d(arg1);
        o0 = "createNestedClassId(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** s()Ljava/util/Set; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedClassDescriptor$a) self).B();
                    o0 = api.y8.DeserializedClassDescriptor.O0(o0);
                    o0 = ((api.A8.AbstractTypeConstructor) o0).m();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o2).p();
                    o2 = ((api.t8.MemberScope$h) o2).f();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** t()Ljava/util/Set; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedClassDescriptor$a) self).B();
                    o0 = api.y8.DeserializedClassDescriptor.O0(o0);
                    o0 = ((api.A8.AbstractTypeConstructor) o0).m();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o2).p();
                    o2 = ((api.t8.MemberScope$h) o2).b();
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.y8.DeserializedClassDescriptor$a) self).j;
                    o2 = ((api.y8.DeserializedMemberScope) self).p();
                    o2 = ((api.w8.m) o2).c();
                    o2 = ((api.w8.k) o2).c();
                    o0 = ((api.L7.AdditionalClassPartsProvider) o2).e(o0);
                    ((api.java.util.AbstractCollection) o1).addAll(o0);
                    return o1;
            }
        }
    }

    /** u()Ljava/util/Set; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedClassDescriptor$a) self).B();
                    o0 = api.y8.DeserializedClassDescriptor.O0(o0);
                    o0 = ((api.A8.AbstractTypeConstructor) o0).m();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o2).p();
                    o2 = ((api.t8.MemberScope$h) o2).d();
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** x(LJ7/a0;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "function";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y8.DeserializedMemberScope) self).p();
        o0 = ((api.w8.m) o0).c();
        o0 = ((api.w8.k) o0).t();
        o1 = ((api.y8.DeserializedClassDescriptor$a) self).j;
        iA1 = ((api.L7.PlatformDependentDeclarationFilter$c) o0).d(o1, arg1);
        return iA1;
    }
}
