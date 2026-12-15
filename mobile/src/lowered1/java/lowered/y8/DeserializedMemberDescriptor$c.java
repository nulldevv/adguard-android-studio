package lowered.y8;

/** DeserializedMemberDescriptor.kt (y8.c) */
public final class DeserializedMemberDescriptor$c {
    /** Ld8/d; */
    public Object M;
    /** Lf8/c; */
    public Object N;
    /** Lf8/g; */
    public Object O;
    /** Lf8/h; */
    public Object P;
    /** Ly8/f; */
    public Object Q;

    /** <init>(LJ7/e;LJ7/l;LK7/g;ZLJ7/b$a;Ld8/d;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg6;
                    o9 = arg7;
                    o10 = arg8;
                    o11 = arg9;
                    o0 = "containingDeclaration";
                    o1 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "annotations";
                    o3 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "kind";
                    o5 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
                    o0 = "versionRequirementTable";
                    api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
                    if (arg11 != null) { block = 2; continue; }
                case 1:
                    o0 = api.J7.SourceElement.a;
                    o6 = o0;
                    block = 3; continue;
                case 2:
                    o6 = arg11;
                case 3:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    o5 = arg5;
                    ((api.M7.ClassConstructorDescriptorImpl) o0).$init(o1, o2, o3, i4, o5, o6);
                    ((api.y8.DeserializedMemberDescriptor$c) o7).M = o8;
                    ((api.y8.DeserializedMemberDescriptor$c) o7).N = o9;
                    ((api.y8.DeserializedMemberDescriptor$c) o7).O = o10;
                    ((api.y8.DeserializedMemberDescriptor$c) o7).P = o11;
                    o0 = arg10;
                    ((api.y8.DeserializedMemberDescriptor$c) o7).Q = o0;
                    return;
            }
        }
    }

    /** <init>(LJ7/e;LJ7/l;LK7/g;ZLJ7/b$a;Ld8/d;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, int arg12, Object arg13) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg12;
                    i0 = i0 & 1024;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o12 = o0;
                    block = 3; continue;
                case 2:
                    o12 = arg11;
                case 3:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    o6 = arg5;
                    o7 = arg6;
                    o8 = arg7;
                    o9 = arg8;
                    o10 = arg9;
                    o11 = arg10;
                    ((api.y8.DeserializedMemberDescriptor$c) o1).$init(o2, o3, o4, i5, o6, o7, o8, o9, o10, o11, o12);
                    return;
            }
        }
    }

    /** C()Lk8/q; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$c) self).q1();
        return o0;
    }

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberDescriptor$c) self).p1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** P()Lf8/g; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$c) self).O;
        return o0;
    }

    /** V()Lf8/c; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$c) self).N;
        return o0;
    }

    /** X()Ly8/f; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$c) self).Q;
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** l1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/f; */
    public static Object l1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberDescriptor$c) self).p1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** p1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)Ly8/c; */
    public static Object p1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i2 = 0, i6 = 0;
        o0 = arg1;
        o1 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
        o1 = "kind";
        o7 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(o7, o1);
        o1 = "annotations";
        o5 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o1);
        o1 = "source";
        o13 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o1);
        o1 = api.y8.DeserializedMemberDescriptor$c.$allocate();
        o3 = o0;
        o3 = bridge.Runtime.cast(o3, api.J7.ClassDescriptor.class);
        o4 = arg2;
        o4 = bridge.Runtime.cast(o4, api.J7.ConstructorDescriptor.class);
        o0 = self;
        i6 = ((api.M7.ClassConstructorDescriptorImpl) o0).L;
        o8 = ((api.y8.DeserializedMemberDescriptor$c) self).q1();
        o9 = ((api.y8.DeserializedMemberDescriptor$c) self).V();
        o10 = ((api.y8.DeserializedMemberDescriptor$c) self).P();
        o11 = ((api.y8.DeserializedMemberDescriptor$c) self).r1();
        o12 = ((api.y8.DeserializedMemberDescriptor$c) self).X();
        o2 = o1;
        ((api.y8.DeserializedMemberDescriptor$c) o2).$init(o3, o4, o5, i6, o7, o8, o9, o10, o11, o12, o13);
        i2 = ((api.M7.FunctionDescriptorImpl) self).N0();
        ((api.M7.FunctionDescriptorImpl) o1).V0(i2);
        return o1;
    }

    /** q1()Ld8/d; */
    public static Object q1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$c) self).M;
        return o0;
    }

    /** r1()Lf8/h; */
    public static Object r1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$c) self).P;
        return o0;
    }
}
