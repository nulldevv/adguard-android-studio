package lowered.androidx.activity;

/** FullyDrawnReporter.kt (androidx.activity.FullyDrawnReporterKt) */
public final class FullyDrawnReporterKt {

    /** reportWhenComplete(Landroidx/activity/FullyDrawnReporter;Lkotlin/jvm/functions/Function1;Lr6/d;)Ljava/lang/Object; */
    public static Object reportWhenComplete(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1.class);
                    i1 = ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).label;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).label = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1.$allocate();
                    ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).$init(arg3);
                case 4:
                    arg3 = ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).result;
                    o1 = api.s6.b.d();
                    i2 = ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).label;
                    i3 = 1;
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    if (i2 != i3) { block = 10; continue; }
                case 6:
                    arg1 = ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.activity.FullyDrawnReporter.class);
                case 7:
                    try {
                        api.m6.Result$p.b(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 16; continue;
                case 9:
                    arg2 = caughtError;
                    block = 17; continue;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    api.m6.Result$p.b(arg3);
                    ((api.androidx.activity.FullyDrawnReporter) arg1).addReporter();
                    iA2 = ((api.androidx.activity.FullyDrawnReporter) arg1).isFullyDrawnReported();
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 13:
                    try {
                        ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).L$0 = arg1;
                        ((api.androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1) o0).label = i3;
                        arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    if (arg2 != o1) { block = 16; continue; }
                case 15:
                    return o1;
                case 16:
                    api.kotlin.jvm.internal.o.b(i3);
                    ((api.androidx.activity.FullyDrawnReporter) arg1).removeReporter();
                    api.kotlin.jvm.internal.o.a(i3);
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 17:
                    api.kotlin.jvm.internal.o.b(i3);
                    ((api.androidx.activity.FullyDrawnReporter) arg1).removeReporter();
                    api.kotlin.jvm.internal.o.a(i3);
                    throw (Throwable) arg2;
            }
        }
    }

    /** reportWhenComplete$$forInline(Landroidx/activity/FullyDrawnReporter;Lkotlin/jvm/functions/Function1;Lr6/d;)Ljava/lang/Object; */
    public static Object reportWhenComplete$$forInline(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.FullyDrawnReporter) arg1).addReporter();
                    i0 = ((api.androidx.activity.FullyDrawnReporter) arg1).isFullyDrawnReported();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 2:
                    i0 = 1;
                case 3:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.kotlin.jvm.internal.o.b(i0);
                    ((api.androidx.activity.FullyDrawnReporter) arg1).removeReporter();
                    api.kotlin.jvm.internal.o.a(i0);
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 5:
                    arg2 = caughtError;
                    api.kotlin.jvm.internal.o.b(i0);
                    ((api.androidx.activity.FullyDrawnReporter) arg1).removeReporter();
                    api.kotlin.jvm.internal.o.a(i0);
                    throw (Throwable) arg2;
            }
        }
    }
}
