package lowered.b8;

/** AbstractBinaryClassAnnotationLoader.kt (b8.b) */
public abstract class b {
    /** Lb8/b$b; */
    public static Object b;
    /** Lb8/r; */
    public Object a;

    /** p(Lb8/t;)Lb8/b$a; */
    public abstract Object p(Object arg1);

    /** t()Lh8/e; */
    public abstract Object t();

    /** w(Li8/b;LJ7/b0;Ljava/util/List;)Lb8/t$a; */
    public abstract Object w(Object arg1, Object arg2, Object arg3);

    /** x(Ld8/b;Lf8/c;)Ljava/lang/Object; */
    public abstract Object x(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b8.AbstractBinaryClassAnnotationLoader$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b8.AbstractBinaryClassAnnotationLoader$b) o0).$init(o1);
        api.b8.b.b = o0;
        return;
    }

    /** <init>(Lb8/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinClassFinder";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.b8.b) self).a = arg1;
        return;
    }

    /** n(Lb8/b;Lw8/A;Lb8/w;ZZLjava/lang/Boolean;ZILjava/lang/Object;)Ljava/util/List; */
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
                    o0 = ((api.b8.b) o2).m(o3, o4, i5, i6, o7, i8);
                    return o0;
                case 14:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = "Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations";
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** s(Lb8/b;Lk8/q;Lf8/c;Lf8/g;Lw8/b;ZILjava/lang/Object;)Lb8/w; */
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
                    arg1 = ((api.b8.b) o0).r(o1, o2, o3, o4, i5);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: getCallableSignature";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A(Lw8/A$a;)Lb8/t; */
    public static Object A(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.w8.ProtoContainer) arg1).c();
                    i0 = (arg1 instanceof api.b8.KotlinJvmBinarySourceElement ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.b8.KotlinJvmBinarySourceElement.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.b8.KotlinJvmBinarySourceElement) arg1).d();
                case 5:
                    return o1;
            }
        }
    }

    /** b(Lw8/A;Ld8/g;)Ljava/util/List; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.b8.MemberSignature.b;
        o1 = ((api.w8.ProtoContainer) arg1).b();
        iA2 = ((api.d8.ProtoBuf$g) arg2).F();
        arg2 = ((api.f8.NameResolver) o1).getString(iA2);
        o1 = arg1;
        o1 = bridge.Runtime.cast(o1, api.w8.ProtoContainer$a.class);
        o1 = ((api.w8.ProtoContainer$a) o1).e();
        o1 = ((api.i8.ClassId) o1).c();
        o2 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o1 = api.h8.ClassMapperLite.b(o1);
        o4 = ((api.b8.MemberSignature$a) o0).a(arg2, o1);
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
        arg1 = api.b8.b.n(o2, o3, o4, i5, i6, o7, i8, i9, o10);
        return arg1;
    }

    /** d(Lw8/A$a;)Ljava/util/List; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.b8.b) self).A(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i1 = 1;
                    ((api.java.util.ArrayList) arg1).$init(i1);
                    o1 = api.b8.AbstractBinaryClassAnnotationLoader$e.$allocate();
                    ((api.b8.AbstractBinaryClassAnnotationLoader$e) o1).$init(self, arg1);
                    o2 = ((api.b8.b) self).q(o0);
                    ((api.b8.KotlinJvmBinaryClass) o0).c(o1, o2);
                    return arg1;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Class for loading annotations is not found: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.w8.ProtoContainer$a) arg1).a();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lw8/A;Lk8/q;Lw8/b;ILd8/u;)Ljava/util/List; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "callableProto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o3 = ((api.w8.ProtoContainer) arg1).b();
                    o4 = ((api.w8.ProtoContainer) arg1).d();
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg2;
                    o5 = arg3;
                    arg3 = api.b8.b.s(o1, o2, o3, o4, o5, i6, i7, o8);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.b8.b) self).l(arg1, arg2);
                    arg4 = arg4 + iA2;
                    arg2 = api.b8.MemberSignature.b;
                    o2 = ((api.b8.MemberSignature$a) arg2).e(arg3, arg4);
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
                    arg1 = api.b8.b.n(o0, o1, o2, i3, i4, o5, i6, i7, o8);
                    return arg1;
                case 2:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** f(Lw8/A;Lk8/q;Lw8/b;)Ljava/util/List; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o2);
                    o2 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o2);
                    o2 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o2);
                    o2 = api.w8.AnnotatedCallableKind.PROPERTY;
                    if (arg3 != o2) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.d8.ProtoBuf$n.class);
                    o2 = api.b8.b$c.PROPERTY;
                    o0 = ((api.b8.b) self).z(arg1, o0, o2);
                    return o0;
                case 2:
                    o4 = ((api.w8.ProtoContainer) arg1).b();
                    o5 = ((api.w8.ProtoContainer) arg1).d();
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o3 = arg2;
                    o6 = arg3;
                    o2 = api.b8.b.s(o2, o3, o4, o5, o6, i7, i8, o9);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o0 = api.f7.q.m();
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
                    o0 = api.b8.b.n(o0, o1, o2, i3, i4, o5, i6, i7, o8);
                    return o0;
            }
        }
    }

    /** g(Ld8/q;Lf8/c;)Ljava/util/List; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.g8.JvmProtoBuf.f;
                    arg1 = ((api.k8.GeneratedMessageLite$d) arg1).u(o0);
                    o0 = "getExtension(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.d8.ProtoBuf$b.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = ((api.b8.b) self).x(o1, arg2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** h(Lw8/A;Ld8/n;)Ljava/util/List; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.b8.b$c.DELEGATE_FIELD;
        arg1 = ((api.b8.b) self).z(arg1, arg2, o0);
        return arg1;
    }

    /** i(Lw8/A;Ld8/n;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.b8.b$c.BACKING_FIELD;
        arg1 = ((api.b8.b) self).z(arg1, arg2, o0);
        return arg1;
    }

    /** j(Ld8/s;Lf8/c;)Ljava/util/List; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.g8.JvmProtoBuf.h;
                    arg1 = ((api.k8.GeneratedMessageLite$d) arg1).u(o0);
                    o0 = "getExtension(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.d8.ProtoBuf$b.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = ((api.b8.b) self).x(o1, arg2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** k(Lw8/A;Lk8/q;Lw8/b;)Ljava/util/List; */
    public static Object k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o3 = ((api.w8.ProtoContainer) arg1).b();
                    o4 = ((api.w8.ProtoContainer) arg1).d();
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg2;
                    o5 = arg3;
                    arg2 = api.b8.b.s(o1, o2, o3, o4, o5, i6, i7, o8);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = api.b8.MemberSignature.b;
                    i0 = 0;
                    o0 = null;
                    o3 = ((api.b8.MemberSignature$a) arg3).e(arg2, i0);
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
                    arg1 = api.b8.b.n(o1, o2, o3, i4, i5, o6, i7, i8, o9);
                    return arg1;
                case 2:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** l(Lw8/A;Lk8/q;)I */
    public static int l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.d8.ProtoBuf$i ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$i.class);
                    iA1 = api.f8.f.g(arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 2:
                    i1 = i2;
                    block = 11; continue;
                case 3:
                    i0 = (arg2 instanceof api.d8.ProtoBuf$n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.d8.ProtoBuf$n.class);
                    iA1 = api.f8.f.h(arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 5:
                    block = 2; continue;
                case 6:
                    i0 = (arg2 instanceof api.d8.ProtoBuf$d ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    arg2 = "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.w8.ProtoContainer$a.class);
                    arg2 = ((api.w8.ProtoContainer$a) arg1).g();
                    o0 = api.d8.ProtoBuf$c$c$c.ENUM_CLASS;
                    if (arg2 != o0) { block = 9; continue; }
                case 8:
                    i1 = 2;
                    block = 11; continue;
                case 9:
                    iA1 = ((api.w8.ProtoContainer$a) arg1).i();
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

    /** m(Lw8/A;Lb8/w;ZZLjava/lang/Boolean;Z)Ljava/util/List; */
    public static Object m(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null, oA3 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b8.b.b;
                    o6 = ((api.b8.b) self).a;
                    o7 = ((api.b8.b) self).t();
                    o1 = arg1;
                    i2 = arg3;
                    i3 = arg4;
                    o4 = arg5;
                    i5 = arg6;
                    oA3 = ((api.b8.AbstractBinaryClassAnnotationLoader$b) o0).a(o1, i2, i3, o4, i5, o6, o7);
                    arg1 = ((api.b8.b) self).o(arg1, oA3);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    arg1 = ((api.b8.b) self).p(arg1);
                    arg1 = ((api.b8.AbstractBinaryClassAnnotationLoader$a) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.f7.q.m();
                case 4:
                    return arg1;
            }
        }
    }

    /** o(Lw8/A;Lb8/t;)Lb8/t; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 != null) { block = 4; continue; }
                case 1:
                    iA2 = (arg1 instanceof api.w8.ProtoContainer$a ? 1 : 0);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.w8.ProtoContainer$a.class);
                    arg2 = ((api.b8.b) self).A(arg1);
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    return arg2;
            }
        }
    }

    /** q(Lb8/t;)[B */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "kotlinClass";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** r(Lk8/q;Lf8/c;Lf8/g;Lw8/b;Z)Lb8/w; */
    public static Object r(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA4 = 0;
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
                    o0 = "kind";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    i0 = (arg1 instanceof api.d8.ProtoBuf$d ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg4 = api.b8.MemberSignature.b;
                    oA5 = api.h8.JvmProtoBufUtil.a;
                    arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$d.class);
                    arg1 = ((api.h8.JvmProtoBufUtil) oA5).b(arg1, arg2, arg3);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = ((api.b8.MemberSignature$a) arg4).b(arg1);
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.d8.ProtoBuf$i ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg4 = api.b8.MemberSignature.b;
                    oA5 = api.h8.JvmProtoBufUtil.a;
                    arg1 = bridge.Runtime.cast(arg1, api.d8.ProtoBuf$i.class);
                    arg1 = ((api.h8.JvmProtoBufUtil) oA5).e(arg1, arg2, arg3);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o1 = ((api.b8.MemberSignature$a) arg4).b(arg1);
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.d8.ProtoBuf$n ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 9:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.k8.GeneratedMessageLite$d.class);
                    o2 = api.g8.JvmProtoBuf.d;
                    o3 = "propertySignature";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o0 = api.f8.ProtoBufUtil.a(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.g8.JvmProtoBuf$d.class);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o2 = api.b8.b$d.a;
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
                    o2 = bridge.Runtime.cast(o2, api.d8.ProtoBuf$n.class);
                    i5 = 1;
                    i6 = 1;
                    o3 = arg2;
                    o4 = arg3;
                    i7 = arg5;
                    o1 = api.b8.AbstractBinaryClassAnnotationLoader$c.a(o2, o3, o4, i5, i6, i7);
                    block = 20; continue;
                case 16:
                    iA1 = ((api.g8.JvmProtoBuf$d) o0).H();
                    if (iA1 == 0) { block = 20; continue; }
                case 17:
                    arg1 = api.b8.MemberSignature.b;
                    arg3 = ((api.g8.JvmProtoBuf$d) o0).C();
                    arg4 = "getSetter(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg4);
                    o1 = ((api.b8.MemberSignature$a) arg1).c(arg2, arg3);
                    block = 20; continue;
                case 18:
                    iA1 = ((api.g8.JvmProtoBuf$d) o0).G();
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.b8.MemberSignature.b;
                    arg3 = ((api.g8.JvmProtoBuf$d) o0).B();
                    arg4 = "getGetter(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg4);
                    o1 = ((api.b8.MemberSignature$a) arg1).c(arg2, arg3);
                case 20:
                    return o1;
            }
        }
    }

    /** u()Lb8/r; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b8.b) self).a;
        return o0;
    }

    /** v(Li8/b;)Z */
    public static int v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.i8.ClassId) arg1).g();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.i8.ClassId) arg1).j();
                    o0 = ((api.i8.Name) o0).d();
                    o2 = "Container";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.b8.b) self).a;
                    o2 = ((api.b8.b) self).t();
                    arg1 = api.b8.KotlinClassFinder$s.b(o0, arg1, o2);
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = api.F7.SpecialJvmAnnotations.a;
                    iA1 = ((api.F7.SpecialJvmAnnotations) o0).c(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** y(Li8/b;LJ7/b0;Ljava/util/List;)Lb8/t$a; */
    public static Object y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotationClassId";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.F7.SpecialJvmAnnotations.a;
                    o0 = ((api.F7.SpecialJvmAnnotations) o0).b();
                    i0 = ((api.java.util.Set) o0).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.b8.b) self).w(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** z(Lw8/A;Ld8/n;Lb8/b$c;)Ljava/util/List; */
    public static Object z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    o1 = api.f8.Flags.B;
                    i2 = ((api.d8.ProtoBuf$n) arg2).b0();
                    o8 = ((api.f8.Flags$b) o1).f(i2);
                    o1 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o1);
                    ((api.java.lang.Boolean) o8).booleanValue();
                    i9 = api.h8.JvmProtoBufUtil.f(arg2);
                    o1 = api.b8.b$c.PROPERTY;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    o11 = ((api.w8.ProtoContainer) arg1).b();
                    o12 = ((api.w8.ProtoContainer) arg1).d();
                    i16 = 40;
                    i17 = 0;
                    o17 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 1;
                    i15 = 0;
                    o15 = null;
                    o10 = arg2;
                    o5 = api.b8.AbstractBinaryClassAnnotationLoader$c.b(o10, o11, o12, i13, i14, i15, i16, o17);
                    if (o5 != null) { block = 3; continue; }
                case 2:
                    o0 = api.f7.q.m();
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
                    o0 = api.b8.b.n(o3, o4, o5, i6, i7, o8, i9, i10, o11);
                    return o0;
                case 4:
                    o11 = ((api.w8.ProtoContainer) arg1).b();
                    o12 = ((api.w8.ProtoContainer) arg1).d();
                    i16 = 48;
                    i17 = 0;
                    o17 = null;
                    i13 = 1;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o10 = arg2;
                    o5 = api.b8.AbstractBinaryClassAnnotationLoader$c.b(o10, o11, o12, i13, i14, i15, i16, o17);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o0 = api.f7.q.m();
                    return o0;
                case 6:
                    o1 = ((api.b8.MemberSignature) o5).a();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = "$delegate";
                    i6 = 0;
                    o6 = null;
                    i1 = api.N8.o.P(o1, o4, i6, i2, o3);
                    o2 = api.b8.b$c.DELEGATE_FIELD;
                    if (o0 != o2) { block = 8; continue; }
                case 7:
                    i6 = 1;
                case 8:
                    if (i1 == i6) { block = 10; continue; }
                case 9:
                    o0 = api.f7.q.m();
                    return o0;
                case 10:
                    i7 = 1;
                    i6 = 1;
                    o3 = self;
                    o4 = arg1;
                    o0 = ((api.b8.b) o3).m(o4, o5, i6, i7, o8, i9);
                    return o0;
            }
        }
    }
}
