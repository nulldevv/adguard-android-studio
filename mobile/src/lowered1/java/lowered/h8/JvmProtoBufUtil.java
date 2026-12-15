package lowered.h8;

/** JvmProtoBufUtil.kt (h8.i) */
public final class JvmProtoBufUtil {
    /** Lh8/i; */
    public static Object a;
    /** Lk8/g; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.h8.JvmProtoBufUtil.$allocate();
        ((api.h8.JvmProtoBufUtil) o0).$init();
        api.h8.JvmProtoBufUtil.a = o0;
        o0 = api.k8.ExtensionRegistryLite.d();
        api.g8.JvmProtoBuf.a(o0);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.h8.JvmProtoBufUtil.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d(Lh8/i;Ld8/n;Lf8/c;Lf8/g;ZILjava/lang/Object;)Lh8/d$a; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 1;
                case 2:
                    arg1 = ((api.h8.JvmProtoBufUtil) arg1).c(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** f(Ld8/n;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.h8.JvmFlags.a;
        o0 = ((api.h8.JvmFlags) o0).a();
        o1 = api.g8.JvmProtoBuf.e;
        arg1 = ((api.k8.GeneratedMessageLite$d) arg1).u(o1);
        o1 = "getExtension(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA0 = ((api.java.lang.Number) arg1).intValue();
        arg1 = ((api.f8.Flags$b) o0).f(iA0);
        o0 = "get(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA0;
    }

    /** h([B[Ljava/lang/String;)Le7/n; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bytes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "strings";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.java.io.ByteArrayInputStream.$allocate();
        ((api.java.io.ByteArrayInputStream) o0).$init(arg1);
        arg1 = api.e7.Tuples$n.$allocate();
        o1 = api.h8.JvmProtoBufUtil.a;
        arg2 = ((api.h8.JvmProtoBufUtil) o1).k(o0, arg2);
        o1 = api.h8.JvmProtoBufUtil.b;
        o0 = api.d8.ProtoBuf$c.x1(o0, o1);
        ((api.e7.Tuples$n) arg1).$init(arg2, o0);
        return arg1;
    }

    /** i([Ljava/lang/String;[Ljava/lang/String;)Le7/n; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "strings";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = api.h8.BitEncoding.e(arg1);
        o0 = "decodeBytes(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.h8.JvmProtoBufUtil.h(arg1, arg2);
        return arg1;
    }

    /** j([Ljava/lang/String;[Ljava/lang/String;)Le7/n; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "strings";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.java.io.ByteArrayInputStream.$allocate();
        arg1 = api.h8.BitEncoding.e(arg1);
        ((api.java.io.ByteArrayInputStream) o0).$init(arg1);
        arg1 = api.e7.Tuples$n.$allocate();
        o1 = api.h8.JvmProtoBufUtil.a;
        arg2 = ((api.h8.JvmProtoBufUtil) o1).k(o0, arg2);
        o1 = api.h8.JvmProtoBufUtil.b;
        o0 = api.d8.ProtoBuf$i.F0(o0, o1);
        ((api.e7.Tuples$n) arg1).$init(arg2, o0);
        return arg1;
    }

    /** l([B[Ljava/lang/String;)Le7/n; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bytes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "strings";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.java.io.ByteArrayInputStream.$allocate();
        ((api.java.io.ByteArrayInputStream) o0).$init(arg1);
        arg1 = api.e7.Tuples$n.$allocate();
        o1 = api.h8.JvmProtoBufUtil.a;
        arg2 = ((api.h8.JvmProtoBufUtil) o1).k(o0, arg2);
        o1 = api.h8.JvmProtoBufUtil.b;
        o0 = api.d8.ProtoBuf$l.e0(o0, o1);
        ((api.e7.Tuples$n) arg1).$init(arg2, o0);
        return arg1;
    }

    /** m([Ljava/lang/String;[Ljava/lang/String;)Le7/n; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "strings";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = api.h8.BitEncoding.e(arg1);
        o0 = "decodeBytes(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.h8.JvmProtoBufUtil.l(arg1, arg2);
        return arg1;
    }

    /** a()Lk8/g; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.h8.JvmProtoBufUtil.b;
        return o0;
    }

    /** b(Ld8/d;Lf8/c;Lf8/g;)Lh8/d$b; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.g8.JvmProtoBuf.a;
                    o1 = "constructorSignature";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.f8.ProtoBufUtil.a(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.g8.JvmProtoBuf$c.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.g8.JvmProtoBuf$c) o0).z();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.g8.JvmProtoBuf$c) o0).x();
                    o1 = ((api.f8.NameResolver) arg2).getString(i1);
                    block = 4; continue;
                case 3:
                    o1 = "<init>";
                case 4:
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.g8.JvmProtoBuf$c) o0).y();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.g8.JvmProtoBuf$c) o0).w();
                    arg1 = ((api.f8.NameResolver) arg2).getString(iA1);
                    block = 13; continue;
                case 7:
                    arg1 = ((api.d8.ProtoBuf$d) arg1).M();
                    o0 = "getValueParameterList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o2 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(arg1, i0);
                    ((api.java.util.ArrayList) o2).$init(i0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$u.class);
                    o3 = api.h8.JvmProtoBufUtil.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = api.f8.f.q(o0, arg3);
                    o0 = ((api.h8.JvmProtoBufUtil) o3).g(o0, arg2);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 11:
                    ((api.java.util.Collection) o2).add(o0);
                    block = 8; continue;
                case 12:
                    i9 = 56;
                    i10 = 0;
                    o10 = null;
                    o3 = "";
                    o4 = "(";
                    o5 = ")V";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    arg1 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                case 13:
                    arg2 = api.h8.JvmMemberSignature$b.$allocate();
                    ((api.h8.JvmMemberSignature$b) arg2).$init(o1, arg1);
                    return arg2;
            }
        }
    }

    /** c(Ld8/n;Lf8/c;Lf8/g;Z)Lh8/d$a; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.g8.JvmProtoBuf.d;
                    o1 = "propertySignature";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.f8.ProtoBufUtil.a(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.g8.JvmProtoBuf$d.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.g8.JvmProtoBuf$d) o0).F();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.g8.JvmProtoBuf$d) o0).A();
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    if (o0 != null) { block = 8; continue; }
                case 6:
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    arg4 = ((api.g8.JvmProtoBuf$b) o0).z();
                    if (arg4 == 0) { block = 11; continue; }
                case 10:
                    arg4 = ((api.g8.JvmProtoBuf$b) o0).x();
                    block = 12; continue;
                case 11:
                    arg4 = ((api.d8.ProtoBuf$n) arg1).d0();
                case 12:
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i2 = ((api.g8.JvmProtoBuf$b) o0).y();
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    iA1 = ((api.g8.JvmProtoBuf$b) o0).w();
                    arg1 = ((api.f8.NameResolver) arg2).getString(iA1);
                    block = 17; continue;
                case 15:
                    arg1 = api.f8.f.n(arg1, arg3);
                    arg1 = ((api.h8.JvmProtoBufUtil) self).g(arg1, arg2);
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    return o1;
                case 17:
                    arg3 = api.h8.JvmMemberSignature$a.$allocate();
                    arg2 = ((api.f8.NameResolver) arg2).getString(arg4);
                    ((api.h8.JvmMemberSignature$a) arg3).$init(arg2, arg1);
                    return arg3;
            }
        }
    }

    /** e(Ld8/i;Lf8/c;Lf8/g;)Lh8/d$b; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o3);
                    o3 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o3);
                    o3 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(o2, o3);
                    o3 = api.g8.JvmProtoBuf.b;
                    o4 = "methodSignature";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o3 = api.f8.ProtoBufUtil.a(o0, o3);
                    o3 = bridge.Runtime.cast(o3, api.g8.JvmProtoBuf$c.class);
                    if (o3 == null) { block = 3; continue; }
                case 1:
                    i4 = ((api.g8.JvmProtoBuf$c) o3).z();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    i4 = ((api.g8.JvmProtoBuf$c) o3).x();
                    block = 4; continue;
                case 3:
                    i4 = ((api.d8.ProtoBuf$i) arg1).e0();
                case 4:
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    i5 = ((api.g8.JvmProtoBuf$c) o3).y();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    i0 = ((api.g8.JvmProtoBuf$c) o3).w();
                    o0 = ((api.f8.NameResolver) o1).getString(i0);
                    o2 = self;
                    block = 18; continue;
                case 7:
                    o3 = api.f8.f.k(o0, o2);
                    o3 = api.f7.q.q(o3);
                    o5 = ((api.d8.ProtoBuf$i) arg1).q0();
                    o6 = "getValueParameterList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i8 = api.f7.q.x(o5, i7);
                    ((api.java.util.ArrayList) o6).$init(i8);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 8:
                    i8 = ((api.java.util.Iterator) o5).hasNext();
                    if (i8 == 0) { block = 10; continue; }
                case 9:
                    o8 = ((api.java.util.Iterator) o5).next();
                    o8 = bridge.Runtime.cast(o8, api.d8.ProtoBuf$u.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o8);
                    o8 = api.f8.f.q(o8, o2);
                    ((api.java.util.Collection) o6).add(o8);
                    block = 8; continue;
                case 10:
                    o3 = api.f7.q.H0(o3, o6);
                    o8 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o3, i7);
                    ((api.java.util.ArrayList) o8).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 15; continue; }
                case 12:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.d8.ProtoBuf$q.class);
                    o7 = api.h8.JvmProtoBufUtil.a;
                    o5 = ((api.h8.JvmProtoBufUtil) o7).g(o5, o1);
                    if (o5 != null) { block = 14; continue; }
                case 13:
                    return o6;
                case 14:
                    ((api.java.util.Collection) o8).add(o5);
                    block = 11; continue;
                case 15:
                    o0 = api.f8.f.m(o0, o2);
                    o2 = self;
                    o0 = ((api.h8.JvmProtoBufUtil) o2).g(o0, o1);
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    return o6;
                case 17:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    i15 = 56;
                    i16 = 0;
                    o16 = null;
                    o9 = "";
                    o10 = "(";
                    o11 = ")";
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o5 = api.f7.q.u0(o8, o9, o10, o11, i12, o13, o14, i15, o16);
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                case 18:
                    o3 = api.h8.JvmMemberSignature$b.$allocate();
                    o1 = ((api.f8.NameResolver) o1).getString(i4);
                    ((api.h8.JvmMemberSignature$b) o3).$init(o1, o0);
                    return o3;
            }
        }
    }

    /** g(Ld8/q;Lf8/c;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d8.ProtoBuf$q) arg1).m0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.d8.ProtoBuf$q) arg1).W();
                    arg1 = ((api.f8.NameResolver) arg2).a(iA1);
                    arg1 = api.h8.ClassMapperLite.b(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** k(Ljava/io/InputStream;[Ljava/lang/String;)Lh8/f; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.h8.JvmNameResolver$f.$allocate();
        o1 = api.h8.JvmProtoBufUtil.b;
        arg1 = api.g8.JvmProtoBuf$e.D(arg1, o1);
        o1 = "parseDelimitedFrom(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        ((api.h8.JvmNameResolver$f) o0).$init(arg1, arg2);
        return o0;
    }
}
