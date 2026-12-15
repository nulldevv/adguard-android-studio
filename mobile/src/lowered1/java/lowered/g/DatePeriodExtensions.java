package lowered.g;

/** DatePeriodExtensions.kt (g.e) */
public final class DatePeriodExtensions {

    /** a(Lcom/adguard/android/storage/DatePeriod;Landroid/content/Context;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.g.DatePeriodExtensions$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    o1 = "getString(...)";
                    if (iA0 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA0 != i0) { block = 5; continue; }
                case 4:
                    iA0 = api.e.l.SA;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA0 = api.e.l.TA;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 9; continue;
                case 7:
                    iA0 = api.e.l.UA;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 9; continue;
                case 8:
                    iA0 = api.e.l.VA;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                case 9:
                    return arg1;
            }
        }
    }

    /** b(Lcom/adguard/android/storage/DatePeriod;)LL5/l; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.g.DatePeriodExtensions$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA0 != i0) { block = 5; continue; }
                case 4:
                    arg1 = api.L5.a.$allocate();
                    ((api.L5.a) arg1).$init();
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.L5.TimeRangeUnit$e.$allocate();
                    ((api.L5.TimeRangeUnit$e) arg1).$init();
                    block = 9; continue;
                case 7:
                    arg1 = api.L5.TimeRangeUnit$f.$allocate();
                    ((api.L5.TimeRangeUnit$f) arg1).$init();
                    block = 9; continue;
                case 8:
                    arg1 = api.L5.TimeRangeUnit$d.$allocate();
                    ((api.L5.TimeRangeUnit$d) arg1).$init();
                case 9:
                    return arg1;
            }
        }
    }
}
