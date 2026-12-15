package lowered.y8;

/** DeserializedMemberDescriptor.kt (y8.j) */
public final class DeserializedMemberDescriptor$j {
    /** Ld8/n; */
    public Object J;
    /** Lf8/c; */
    public Object K;
    /** Lf8/g; */
    public Object L;
    /** Lf8/h; */
    public Object M;
    /** Ly8/f; */
    public Object N;

    /** <init>(LJ7/m;LJ7/V;LK7/g;LJ7/E;LJ7/u;ZLi8/f;LJ7/b$a;ZZZZZLd8/n;Lf8/c;Lf8/g;Lf8/h;Ly8/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, int arg9, int arg10, int arg11, int arg12, int arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o15 = self;
        o14 = arg14;
        o13 = arg15;
        o12 = arg16;
        o11 = arg17;
        o0 = "containingDeclaration";
        o1 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "annotations";
        o3 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "modality";
        o4 = arg4;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "visibility";
        o5 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "name";
        o7 = arg7;
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "kind";
        o8 = arg8;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "nameResolver";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "typeTable";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "versionRequirementTable";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o9 = api.J7.SourceElement.a;
        i16 = 0;
        o16 = null;
        o0 = self;
        o2 = arg2;
        i6 = arg6;
        i10 = arg9;
        i11 = arg10;
        i12 = arg13;
        i13 = i16;
        i14 = arg11;
        i15 = arg12;
        ((api.M7.PropertyDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, i10, i11, i12, i13, i14, i15);
        o1 = arg14;
        ((api.y8.DeserializedMemberDescriptor$j) o0).J = o1;
        o1 = arg15;
        ((api.y8.DeserializedMemberDescriptor$j) o0).K = o1;
        o1 = arg16;
        ((api.y8.DeserializedMemberDescriptor$j) o0).L = o1;
        o1 = arg17;
        ((api.y8.DeserializedMemberDescriptor$j) o0).M = o1;
        o1 = arg18;
        ((api.y8.DeserializedMemberDescriptor$j) o0).N = o1;
        return;
    }

    /** C()Lk8/q; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$j) self).c1();
        return o0;
    }

    /** M0(LJ7/m;LJ7/E;LJ7/u;LJ7/V;LJ7/b$a;Li8/f;LJ7/b0;)LM7/C; */
    public static Object M0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        o1 = arg1;
        o4 = arg2;
        o5 = arg3;
        o2 = arg4;
        o8 = arg5;
        o7 = arg6;
        o0 = "newOwner";
        o3 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "newModality";
        o3 = arg2;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "newVisibility";
        o3 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "kind";
        o3 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "newName";
        o3 = arg6;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "source";
        o3 = arg7;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o19 = api.y8.DeserializedMemberDescriptor$j.$allocate();
        o0 = o19;
        o3 = ((api.K7.AnnotatedImpl) self).getAnnotations();
        i6 = ((api.M7.VariableDescriptorWithInitializerImpl) self).c0();
        i9 = ((api.M7.PropertyDescriptorImpl) self).k0();
        i10 = ((api.M7.PropertyDescriptorImpl) self).isConst();
        i11 = ((api.y8.DeserializedMemberDescriptor$j) self).isExternal();
        i12 = ((api.M7.PropertyDescriptorImpl) self).L();
        i13 = ((api.M7.PropertyDescriptorImpl) self).J();
        o14 = ((api.y8.DeserializedMemberDescriptor$j) self).c1();
        o15 = ((api.y8.DeserializedMemberDescriptor$j) self).V();
        o16 = ((api.y8.DeserializedMemberDescriptor$j) self).P();
        o17 = ((api.y8.DeserializedMemberDescriptor$j) self).d1();
        o18 = ((api.y8.DeserializedMemberDescriptor$j) self).X();
        ((api.y8.DeserializedMemberDescriptor$j) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, i9, i10, i11, i12, i13, o14, o15, o16, o17, o18);
        return o19;
    }

    /** P()Lf8/g; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$j) self).L;
        return o0;
    }

    /** V()Lf8/c; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$j) self).K;
        return o0;
    }

    /** X()Ly8/f; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$j) self).N;
        return o0;
    }

    /** c1()Ld8/n; */
    public static Object c1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$j) self).J;
        return o0;
    }

    /** d1()Lf8/h; */
    public static Object d1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$j) self).M;
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.f8.Flags.E;
        o1 = ((api.y8.DeserializedMemberDescriptor$j) self).c1();
        i1 = ((api.d8.ProtoBuf$n) o1).b0();
        o0 = ((api.f8.Flags$b) o0).f(i1);
        o1 = "get(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }
}
