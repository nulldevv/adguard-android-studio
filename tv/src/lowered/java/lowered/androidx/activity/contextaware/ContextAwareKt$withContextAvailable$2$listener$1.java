package lowered.androidx.activity.contextaware;

/** androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1 */
public final class ContextAwareKt$withContextAvailable$2$listener$1 {
    /** LX7/l; */
    public Object $co;
    /** Lkotlin/jvm/functions/Function1; */
    public Object $onContextAvailable;

    /** <init>(LX7/l;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$co = arg1;
        ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$onContextAvailable = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onContextAvailable(Landroid/content/Context;)V */
    public static void onContextAvailable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$co;
                    o1 = ((api.androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$listener$1) self).$onContextAvailable;
                case 1:
                    try {
                        o2 = api.m6.o.e;
                        arg1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
                        arg1 = api.m6.o.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o1 = api.m6.o.e;
                    arg1 = api.m6.p.a(arg1);
                    arg1 = api.m6.o.a(arg1);
                case 4:
                    ((api.r6.d) o0).resumeWith(arg1);
                    return;
            }
        }
    }
}
