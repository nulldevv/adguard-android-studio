package lowered.b2;

/** RelatedToLoggingLevelExtensions.kt (b2.l0) */
public final class RelatedToLoggingLevelExtensions {

    /** a(Lcom/adguard/android/storage/LogLevel;)Le7/n; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.b2.RelatedToLoggingLevelExtensions$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.e7.Tuples$n.$allocate();
                    i0 = api.e.l.oh;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.l.nh;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.e7.Tuples$n) arg1).$init(o0, o1);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.e7.Tuples$n.$allocate();
                    i0 = api.e.l.rh;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.l.qh;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.e7.Tuples$n) arg1).$init(o0, o1);
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Lb2/k0;Landroid/app/Activity;Lcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "currentLogLevel";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = "setLogLevel";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg1);
        arg1 = "sourceView";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg1);
        o4 = api.b2.RelatedToLoggingLevelExtensions$b.$allocate();
        ((api.b2.RelatedToLoggingLevelExtensions$b) o4).$init(arg3, arg2, arg4);
        i5 = 4;
        i6 = 0;
        o6 = null;
        o1 = "LogLevel default dialog";
        i2 = 0;
        o2 = null;
        o0 = arg2;
        o3 = arg5;
        api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
        return;
    }
}
