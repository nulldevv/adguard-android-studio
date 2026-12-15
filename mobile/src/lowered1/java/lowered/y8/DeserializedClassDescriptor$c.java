package lowered.y8;

/** DeserializedClassDescriptor.kt (y8.d$c) */
public final class DeserializedClassDescriptor$c {
    /** Ljava/util/Map; */
    public Object a;
    /** Lz8/h; */
    public Object b;
    /** Lz8/i; */
    public Object c;
    /** Ly8/d; */
    public Object d;

    /** <init>(Ly8/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.y8.DeserializedClassDescriptor$c) self).d = arg1;
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.y8.DeserializedClassDescriptor) arg1).X0();
                    o0 = ((api.d8.ProtoBuf$c) o0).D0();
                    o1 = "getEnumEntryList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$g.class);
                    o4 = ((api.y8.DeserializedClassDescriptor) arg1).W0();
                    o4 = ((api.w8.m) o4).g();
                    i3 = ((api.d8.ProtoBuf$g) o3).F();
                    o3 = api.w8.NameResolverUtil.b(o4, i3);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    ((api.y8.DeserializedClassDescriptor$c) self).a = o2;
                    arg1 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    arg1 = ((api.y8.DeserializedClassDescriptor) arg1).W0();
                    arg1 = ((api.w8.m) arg1).h();
                    o0 = api.y8.DeserializedClassDescriptor$c$a.$allocate();
                    o1 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    ((api.y8.DeserializedClassDescriptor$c$a) o0).$init(self, o1);
                    arg1 = ((api.z8.StorageManager) arg1).i(o0);
                    ((api.y8.DeserializedClassDescriptor$c) self).b = arg1;
                    arg1 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    arg1 = ((api.y8.DeserializedClassDescriptor) arg1).W0();
                    arg1 = ((api.w8.m) arg1).h();
                    o0 = api.y8.DeserializedClassDescriptor$c$b.$allocate();
                    ((api.y8.DeserializedClassDescriptor$c$b) o0).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).f(o0);
                    ((api.y8.DeserializedClassDescriptor$c) self).c = arg1;
                    return;
            }
        }
    }

    /** a(Ly8/d$c;)Ljava/util/Set; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedClassDescriptor$c) arg1).e();
        return arg1;
    }

    /** b(Ly8/d$c;)Ljava/util/Map; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedClassDescriptor$c) arg1).a;
        return arg1;
    }

    /** c(Ly8/d$c;)Lz8/i; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedClassDescriptor$c) arg1).c;
        return arg1;
    }

    /** d()Ljava/util/Collection; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedClassDescriptor$c) self).a;
                    o0 = ((api.java.util.Map) o0).keySet();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.i8.Name.class);
                    o2 = ((api.y8.DeserializedClassDescriptor$c) self).f(o2);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    o1 = ((api.y8.DeserializedClassDescriptor) o1).h();
                    o1 = ((api.A8.TypeConstructor) o1).p();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o2).p();
                    i3 = 3;
                    i4 = 0;
                    o4 = null;
                    o2 = api.t8.ResolutionScope$a.a(o2, o4, o4, i3, o4);
                    o2 = ((api.java.util.Collection) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.DeclarationDescriptor.class);
                    i4 = (o3 instanceof api.J7.SimpleFunctionDescriptor ? 1 : 0);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    i4 = (o3 instanceof api.J7.PropertyDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 3; continue; }
                case 6:
                    o3 = ((api.J7.Named) o3).getName();
                    ((api.java.util.HashSet) o0).add(o3);
                    block = 3; continue;
                case 7:
                    o1 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    o1 = ((api.y8.DeserializedClassDescriptor) o1).X0();
                    o1 = ((api.d8.ProtoBuf$c) o1).I0();
                    o2 = "getFunctionList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$i.class);
                    o4 = ((api.y8.DeserializedClassDescriptor) o2).W0();
                    o4 = ((api.w8.m) o4).g();
                    i3 = ((api.d8.ProtoBuf$i) o3).e0();
                    o3 = api.w8.NameResolverUtil.b(o4, i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 8; continue;
                case 10:
                    o1 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    o1 = ((api.y8.DeserializedClassDescriptor) o1).X0();
                    o1 = ((api.d8.ProtoBuf$c) o1).W0();
                    o2 = "getPropertyList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.y8.DeserializedClassDescriptor$c) self).d;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$n.class);
                    o4 = ((api.y8.DeserializedClassDescriptor) o2).W0();
                    o4 = ((api.w8.m) o4).g();
                    i3 = ((api.d8.ProtoBuf$n) o3).d0();
                    o3 = api.w8.NameResolverUtil.b(o4, i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 11; continue;
                case 13:
                    o0 = api.f7.V.l(o0, o0);
                    return o0;
            }
        }
    }

    /** f(Li8/f;)LJ7/e; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y8.DeserializedClassDescriptor$c) self).b;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
        return arg1;
    }
}
