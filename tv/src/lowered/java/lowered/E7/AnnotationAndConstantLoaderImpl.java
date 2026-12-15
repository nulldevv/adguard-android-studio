package lowered.E7;

/** AnnotationAndConstantLoaderImpl.kt (E7.d) */
public final class AnnotationAndConstantLoaderImpl {
    /** LD7/a; */
    public Object a;
    /** LE7/e; */
    public Object b;

    /** <init>(LR6/H;LR6/K;LD7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "notFoundClasses";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E7.AnnotationAndConstantLoaderImpl) self).a = arg3;
        arg3 = api.E7.AnnotationDeserializer.$allocate();
        ((api.E7.AnnotationDeserializer) arg3).$init(arg1, arg2);
        ((api.E7.AnnotationAndConstantLoaderImpl) self).b = arg3;
        return;
    }

    /** a(LE7/A;Ll7/n;)Ljava/util/List; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    o0 = ((api.D7.SerializerExtensionProtocol) o0).j();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.n6.q.m();
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$b.class);
                    o2 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o3 = ((api.E7.ProtoContainer) arg1).b();
                    o1 = ((api.E7.AnnotationDeserializer) o2).a(o1, o3);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 6; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** b(LE7/A;Ll7/n;LI7/G;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.E7.AnnotationAndConstantLoaderImpl) self).l(arg1, arg2, arg3);
        return arg1;
    }

    /** c(LE7/A$a;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.E7.ProtoContainer$a) arg1).f();
                    o1 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    o1 = ((api.D7.SerializerExtensionProtocol) o1).a();
                    o0 = ((api.s7.GeneratedMessageLite$d) o0).u(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.l7.ProtoBuf$b.class);
                    o3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o4 = ((api.E7.ProtoContainer) arg1).b();
                    o2 = ((api.E7.AnnotationDeserializer) o3).a(o2, o4);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** d(Ll7/s;Ln7/c;)Ljava/util/List; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    o0 = ((api.D7.SerializerExtensionProtocol) o0).p();
                    arg1 = ((api.s7.GeneratedMessageLite$d) arg1).u(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$b.class);
                    o2 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o1 = ((api.E7.AnnotationDeserializer) o2).a(o1, arg2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** e(LE7/A;Ll7/g;)Ljava/util/List; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    o0 = ((api.D7.SerializerExtensionProtocol) o0).d();
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.n6.q.m();
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$b.class);
                    o2 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o3 = ((api.E7.ProtoContainer) arg1).b();
                    o1 = ((api.E7.AnnotationDeserializer) o2).a(o1, o3);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** f(LE7/A;Ls7/q;LE7/b;)Ljava/util/List; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = (arg2 instanceof api.l7.ProtoBuf$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$d.class);
                    arg3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg3 = ((api.D7.SerializerExtensionProtocol) arg3).c();
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    block = 12; continue;
                case 2:
                    i0 = (arg2 instanceof api.l7.ProtoBuf$i ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$i.class);
                    arg3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg3 = ((api.D7.SerializerExtensionProtocol) arg3).f();
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    block = 12; continue;
                case 4:
                    i0 = (arg2 instanceof api.l7.ProtoBuf$n ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 5:
                    o0 = api.E7.AnnotationAndConstantLoaderImpl$a.a;
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 1;
                    if (iA3 == i0) { block = 11; continue; }
                case 6:
                    i0 = 2;
                    if (iA3 == i0) { block = 10; continue; }
                case 7:
                    i0 = 3;
                    if (iA3 != i0) { block = 9; continue; }
                case 8:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$n.class);
                    arg3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg3 = ((api.D7.SerializerExtensionProtocol) arg3).n();
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    block = 12; continue;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Unsupported callable kind with property proto";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$n.class);
                    arg3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg3 = ((api.D7.SerializerExtensionProtocol) arg3).m();
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    block = 12; continue;
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$n.class);
                    arg3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg3 = ((api.D7.SerializerExtensionProtocol) arg3).i();
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                case 12:
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    arg2 = api.n6.q.m();
                case 14:
                    arg3 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(arg2, i0);
                    ((api.java.util.ArrayList) arg3).$init(i0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 15:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.l7.ProtoBuf$b.class);
                    o1 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o2 = ((api.E7.ProtoContainer) arg1).b();
                    o0 = ((api.E7.AnnotationDeserializer) o1).a(o0, o2);
                    ((api.java.util.Collection) arg3).add(o0);
                    block = 15; continue;
                case 17:
                    return arg3;
                case 18:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unknown message: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(LE7/A;Ls7/q;LE7/b;ILl7/u;)Ljava/util/List; */
    public static Object g(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA4 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA4);
                    oA4 = "callableProto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, oA4);
                    arg2 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg2);
                    arg2 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, arg2);
                    arg2 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg2 = ((api.D7.SerializerExtensionProtocol) arg2).h();
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg5).u(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.n6.q.m();
                case 2:
                    arg3 = api.java.util.ArrayList.$allocate();
                    arg4 = 10;
                    arg4 = api.n6.q.x(arg2, arg4);
                    ((api.java.util.ArrayList) arg3).$init(arg4);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    arg4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    oA4 = ((api.java.util.Iterator) arg2).next();
                    oA4 = bridge.Runtime.cast(oA4, api.l7.ProtoBuf$b.class);
                    arg5 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o0 = ((api.E7.ProtoContainer) arg1).b();
                    oA4 = ((api.E7.AnnotationDeserializer) arg5).a(oA4, o0);
                    ((api.java.util.Collection) arg3).add(oA4);
                    block = 3; continue;
                case 5:
                    return arg3;
            }
        }
    }

    /** h(Ll7/q;Ln7/c;)Ljava/util/List; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    o0 = ((api.D7.SerializerExtensionProtocol) o0).o();
                    arg1 = ((api.s7.GeneratedMessageLite$d) arg1).u(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$b.class);
                    o2 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o1 = ((api.E7.AnnotationDeserializer) o2).a(o1, arg2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** i(LE7/A;Ls7/q;LE7/b;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = (arg2 instanceof api.l7.ProtoBuf$i ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg3 = ((api.D7.SerializerExtensionProtocol) arg3).g();
                    if (arg3 == null) { block = 11; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$i.class);
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(arg3);
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    block = 11; continue;
                case 3:
                    i0 = (arg2 instanceof api.l7.ProtoBuf$n ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 4:
                    o0 = api.E7.AnnotationAndConstantLoaderImpl$a.a;
                    i2 = ((api.java.lang.Enum) arg3).ordinal();
                    i0 = ((int[]) o0)[i2];
                    i2 = 1;
                    if (i0 == i2) { block = 9; continue; }
                case 5:
                    i2 = 2;
                    if (i0 == i2) { block = 9; continue; }
                case 6:
                    i2 = 3;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Unsupported callable kind with property proto for receiver annotations: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg3 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    arg3 = ((api.D7.SerializerExtensionProtocol) arg3).l();
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$n.class);
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(arg3);
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                case 11:
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    o1 = api.n6.q.m();
                case 13:
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.n6.q.x(o1, iA3);
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg3 = ((api.java.lang.Iterable) o1).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.l7.ProtoBuf$b.class);
                    o1 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o2 = ((api.E7.ProtoContainer) arg1).b();
                    o0 = ((api.E7.AnnotationDeserializer) o1).a(o0, o2);
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 14; continue;
                case 16:
                    return arg2;
                case 17:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Unknown message: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(LE7/A;Ll7/n;LI7/G;)Ljava/lang/Object; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.E7.AnnotationAndConstantLoaderImpl) self).m(arg1, arg2, arg3);
        return arg1;
    }

    /** k(LE7/A;Ll7/n;)Ljava/util/List; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    o0 = ((api.D7.SerializerExtensionProtocol) o0).k();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.s7.GeneratedMessageLite$d) arg2).u(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.n6.q.m();
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$b.class);
                    o2 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    o3 = ((api.E7.ProtoContainer) arg1).b();
                    o1 = ((api.E7.AnnotationDeserializer) o2).a(o1, o3);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 6; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** l(LE7/A;Ll7/n;LI7/G;)Lw7/g; */
    public static Object l(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "proto";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = "expectedType";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** m(LE7/A;Ll7/n;LI7/G;)Lw7/g; */
    public static Object m(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "expectedType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.E7.AnnotationAndConstantLoaderImpl) self).a;
                    o0 = ((api.D7.SerializerExtensionProtocol) o0).b();
                    arg2 = api.n7.ProtoBufUtil.a(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$b$c$b$b$c.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.E7.AnnotationAndConstantLoaderImpl) self).b;
                    arg1 = ((api.E7.ProtoContainer) arg1).b();
                    arg1 = ((api.E7.AnnotationDeserializer) o0).f(arg3, arg2, arg1);
                    return arg1;
            }
        }
    }
}
