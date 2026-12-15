package lowered.w8;

/** ProtoBasedClassDataFinder.kt (w8.z) */
public final class ProtoBasedClassDataFinder {
    /** Lf8/c; */
    public Object a;
    /** Lf8/a; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;

    /** <init>(Ld8/m;Lf8/c;Lf8/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "metadataVersion";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "classSource";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.w8.ProtoBasedClassDataFinder) self).a = arg2;
                    ((api.w8.ProtoBasedClassDataFinder) self).b = arg3;
                    ((api.w8.ProtoBasedClassDataFinder) self).c = arg4;
                    arg1 = ((api.d8.ProtoBuf$m) arg1).J();
                    arg2 = "getClass_List(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    iA2 = 10;
                    iA2 = api.f7.q.x(arg1, iA2);
                    iA2 = api.f7.L.d(iA2);
                    iA3 = 16;
                    iA2 = api.z7.l.c(iA2, iA3);
                    arg3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg3).$init(iA2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg4 = arg2;
                    arg4 = bridge.Runtime.cast(arg4, api.d8.ProtoBuf$c.class);
                    o0 = ((api.w8.ProtoBasedClassDataFinder) self).a;
                    iA4 = ((api.d8.ProtoBuf$c) arg4).F0();
                    arg4 = api.w8.NameResolverUtil.a(o0, iA4);
                    ((api.java.util.Map) arg3).put(arg4, arg2);
                    block = 1; continue;
                case 3:
                    ((api.w8.ProtoBasedClassDataFinder) self).d = arg3;
                    return;
            }
        }
    }

    /** a(Li8/b;)Lw8/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.w8.ProtoBasedClassDataFinder) self).d;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$c.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o1 = api.w8.ClassData.$allocate();
                    o2 = ((api.w8.ProtoBasedClassDataFinder) self).a;
                    o3 = ((api.w8.ProtoBasedClassDataFinder) self).b;
                    o4 = ((api.w8.ProtoBasedClassDataFinder) self).c;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o4).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.SourceElement.class);
                    ((api.w8.ClassData) o1).$init(o2, o0, o3, arg1);
                    return o1;
            }
        }
    }

    /** b()Ljava/util/Collection; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.ProtoBasedClassDataFinder) self).d;
        o0 = ((api.java.util.Map) o0).keySet();
        return o0;
    }
}
