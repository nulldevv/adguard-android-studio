package lowered.p2;

/** p2.m */
public final class m {

    /** a(Ljava/lang/Throwable;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "failure";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "executorName";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "onUncaughtError";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function2) arg3).invoke(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    arg3 = caughtError;
                    api.m6.a.a(arg3, arg1);
                case 4:
                    try {
                        api.p2.p.c(arg3, arg2);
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
