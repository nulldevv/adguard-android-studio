package lowered.U6;

/** ValueParameterDescriptorImpl.kt (U6.L$a) */
public final class ValueParameterDescriptorImpl$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.U6.ValueParameterDescriptorImpl$a) self).$init();
        return;
    }

    /** a(LR6/a;LR6/k0;ILS6/g;Lq7/f;LI7/G;ZZZLI7/G;LR6/b0;LB6/a;)LU6/L; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null;
        int i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "containingDeclaration";
                    o2 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "annotations";
                    o5 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    o0 = "name";
                    o6 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
                    o0 = "outType";
                    o7 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                    o0 = "source";
                    o12 = arg11;
                    api.kotlin.jvm.internal.Intrinsics.f(o12, o0);
                    if (arg12 != null) { block = 2; continue; }
                case 1:
                    o0 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    o7 = arg6;
                    i8 = arg7;
                    i9 = arg8;
                    i10 = arg9;
                    o11 = arg10;
                    o12 = arg11;
                    ((api.U6.ValueParameterDescriptorImpl) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12);
                    block = 3; continue;
                case 2:
                    o0 = api.U6.ValueParameterDescriptorImpl$b.$allocate();
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    o7 = arg6;
                    i8 = arg7;
                    i9 = arg8;
                    i10 = arg9;
                    o11 = arg10;
                    o12 = arg11;
                    o13 = arg12;
                    ((api.U6.ValueParameterDescriptorImpl$b) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12, o13);
                case 3:
                    return o0;
            }
        }
    }
}
