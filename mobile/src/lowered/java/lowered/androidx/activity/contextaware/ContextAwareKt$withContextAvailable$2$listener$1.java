package lowered.androidx.activity.contextaware;

/** ContextAware.kt (androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) */
public final class ContextAwareKt$withContextAvailable$2$listener$1 {
    /** LP8/l; */
    public Object $co;
    /** Lkotlin/jvm/functions/Function1; */
    public Object $onContextAvailable;

    /** <init>(LP8/l;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$co = arg1;
        ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$onContextAvailable = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onContextAvailable(Landroid/content/Context;)V */
    public static void onContextAvailable(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$co;
                    o1 = ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$onContextAvailable;
                case 1:
                    try {
                        o2 = api.e7.Result$o.e;
                        context = ((api.kotlin.jvm.functions.Function1) o1).invoke(context);
                        context = api.e7.Result$o.a(context);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    o1 = api.e7.Result$o.e;
                    context = api.e7.Result$p.a(context);
                    context = api.e7.Result$o.a(context);
                case 4:
                    ((api.j7.Continuation$d) o0).resumeWith(context);
                    return;
            }
        }
    }
}
