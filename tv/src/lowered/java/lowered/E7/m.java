package lowered.E7;

/** context.kt (E7.m) */
public final class m {
    /** LE7/k; */
    public Object a;
    /** Ln7/c; */
    public Object b;
    /** LR6/m; */
    public Object c;
    /** Ln7/g; */
    public Object d;
    /** Ln7/h; */
    public Object e;
    /** Ln7/a; */
    public Object f;
    /** LG7/f; */
    public Object g;
    /** LE7/E; */
    public Object h;
    /** LE7/x; */
    public Object i;

    /** <init>(LE7/k;Ln7/c;LR6/m;Ln7/g;Ln7/h;Ln7/a;LG7/f;LE7/E;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "components";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "containingDeclaration";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = "versionRequirementTable";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = "metadataVersion";
                    api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
                    o0 = "typeParameters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg9, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.E7.m) self).a = arg1;
                    ((api.E7.m) self).b = arg2;
                    ((api.E7.m) self).c = arg3;
                    ((api.E7.m) self).d = arg4;
                    ((api.E7.m) self).e = arg5;
                    ((api.E7.m) self).f = arg6;
                    ((api.E7.m) self).g = arg7;
                    o0 = api.E7.TypeDeserializer$E.$allocate();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Deserializer for \"";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.R6.Named) arg3).getName();
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    iA2 = 34;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA2);
                    arg5 = ((api.java.lang.StringBuilder) arg1).$toString();
                    if (arg7 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.G7.DeserializedContainerSource$f) arg7).c();
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg6 = arg1;
                    block = 5; continue;
                case 4:
                    arg1 = "[container not found]";
                    block = 3; continue;
                case 5:
                    arg1 = o0;
                    arg2 = self;
                    arg3 = arg8;
                    arg4 = arg9;
                    ((api.E7.TypeDeserializer$E) arg1).$init(arg2, arg3, arg4, arg5, arg6);
                    ((api.E7.m) self).h = o0;
                    arg1 = api.E7.MemberDeserializer.$allocate();
                    ((api.E7.MemberDeserializer) arg1).$init(self);
                    ((api.E7.m) self).i = arg1;
                    return;
            }
        }
    }

    /** b(LE7/m;LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;ILjava/lang/Object;)LE7/m; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA3 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 4;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg4 = ((api.E7.m) arg1).b;
                case 2:
                    o3 = arg4;
                    iA3 = arg8 & 8;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg5 = ((api.E7.m) arg1).d;
                case 4:
                    o4 = arg5;
                    iA3 = arg8 & 16;
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    arg6 = ((api.E7.m) arg1).e;
                case 6:
                    o5 = arg6;
                    iA3 = arg8 & 32;
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    arg7 = ((api.E7.m) arg1).f;
                case 8:
                    o6 = arg7;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    arg1 = ((api.E7.m) o0).a(o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** a(LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;)LE7/m; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = "descriptor";
                    o5 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    o1 = "typeParameterProtos";
                    o11 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o1);
                    o1 = "nameResolver";
                    o4 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o1);
                    o1 = "typeTable";
                    o6 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o1);
                    o1 = "versionRequirementTable";
                    o2 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o1 = "metadataVersion";
                    o8 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o1);
                    o1 = api.E7.m.$allocate();
                    o3 = ((api.E7.m) o0).a;
                    i7 = api.n7.i.b(arg6);
                    if (i7 == 0) { block = 2; continue; }
                case 1:
                    o7 = o2;
                    block = 3; continue;
                case 2:
                    o2 = ((api.E7.m) o0).e;
                    block = 1; continue;
                case 3:
                    o9 = ((api.E7.m) o0).g;
                    o10 = ((api.E7.m) o0).h;
                    o2 = o1;
                    o4 = arg3;
                    o5 = arg1;
                    o6 = arg4;
                    o8 = arg6;
                    o11 = arg2;
                    ((api.E7.m) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11);
                    return o1;
            }
        }
    }

    /** c()LE7/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).a;
        return o0;
    }

    /** d()LG7/f; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).g;
        return o0;
    }

    /** e()LR6/m; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).c;
        return o0;
    }

    /** f()LE7/x; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).i;
        return o0;
    }

    /** g()Ln7/c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).b;
        return o0;
    }

    /** h()LH7/n; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).a;
        o0 = ((api.E7.k) o0).u();
        return o0;
    }

    /** i()LE7/E; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).h;
        return o0;
    }

    /** j()Ln7/g; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).d;
        return o0;
    }

    /** k()Ln7/h; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.m) self).e;
        return o0;
    }
}
