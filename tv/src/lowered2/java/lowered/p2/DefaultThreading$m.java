package lowered.p2;

/** DefaultThreading.kt (p2.m) */
public final class DefaultThreading$m {

    /** a(Ljava/lang/Throwable;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V */
    public static void a(Object failure, Object executorName, Object onUncaughtError) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "failure";
                    api.kotlin.jvm.internal.Intrinsics.f(failure, o0);
                    o0 = "executorName";
                    api.kotlin.jvm.internal.Intrinsics.f(executorName, o0);
                    o0 = "onUncaughtError";
                    api.kotlin.jvm.internal.Intrinsics.f(onUncaughtError, o0);
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function2) onUncaughtError).invoke(failure, executorName);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    onUncaughtError = caughtError;
                    api.m6.Exceptions$a.a(onUncaughtError, failure);
                case 4:
                    try {
                        api.p2.DefaultThreading$p.c(onUncaughtError, executorName);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    return;
            }
        }
    }
}
