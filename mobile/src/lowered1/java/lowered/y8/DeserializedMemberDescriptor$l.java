package lowered.y8;

/** DeserializedMemberDescriptor.kt (y8.l) */
public final class DeserializedMemberDescriptor$l {
    /** Ld8/r; */
    public Object r;
    /** Lf8/c; */
    public Object s;
    /** Lf8/g; */
    public Object t;
    /** Lf8/h; */
    public Object u;
    /** Ly8/f; */
    public Object v;
    /** LA8/O; */
    public Object w;
    /** LA8/O; */
    public Object x;
    /** Ljava/util/List; */
    public Object y;
    /** LA8/O; */
    public Object z;

    /** <init>(Lz8/n;LJ7/m;LK7/g;Li8/f;LJ7/u;Ld8/r;Lf8/c;Lf8/g;Lf8/h;Ly8/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        o7 = self;
        o8 = arg6;
        o9 = arg7;
        o10 = arg8;
        o11 = arg9;
        o0 = "storageManager";
        o1 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "containingDeclaration";
        o2 = arg2;
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "annotations";
        o3 = arg3;
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "name";
        o4 = arg4;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "visibility";
        o6 = arg5;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "nameResolver";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "typeTable";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "versionRequirementTable";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o5 = api.J7.SourceElement.a;
        o0 = "NO_SOURCE";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
        o0 = self;
        ((api.M7.AbstractTypeAliasDescriptor) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.y8.DeserializedMemberDescriptor$l) o7).r = o8;
        ((api.y8.DeserializedMemberDescriptor$l) o7).s = o9;
        ((api.y8.DeserializedMemberDescriptor$l) o7).t = o10;
        ((api.y8.DeserializedMemberDescriptor$l) o7).u = o11;
        o0 = arg10;
        ((api.y8.DeserializedMemberDescriptor$l) o7).v = o0;
        return;
    }

    /** J0()Ljava/util/List; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberDescriptor$l) self).y;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "typeConstructorParameters";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** L0()Ld8/r; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$l) self).r;
        return o0;
    }

    /** M0()Lf8/h; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$l) self).u;
        return o0;
    }

    /** N0(Ljava/util/List;LA8/O;LA8/O;)V */
    public static void N0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "declaredTypeParameters";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "underlyingType";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "expandedType";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.M7.AbstractTypeAliasDescriptor) self).K0(arg1);
        ((api.y8.DeserializedMemberDescriptor$l) self).w = arg2;
        ((api.y8.DeserializedMemberDescriptor$l) self).x = arg3;
        arg1 = api.J7.h0.d(self);
        ((api.y8.DeserializedMemberDescriptor$l) self).y = arg1;
        arg1 = ((api.M7.AbstractTypeAliasDescriptor) self).G0();
        ((api.y8.DeserializedMemberDescriptor$l) self).z = arg1;
        return;
    }

    /** O0(LA8/q0;)LJ7/f0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "substitutor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.A8.TypeSubstitutor) arg1).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.y8.DeserializedMemberDescriptor$l.$allocate();
                    o2 = ((api.M7.AbstractTypeAliasDescriptor) self).b0();
                    o3 = ((api.M7.DeclarationDescriptorNonRootImpl) self).b();
                    o1 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    o4 = ((api.K7.AnnotatedImpl) self).getAnnotations();
                    o1 = "<get-annotations>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o1);
                    o5 = ((api.M7.DeclarationDescriptorImpl) self).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
                    o6 = ((api.M7.AbstractTypeAliasDescriptor) self).getVisibility();
                    o7 = ((api.y8.DeserializedMemberDescriptor$l) self).L0();
                    o8 = ((api.y8.DeserializedMemberDescriptor$l) self).V();
                    o9 = ((api.y8.DeserializedMemberDescriptor$l) self).P();
                    o10 = ((api.y8.DeserializedMemberDescriptor$l) self).M0();
                    o11 = ((api.y8.DeserializedMemberDescriptor$l) self).X();
                    o1 = o0;
                    ((api.y8.DeserializedMemberDescriptor$l) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11);
                    o1 = ((api.M7.AbstractTypeAliasDescriptor) self).t();
                    o2 = ((api.y8.DeserializedMemberDescriptor$l) self).a0();
                    o3 = api.A8.Variance.INVARIANT;
                    o2 = ((api.A8.TypeSubstitutor) arg1).n(o2, o3);
                    o4 = "safeSubstitute(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o2 = api.A8.TypeSubstitution$p0.a(o2);
                    o5 = ((api.y8.DeserializedMemberDescriptor$l) self).S();
                    arg1 = ((api.A8.TypeSubstitutor) arg1).n(o5, o3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o4);
                    arg1 = api.A8.TypeSubstitution$p0.a(arg1);
                    ((api.y8.DeserializedMemberDescriptor$l) o0).N0(o1, o2, arg1);
                    return o0;
            }
        }
    }

    /** P()Lf8/g; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$l) self).t;
        return o0;
    }

    /** S()LA8/O; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberDescriptor$l) self).x;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "expandedType";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** V()Lf8/c; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$l) self).s;
        return o0;
    }

    /** X()Ly8/f; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberDescriptor$l) self).v;
        return o0;
    }

    /** a0()LA8/O; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberDescriptor$l) self).w;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "underlyingType";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** c(LA8/q0;)LJ7/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedMemberDescriptor$l) self).O0(arg1);
        return arg1;
    }

    /** q()LJ7/e; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberDescriptor$l) self).S();
                    i0 = api.A8.KotlinType$I.a(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    o0 = ((api.y8.DeserializedMemberDescriptor$l) self).S();
                    o0 = ((api.A8.KotlinType$G) o0).J0();
                    o0 = ((api.A8.TypeConstructor) o0).r();
                    i2 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                case 4:
                    return o1;
            }
        }
    }

    /** r()LA8/O; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberDescriptor$l) self).z;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "defaultTypeImpl";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }
}
