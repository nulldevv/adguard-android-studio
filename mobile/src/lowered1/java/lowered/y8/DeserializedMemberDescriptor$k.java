package lowered.y8;

/** DeserializedMemberDescriptor.kt (y8.k) */
public final class DeserializedMemberDescriptor$k {
    /** Ld8/i; */
    public Object L;
    /** Lf8/c; */
    public Object M;
    /** Lf8/g; */
    public Object N;
    /** Lf8/h; */
    public Object O;
    /** Ly8/f; */
    public Object P;

    /** <init>(LJ7/m;LJ7/a0;LK7/g;Li8/f;LJ7/b$a;Ld8/i;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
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
                    o0 = "name";
                    o4 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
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
                    o4 = arg4;
                    o5 = arg5;
                    ((api.M7.SimpleFunctionDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, o6);
                    ((api.y8.DeserializedMemberDescriptor$k) o7).L = o8;
                    ((api.y8.DeserializedMemberDescriptor$k) o7).M = o9;
                    ((api.y8.DeserializedMemberDescriptor$k) o7).N = o10;
                    ((api.y8.DeserializedMemberDescriptor$k) o7).O = o11;
                    o0 = arg10;
                    ((api.y8.DeserializedMemberDescriptor$k) o7).P = o0;
                    return;
            }
        }
    }

    /** <init>(LJ7/m;LJ7/a0;LK7/g;Li8/f;LJ7/b$a;Ld8/i;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, int arg12, Object arg13) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0;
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
                    o5 = arg4;
                    o6 = arg5;
                    o7 = arg6;
                    o8 = arg7;
                    o9 = arg8;
                    o10 = arg9;
                    o11 = arg10;
                    ((api.y8.DeserializedMemberDescriptor$k) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    return;
            }
        }
    }

    /** C()Lk8/q; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$k) self).m1();
        return o0;
    }

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newOwner";
                    o2 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "kind";
                    o6 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
                    o0 = "annotations";
                    o4 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
                    o0 = "source";
                    o12 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
                    o0 = api.y8.DeserializedMemberDescriptor$k.$allocate();
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.J7.SimpleFunctionDescriptor.class);
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.M7.DeclarationDescriptorImpl) self).getName();
                    o5 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    o5 = o1;
                    block = 3; continue;
                case 2:
                    o5 = arg4;
                case 3:
                    o7 = ((api.y8.DeserializedMemberDescriptor$k) self).m1();
                    o8 = ((api.y8.DeserializedMemberDescriptor$k) self).V();
                    o9 = ((api.y8.DeserializedMemberDescriptor$k) self).P();
                    o10 = ((api.y8.DeserializedMemberDescriptor$k) self).n1();
                    o11 = ((api.y8.DeserializedMemberDescriptor$k) self).X();
                    o1 = o0;
                    o2 = arg1;
                    o4 = arg5;
                    o6 = arg3;
                    o12 = arg6;
                    ((api.y8.DeserializedMemberDescriptor$k) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    i1 = ((api.M7.FunctionDescriptorImpl) self).N0();
                    ((api.M7.FunctionDescriptorImpl) o0).V0(i1);
                    return o0;
            }
        }
    }

    /** P()Lf8/g; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$k) self).N;
        return o0;
    }

    /** V()Lf8/c; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$k) self).M;
        return o0;
    }

    /** X()Ly8/f; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$k) self).P;
        return o0;
    }

    /** m1()Ld8/i; */
    public static Object m1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$k) self).L;
        return o0;
    }

    /** n1()Lf8/h; */
    public static Object n1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$k) self).O;
        return o0;
    }
}
