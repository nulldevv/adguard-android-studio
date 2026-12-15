package lowered.j7;

/** AbstractBinaryClassAnnotationLoader.kt (j7.b) */
public abstract class b {
    /** Lj7/b$b; */
    public static Object b;
    /** Lj7/r; */
    public Object a;

    /** p(Lj7/t;)Lj7/b$a; */
    public abstract Object p(Object arg1);

    /** t()Lp7/e; */
    public abstract Object t();

    /** w(Lq7/b;LR6/b0;Ljava/util/List;)Lj7/t$a; */
    public abstract Object w(Object arg1, Object arg2, Object arg3);

    /** x(Ll7/b;Ln7/c;)Ljava/lang/Object; */
    public abstract Object x(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j7.AbstractBinaryClassAnnotationLoader$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j7.AbstractBinaryClassAnnotationLoader$b) o0).$init(o1);
        api.j7.b.b = o0;
        return;
    }

    /** <init>(Lj7/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinClassFinder";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.j7.b) self).a = arg1;
        return;
    }

    /** n(Lj7/b;LE7/A;Lj7/w;ZZLjava/lang/Boolean;ZILjava/lang/Object;)Ljava/util/List; */
    public static Object n(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg9 != null) { block = 14; continue; }
                case 1:
                    i0 = arg8 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i5 = i1;
                    block = 4; continue;
                case 3:
                    i5 = arg4;
                case 4:
                    i0 = arg8 & 8;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i6 = i1;
                    block = 7; continue;
                case 6:
                    i6 = arg5;
                case 7:
                    i0 = arg8 & 16;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = 0;
                    o0 = null;
                    o7 = o0;
                    block = 10; continue;
                case 9:
                    o7 = arg6;
                case 10:
                    i0 = arg8 & 32;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i8 = i1;
                    block = 13; continue;
                case 12:
                    i8 = arg7;
                case 13:
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o0 = ((api.j7.b) o2).m(o3, o4, i5, i6, o7, i8);
                    return o0;
                case 14:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = "Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations";
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** s(Lj7/b;Ls7/q;Ln7/c;Ln7/g;LE7/b;ZILjava/lang/Object;)Lj7/w; */
    public static Object s(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg8 != null) { block = 4; continue; }
                case 1:
                    arg7 = arg7 & 16;
                    if (arg7 == 0) { block = 3; continue; }
                case 2:
                    arg6 = 0;
                    oA5 = null;
                case 3:
                    i5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    arg1 = ((api.j7.b) o0).r(o1, o2, o3, o4, i5);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: getCallableSignature";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A(LE7/A$a;)Lj7/t; */
    public static Object A(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.E7.ProtoContainer) arg1).c();
                    i0 = (arg1 instanceof api.j7.KotlinJvmBinarySourceElement ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.j7.KotlinJvmBinarySourceElement.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.j7.KotlinJvmBinarySourceElement) arg1).d();
                case 5:
                    return o1;
            }
        }
    }

    /** a(LE7/A;Ll7/n;)Ljava/util/List; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.j7.b$c.BACKING_FIELD;
        arg1 = ((api.j7.b) self).z(arg1, arg2, o0);
        return arg1;
    }

    /** c(LE7/A$a;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.j7.b) self).A(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i1 = 1;
                    ((api.java.util.ArrayList) arg1).$init(i1);
                    o1 = api.j7.AbstractBinaryClassAnnotationLoader$e.$allocate();
                    ((api.j7.AbstractBinaryClassAnnotationLoader$e) o1).$init(self, arg1);
                    o2 = ((api.j7.b) self).q(o0);
                    ((api.j7.KotlinJvmBinaryClass) o0).c(o1, o2);
                    return arg1;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Class for loading annotations is not found: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.E7.ProtoContainer$a) arg1).a();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Ll7/s;Ln7/c;)Ljava/util/List; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.o7.JvmProtoBuf.h;
                    arg1 = ((api.s7.GeneratedMessageLite$d) arg1).u(o0);
                    o0 = "getExtension(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$b.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = ((api.j7.b) self).x(o1, arg2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** e(LE7/A;Ll7/g;)Ljava/util/List; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.j7.MemberSignature.b;
        o1 = ((api.E7.ProtoContainer) arg1).b();
        iA2 = ((api.l7.ProtoBuf$g) arg2).F();
        arg2 = ((api.n7.NameResolver) o1).getString(iA2);
        o1 = arg1;
        o1 = bridge.Runtime.cast(o1, api.E7.ProtoContainer$a.class);
        o1 = ((api.E7.ProtoContainer$a) o1).e();
        o1 = ((api.q7.ClassId) o1).c();
        o2 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = api.p7.ClassMapperLite.b(o1);
        o4 = ((api.j7.MemberSignature$a) o0).a(arg2, o1);
        i9 = 60;
        i10 = 0;
        o10 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o2 = self;
        o3 = arg1;
        arg1 = api.j7.b.n(o2, o3, o4, i5, i6, o7, i8, i9, o10);
        return arg1;
    }

    /** f(LE7/A;Ls7/q;LE7/b;)Ljava/util/List; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    o2 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o2);
                    o2 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o2);
                    o2 = api.E7.AnnotatedCallableKind.PROPERTY;
                    if (arg3 != o2) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.l7.ProtoBuf$n.class);
                    o2 = api.j7.b$c.PROPERTY;
                    o0 = ((api.j7.b) self).z(arg1, o0, o2);
                    return o0;
                case 2:
                    o4 = ((api.E7.ProtoContainer) arg1).b();
                    o5 = ((api.E7.ProtoContainer) arg1).d();
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o3 = arg2;
                    o6 = arg3;
                    o2 = api.j7.b.s(o2, o3, o4, o5, o6, i7, i8, o9);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o0 = api.n6.q.m();
                    return o0;
                case 4:
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o1 = arg1;
                    o0 = api.j7.b.n(o0, o1, o2, i3, i4, o5, i6, i7, o8);
                    return o0;
            }
        }
    }

    /** g(LE7/A;Ls7/q;LE7/b;ILl7/u;)Ljava/util/List; */
    public static Object g(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "callableProto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o3 = ((api.E7.ProtoContainer) arg1).b();
                    o4 = ((api.E7.ProtoContainer) arg1).d();
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg2;
                    o5 = arg3;
                    arg3 = api.j7.b.s(o1, o2, o3, o4, o5, i6, i7, o8);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.j7.b) self).l(arg1, arg2);
                    arg4 = arg4 + iA2;
                    arg2 = api.j7.MemberSignature.b;
                    o2 = ((api.j7.MemberSignature$a) arg2).e(arg3, arg4);
                    i7 = 60;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o1 = arg1;
                    arg1 = api.j7.b.n(o0, o1, o2, i3, i4, o5, i6, i7, o8);
                    return arg1;
                case 2:
                    arg1 = api.n6.q.m();
                    return arg1;
            }
        }
    }

    /** h(Ll7/q;Ln7/c;)Ljava/util/List; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.o7.JvmProtoBuf.f;
                    arg1 = ((api.s7.GeneratedMessageLite$d) arg1).u(o0);
                    o0 = "getExtension(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$b.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = ((api.j7.b) self).x(o1, arg2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** i(LE7/A;Ls7/q;LE7/b;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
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
                    o3 = ((api.E7.ProtoContainer) arg1).b();
                    o4 = ((api.E7.ProtoContainer) arg1).d();
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg2;
                    o5 = arg3;
                    arg2 = api.j7.b.s(o1, o2, o3, o4, o5, i6, i7, o8);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = api.j7.MemberSignature.b;
                    i0 = 0;
                    o0 = null;
                    o3 = ((api.j7.MemberSignature$a) arg3).e(arg2, i0);
                    i8 = 60;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = self;
                    o2 = arg1;
                    arg1 = api.j7.b.n(o1, o2, o3, i4, i5, o6, i7, i8, o9);
                    return arg1;
                case 2:
                    arg1 = api.n6.q.m();
                    return arg1;
            }
        }
    }

    /** k(LE7/A;Ll7/n;)Ljava/util/List; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.j7.b$c.DELEGATE_FIELD;
        arg1 = ((api.j7.b) self).z(arg1, arg2, o0);
        return arg1;
    }

    /** l(LE7/A;Ls7/q;)I */
    public static int l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.l7.ProtoBuf$i ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$i.class);
                    iA1 = api.n7.f.g(arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 2:
                    i1 = i2;
                    block = 11; continue;
                case 3:
                    i0 = (arg2 instanceof api.l7.ProtoBuf$n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.l7.ProtoBuf$n.class);
                    iA1 = api.n7.f.h(arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 5:
                    block = 2; continue;
                case 6:
                    i0 = (arg2 instanceof api.l7.ProtoBuf$d ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    arg2 = "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.E7.ProtoContainer$a.class);
                    arg2 = ((api.E7.ProtoContainer$a) arg1).g();
                    o0 = api.l7.ProtoBuf$c$c$c.ENUM_CLASS;
                    if (arg2 != o0) { block = 9; continue; }
                case 8:
                    i1 = 2;
                    block = 11; continue;
                case 9:
                    iA1 = ((api.E7.ProtoContainer$a) arg1).i();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    block = 2; continue;
                case 11:
                    return i1;
                case 12:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported message: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(LE7/A;Lj7/w;ZZLjava/lang/Boolean;Z)Ljava/util/List; */
    public static Object m(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null, oA3 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j7.b.b;
                    o6 = ((api.j7.b) self).a;
                    o7 = ((api.j7.b) self).t();
                    o1 = arg1;
                    i2 = arg3;
                    i3 = arg4;
                    o4 = arg5;
                    i5 = arg6;
                    oA3 = ((api.j7.AbstractBinaryClassAnnotationLoader$b) o0).a(o1, i2, i3, o4, i5, o6, o7);
                    arg1 = ((api.j7.b) self).o(arg1, oA3);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    arg1 = ((api.j7.b) self).p(arg1);
                    arg1 = ((api.j7.AbstractBinaryClassAnnotationLoader$a) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.n6.q.m();
                case 4:
                    return arg1;
            }
        }
    }

    /** o(LE7/A;Lj7/t;)Lj7/t; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 != null) { block = 4; continue; }
                case 1:
                    iA2 = (arg1 instanceof api.E7.ProtoContainer$a ? 1 : 0);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.E7.ProtoContainer$a.class);
                    arg2 = ((api.j7.b) self).A(arg1);
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    return arg2;
            }
        }
    }

    /** q(Lj7/t;)[B */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "kotlinClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** r(Ls7/q;Ln7/c;Ln7/g;LE7/b;Z)Lj7/w; */
    public static Object r(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    i0 = (arg1 instanceof api.l7.ProtoBuf$d ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg4 = api.j7.MemberSignature.b;
                    oA5 = api.p7.JvmProtoBufUtil.a;
                    arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$d.class);
                    arg1 = ((api.p7.JvmProtoBufUtil) oA5).b(arg1, arg2, arg3);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = ((api.j7.MemberSignature$a) arg4).b(arg1);
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.l7.ProtoBuf$i ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg4 = api.j7.MemberSignature.b;
                    oA5 = api.p7.JvmProtoBufUtil.a;
                    arg1 = bridge.Runtime.cast(arg1, api.l7.ProtoBuf$i.class);
                    arg1 = ((api.p7.JvmProtoBufUtil) oA5).e(arg1, arg2, arg3);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o1 = ((api.j7.MemberSignature$a) arg4).b(arg1);
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.l7.ProtoBuf$n ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 9:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.s7.GeneratedMessageLite$d.class);
                    o2 = api.o7.JvmProtoBuf.d;
                    o3 = "propertySignature";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o0 = api.n7.ProtoBufUtil.a(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.o7.JvmProtoBuf$d.class);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o2 = api.j7.b$d.a;
                    iA4 = ((api.java.lang.Enum) arg4).ordinal();
                    iA4 = ((int[]) o2)[iA4];
                    i2 = 1;
                    if (iA4 == i2) { block = 18; continue; }
                case 12:
                    i2 = 2;
                    if (iA4 == i2) { block = 16; continue; }
                case 13:
                    i0 = 3;
                    if (iA4 == i0) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.l7.ProtoBuf$n.class);
                    i5 = 1;
                    i6 = 1;
                    o3 = arg2;
                    o4 = arg3;
                    i7 = arg5;
                    o1 = api.j7.AbstractBinaryClassAnnotationLoader$c.a(o2, o3, o4, i5, i6, i7);
                    block = 20; continue;
                case 16:
                    iA1 = ((api.o7.JvmProtoBuf$d) o0).H();
                    if (iA1 == 0) { block = 20; continue; }
                case 17:
                    arg1 = api.j7.MemberSignature.b;
                    arg3 = ((api.o7.JvmProtoBuf$d) o0).C();
                    arg4 = "getSetter(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg4);
                    o1 = ((api.j7.MemberSignature$a) arg1).c(arg2, arg3);
                    block = 20; continue;
                case 18:
                    iA1 = ((api.o7.JvmProtoBuf$d) o0).G();
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.j7.MemberSignature.b;
                    arg3 = ((api.o7.JvmProtoBuf$d) o0).B();
                    arg4 = "getGetter(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg4);
                    o1 = ((api.j7.MemberSignature$a) arg1).c(arg2, arg3);
                case 20:
                    return o1;
            }
        }
    }

    /** u()Lj7/r; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j7.b) self).a;
        return o0;
    }

    /** v(Lq7/b;)Z */
    public static int v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.q7.ClassId) arg1).g();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.q7.ClassId) arg1).j();
                    o0 = ((api.q7.Name) o0).e();
                    o2 = "Container";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.j7.b) self).a;
                    o2 = ((api.j7.b) self).t();
                    arg1 = api.j7.KotlinClassFinder$s.b(o0, arg1, o2);
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = api.N6.SpecialJvmAnnotations.a;
                    iA1 = ((api.N6.SpecialJvmAnnotations) o0).c(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** y(Lq7/b;LR6/b0;Ljava/util/List;)Lj7/t$a; */
    public static Object y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotationClassId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.N6.SpecialJvmAnnotations.a;
                    o0 = ((api.N6.SpecialJvmAnnotations) o0).b();
                    i0 = ((api.java.util.Set) o0).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.j7.b) self).w(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** z(LE7/A;Ll7/n;Lj7/b$c;)Ljava/util/List; */
    public static Object z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    o1 = api.n7.Flags.B;
                    i2 = ((api.l7.ProtoBuf$n) arg2).b0();
                    o8 = ((api.n7.Flags$b) o1).f(i2);
                    o1 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o1);
                    ((api.java.lang.Boolean) o8).booleanValue();
                    i9 = api.p7.JvmProtoBufUtil.f(arg2);
                    o1 = api.j7.b$c.PROPERTY;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    o11 = ((api.E7.ProtoContainer) arg1).b();
                    o12 = ((api.E7.ProtoContainer) arg1).d();
                    i16 = 40;
                    i17 = 0;
                    o17 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 1;
                    i15 = 0;
                    o15 = null;
                    o10 = arg2;
                    o5 = api.j7.AbstractBinaryClassAnnotationLoader$c.b(o10, o11, o12, i13, i14, i15, i16, o17);
                    if (o5 != null) { block = 3; continue; }
                case 2:
                    o0 = api.n6.q.m();
                    return o0;
                case 3:
                    i10 = 8;
                    i11 = 0;
                    o11 = null;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    o3 = self;
                    o4 = arg1;
                    o0 = api.j7.b.n(o3, o4, o5, i6, i7, o8, i9, i10, o11);
                    return o0;
                case 4:
                    o11 = ((api.E7.ProtoContainer) arg1).b();
                    o12 = ((api.E7.ProtoContainer) arg1).d();
                    i16 = 48;
                    i17 = 0;
                    o17 = null;
                    i13 = 1;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o10 = arg2;
                    o5 = api.j7.AbstractBinaryClassAnnotationLoader$c.b(o10, o11, o12, i13, i14, i15, i16, o17);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o0 = api.n6.q.m();
                    return o0;
                case 6:
                    o1 = ((api.j7.MemberSignature) o5).a();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = "$delegate";
                    i6 = 0;
                    o6 = null;
                    i1 = api.V7.o.P(o1, o4, i6, i2, o3);
                    o2 = api.j7.b$c.DELEGATE_FIELD;
                    if (o0 != o2) { block = 8; continue; }
                case 7:
                    i6 = 1;
                case 8:
                    if (i1 == i6) { block = 10; continue; }
                case 9:
                    o0 = api.n6.q.m();
                    return o0;
                case 10:
                    i7 = 1;
                    i6 = 1;
                    o3 = self;
                    o4 = arg1;
                    o0 = ((api.j7.b) o3).m(o4, o5, i6, i7, o8, i9);
                    return o0;
            }
        }
    }
}
