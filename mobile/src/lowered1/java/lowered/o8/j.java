package lowered.o8;

/** constantValues.kt (o8.j) */
public final class j {
    /** Li8/b; */
    public Object b;
    /** Li8/f; */
    public Object c;

    /** <init>(Li8/b;Li8/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "enumClassId";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "enumEntryName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.e7.Tuples$t.a(arg1, arg2);
        ((api.o8.g) self).$init(o0);
        ((api.o8.j) self).b = arg1;
        ((api.o8.j) self).c = arg2;
        return;
    }

    /** a(LJ7/H;)LA8/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o8.j) self).b;
                    arg1 = api.J7.x.a(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = api.m8.DescriptorUtils.A(arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.J7.ClassDescriptor) arg1).r();
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.C8.ErrorTypeKind.ERROR_ENUM_TYPE;
                    o0 = ((api.o8.j) self).b;
                    o0 = ((api.i8.ClassId) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = ((api.o8.j) self).c;
                    o2 = ((api.i8.Name) o2).$toString();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o2};
                    o0 = api.C8.ErrorUtils.d(arg1, o0);
                case 8:
                    return o0;
            }
        }
    }

    /** c()Li8/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.j) self).c;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.o8.j) self).b;
        o1 = ((api.i8.ClassId) o1).j();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 46;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ((api.o8.j) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
