package lowered.w7;

/** constantValues.kt (w7.j) */
public final class j {
    /** Lq7/b; */
    public Object b;
    /** Lq7/f; */
    public Object c;

    /** <init>(Lq7/b;Lq7/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "enumClassId";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "enumEntryName";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.m6.Tuples$t.a(arg1, arg2);
        ((api.w7.g) self).$init(o0);
        ((api.w7.j) self).b = arg1;
        ((api.w7.j) self).c = arg2;
        return;
    }

    /** a(LR6/H;)LI7/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.w7.j) self).b;
                    arg1 = api.R6.x.a(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = api.u7.DescriptorUtils.A(arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.R6.ClassDescriptor) arg1).r();
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.K7.ErrorTypeKind.ERROR_ENUM_TYPE;
                    o0 = ((api.w7.j) self).b;
                    o0 = ((api.q7.ClassId) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o2 = ((api.w7.j) self).c;
                    o2 = ((api.q7.Name) o2).$toString();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o1);
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o2};
                    o0 = api.K7.ErrorUtils.d(arg1, o0);
                case 8:
                    return o0;
            }
        }
    }

    /** c()Lq7/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.j) self).c;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.w7.j) self).b;
        o1 = ((api.q7.ClassId) o1).j();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 46;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ((api.w7.j) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
