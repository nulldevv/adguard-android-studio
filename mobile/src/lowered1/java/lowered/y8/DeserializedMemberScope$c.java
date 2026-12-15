package lowered.y8;

/** DeserializedMemberScope.kt (y8.h$c) */
public final class DeserializedMemberScope$c {
    /** [LA7/k; */
    public static Object[] j;
    /** Ljava/util/Map; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Lz8/g; */
    public Object d;
    /** Lz8/g; */
    public Object e;
    /** Lz8/h; */
    public Object f;
    /** Lz8/i; */
    public Object g;
    /** Lz8/i; */
    public Object h;
    /** Ly8/h; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.y8.DeserializedMemberScope$c.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "functionNames";
        o4 = "getFunctionNames()Ljava/util/Set;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "variableNames";
        o4 = "getVariableNames()Ljava/util/Set;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.Reflection.h(o2);
        i2 = 2;
        o2 = new api.A7.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.y8.DeserializedMemberScope$c.j = o2;
        return;
    }

    /** <init>(Ly8/h;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionList";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "propertyList";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "typeAliasList";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    ((api.y8.DeserializedMemberScope$c) self).i = arg1;
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.k8.MessageLite.class);
                    o3 = ((api.y8.DeserializedMemberScope) arg1).p();
                    o3 = ((api.w8.m) o3).g();
                    o2 = bridge.Runtime.cast(o2, api.d8.ProtoBuf$i.class);
                    i2 = ((api.d8.ProtoBuf$i) o2).e0();
                    o2 = api.w8.NameResolverUtil.b(o3, i2);
                    o3 = ((api.java.util.Map) o0).get(o2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.java.util.Map) o0).put(o2, o3);
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    ((api.java.util.List) o3).add(o1);
                    block = 1; continue;
                case 5:
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).p(o0);
                    ((api.y8.DeserializedMemberScope$c) self).a = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg2).$init();
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.k8.MessageLite.class);
                    o2 = ((api.y8.DeserializedMemberScope) arg1).p();
                    o2 = ((api.w8.m) o2).g();
                    o1 = bridge.Runtime.cast(o1, api.d8.ProtoBuf$n.class);
                    i1 = ((api.d8.ProtoBuf$n) o1).d0();
                    o1 = api.w8.NameResolverUtil.b(o2, i1);
                    o2 = ((api.java.util.Map) arg2).get(o1);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.java.util.Map) arg2).put(o1, o2);
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    ((api.java.util.List) o2).add(o0);
                    block = 6; continue;
                case 10:
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).p(arg2);
                    ((api.y8.DeserializedMemberScope$c) self).b = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    arg1 = ((api.w8.m) arg1).c();
                    arg1 = ((api.w8.k) arg1).g();
                    iA1 = ((api.w8.DeserializationConfiguration) arg1).g();
                    if (iA1 == 0) { block = 17; continue; }
                case 11:
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg2).$init();
                    arg3 = ((api.java.lang.Iterable) arg4).iterator();
                case 12:
                    iA4 = ((api.java.util.Iterator) arg3).hasNext();
                    if (iA4 == 0) { block = 16; continue; }
                case 13:
                    arg4 = ((api.java.util.Iterator) arg3).next();
                    o0 = arg4;
                    o0 = bridge.Runtime.cast(o0, api.k8.MessageLite.class);
                    o1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    o1 = ((api.w8.m) o1).g();
                    o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$r.class);
                    i0 = ((api.d8.ProtoBuf$r) o0).W();
                    o0 = api.w8.NameResolverUtil.b(o1, i0);
                    o1 = ((api.java.util.Map) arg2).get(o0);
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.java.util.Map) arg2).put(o0, o1);
                case 15:
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    ((api.java.util.List) o1).add(arg4);
                    block = 12; continue;
                case 16:
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).p(arg2);
                    block = 18; continue;
                case 17:
                    arg1 = api.f7.L.h();
                case 18:
                    ((api.y8.DeserializedMemberScope$c) self).c = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.y8.DeserializedMemberScope$c$c.$allocate();
                    ((api.y8.DeserializedMemberScope$c$c) arg2).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).h(arg2);
                    ((api.y8.DeserializedMemberScope$c) self).d = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.y8.DeserializedMemberScope$c$d.$allocate();
                    ((api.y8.DeserializedMemberScope$c$d) arg2).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).h(arg2);
                    ((api.y8.DeserializedMemberScope$c) self).e = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.y8.DeserializedMemberScope$c$e.$allocate();
                    ((api.y8.DeserializedMemberScope$c$e) arg2).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).i(arg2);
                    ((api.y8.DeserializedMemberScope$c) self).f = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.y8.DeserializedMemberScope$c$b.$allocate();
                    arg3 = ((api.y8.DeserializedMemberScope$c) self).i;
                    ((api.y8.DeserializedMemberScope$c$b) arg2).$init(self, arg3);
                    arg1 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.y8.DeserializedMemberScope$c) self).g = arg1;
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    arg1 = ((api.w8.m) arg1).h();
                    arg2 = api.y8.DeserializedMemberScope$c$f.$allocate();
                    arg3 = ((api.y8.DeserializedMemberScope$c) self).i;
                    ((api.y8.DeserializedMemberScope$c$f) arg2).$init(self, arg3);
                    arg1 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.y8.DeserializedMemberScope$c) self).h = arg1;
                    return;
            }
        }
    }

    /** h(Ly8/h$c;Li8/f;)Ljava/util/Collection; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberScope$c) arg1).m(arg2);
        return arg1;
    }

    /** i(Ly8/h$c;Li8/f;)Ljava/util/Collection; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberScope$c) arg1).n(arg2);
        return arg1;
    }

    /** j(Ly8/h$c;Li8/f;)LJ7/f0; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberScope$c) arg1).o(arg2);
        return arg1;
    }

    /** k(Ly8/h$c;)Ljava/util/Map; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberScope$c) arg1).a;
        return arg1;
    }

    /** l(Ly8/h$c;)Ljava/util/Map; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberScope$c) arg1).b;
        return arg1;
    }

    /** a(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.y8.DeserializedMemberScope$c) self).d();
                    iA2 = ((api.java.util.Set) arg2).contains(arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    arg2 = ((api.y8.DeserializedMemberScope$c) self).e;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.y8.DeserializedMemberScope$c) self).g;
        o1 = api.y8.DeserializedMemberScope$c.j;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** c(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.y8.DeserializedMemberScope$c) self).b();
                    iA2 = ((api.java.util.Set) arg2).contains(arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    arg2 = ((api.y8.DeserializedMemberScope$c) self).d;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
            }
        }
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.y8.DeserializedMemberScope$c) self).h;
        o1 = api.y8.DeserializedMemberScope$c.j;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** e(Li8/f;)LJ7/f0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y8.DeserializedMemberScope$c) self).f;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.J7.TypeAliasDescriptor.class);
        return arg1;
    }

    /** f(Ljava/util/Collection;Lt8/d;Lkotlin/jvm/functions/Function1;LR7/b;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = api.t8.MemberScope$d.c;
                    i0 = ((api.t8.MemberScope$a$d$a) o0).i();
                    i0 = ((api.t8.MemberScope$d) arg2).a(i0);
                    o1 = "INSTANCE";
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.y8.DeserializedMemberScope$c) self).d();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.i8.Name.class);
                    o4 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(o3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Boolean.class);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    if (i4 == 0) { block = 2; continue; }
                case 4:
                    o3 = ((api.y8.DeserializedMemberScope$c) self).a(o3, arg4);
                    ((api.java.util.ArrayList) o2).addAll(o3);
                    block = 2; continue;
                case 5:
                    o0 = api.m8.MemberComparator.e;
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    api.f7.q.B(o2, o0);
                    ((api.java.util.Collection) arg1).addAll(o2);
                case 6:
                    o0 = api.t8.MemberScope$d.c;
                    i0 = ((api.t8.MemberScope$a$d$a) o0).d();
                    iA2 = ((api.t8.MemberScope$d) arg2).a(i0);
                    if (iA2 == 0) { block = 12; continue; }
                case 7:
                    arg2 = ((api.y8.DeserializedMemberScope$c) self).b();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.i8.Name.class);
                    o3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 8; continue; }
                case 10:
                    o2 = ((api.y8.DeserializedMemberScope$c) self).c(o2, arg4);
                    ((api.java.util.ArrayList) o0).addAll(o2);
                    block = 8; continue;
                case 11:
                    arg2 = api.m8.MemberComparator.e;
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o1);
                    api.f7.q.B(o0, arg2);
                    ((api.java.util.Collection) arg1).addAll(o0);
                case 12:
                    return;
            }
        }
    }

    /** g()Ljava/util/Set; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberScope$c) self).c;
        o0 = ((api.java.util.Map) o0).keySet();
        return o0;
    }

    /** m(Li8/f;)Ljava/util/Collection; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberScope$c) self).a;
                    o1 = api.d8.ProtoBuf$i.D;
                    o2 = "PARSER";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.y8.DeserializedMemberScope$c) self).i;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o3 = ((api.y8.DeserializedMemberScope$c) self).i;
                    o4 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) o4).$init(o0);
                    o0 = api.y8.DeserializedMemberScope$c$a.$allocate();
                    ((api.y8.DeserializedMemberScope$c$a) o0).$init(o1, o4, o3);
                    o0 = api.M8.k.i(o0);
                    o0 = api.M8.k.F(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.f7.q.m();
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$i.class);
                    o4 = ((api.y8.DeserializedMemberScope) o2).p();
                    o4 = ((api.w8.m) o4).f();
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o3 = ((api.w8.MemberDeserializer) o4).j(o3);
                    i4 = ((api.y8.DeserializedMemberScope) o2).x(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i3 = 0;
                    o3 = null;
                case 9:
                    if (o3 == null) { block = 5; continue; }
                case 10:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 5; continue;
                case 11:
                    ((api.y8.DeserializedMemberScope) o2).k(arg1, o1);
                    arg1 = api.K8.a.c(o1);
                    return arg1;
            }
        }
    }

    /** n(Li8/f;)Ljava/util/Collection; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberScope$c) self).b;
                    o1 = api.d8.ProtoBuf$n.D;
                    o2 = "PARSER";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.y8.DeserializedMemberScope$c) self).i;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o3 = ((api.y8.DeserializedMemberScope$c) self).i;
                    o4 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) o4).$init(o0);
                    o0 = api.y8.DeserializedMemberScope$c$a.$allocate();
                    ((api.y8.DeserializedMemberScope$c$a) o0).$init(o1, o4, o3);
                    o0 = api.M8.k.i(o0);
                    o0 = api.M8.k.F(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.f7.q.m();
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$n.class);
                    o4 = ((api.y8.DeserializedMemberScope) o2).p();
                    o4 = ((api.w8.m) o4).f();
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o3 = ((api.w8.MemberDeserializer) o4).l(o3);
                    if (o3 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 5; continue;
                case 8:
                    ((api.y8.DeserializedMemberScope) o2).l(arg1, o1);
                    arg1 = api.K8.a.c(o1);
                    return arg1;
            }
        }
    }

    /** o(Li8/f;)LJ7/f0; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberScope$c) self).c;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.java.io.ByteArrayInputStream.$allocate();
                    ((api.java.io.ByteArrayInputStream) o1).$init(arg1);
                    arg1 = ((api.y8.DeserializedMemberScope$c) self).i;
                    arg1 = ((api.y8.DeserializedMemberScope) arg1).p();
                    arg1 = ((api.w8.m) arg1).c();
                    arg1 = ((api.w8.k) arg1).k();
                    arg1 = api.d8.ProtoBuf$r.o0(o1, arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.y8.DeserializedMemberScope$c) self).i;
                    o0 = ((api.y8.DeserializedMemberScope) o0).p();
                    o0 = ((api.w8.m) o0).f();
                    arg1 = ((api.w8.MemberDeserializer) o0).m(arg1);
                    return arg1;
            }
        }
    }

    /** p(Ljava/util/Map;)Ljava/util/Map; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    i1 = ((api.java.util.Map) arg1).size();
                    i1 = api.f7.L.d(i1);
                    ((api.java.util.LinkedHashMap) o0).$init(i1);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o3).$init();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Iterable.class);
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.k8.AbstractMessageLite.class);
                    ((api.k8.AbstractMessageLite) o5).h(o3);
                    o5 = api.e7.Unit.a;
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 5:
                    o1 = ((api.java.io.ByteArrayOutputStream) o3).toByteArray();
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }
}
