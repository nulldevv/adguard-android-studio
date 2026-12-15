package lowered.androidx.window.embedding;

/** SplitController.kt (androidx.window.embedding.SplitController$Companion) */
public final class SplitController$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.embedding.SplitController$Companion) self).$init();
        return;
    }

    /** getInstance()Landroidx/window/embedding/SplitController; */
    public static Object getInstance(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.window.embedding.SplitController.access$getGlobalInstance$cp();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.window.embedding.SplitController.access$getGlobalLock$cp();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 2:
                    try {
                        o1 = api.androidx.window.embedding.SplitController.access$getGlobalInstance$cp();
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.window.embedding.SplitController.$allocate();
                        i2 = 0;
                        o2 = null;
                        ((api.androidx.window.embedding.SplitController) o1).$init(o2);
                        api.androidx.window.embedding.SplitController.access$setGlobalInstance$cp(o1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    block = 8; continue;
                case 7:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
                case 8:
                    o0 = api.androidx.window.embedding.SplitController.access$getGlobalInstance$cp();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    return o0;
            }
        }
    }

    /** initialize(Landroid/content/Context;I)V */
    public static void initialize2(Object self, Object context, int staticRuleResourceId) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = api.androidx.window.embedding.SplitRuleParser.$allocate();
                    ((api.androidx.window.embedding.SplitRuleParser) o0).$init();
                    context = ((api.androidx.window.embedding.SplitRuleParser) o0).parseSplitRules(context, staticRuleResourceId);
                    oA2 = ((api.androidx.window.embedding.SplitController$Companion) self).getInstance();
                    if (context != null) { block = 2; continue; }
                case 1:
                    context = api.n6.V.d();
                case 2:
                    api.androidx.window.embedding.SplitController.access$setStaticSplitRules(oA2, context);
                    return;
            }
        }
    }
}
