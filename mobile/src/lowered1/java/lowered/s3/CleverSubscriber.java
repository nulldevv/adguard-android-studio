package lowered.s3;

/** CleverSubscriber.kt (s3.a) */
public final class CleverSubscriber {
    /** Ls3/a$a; */
    public static Object n;
    /** LC3/n; */
    public static Object o;
    /** Lkotlin/jvm/functions/Function1; */
    public Object lambda;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s3.CleverSubscriber$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s3.CleverSubscriber$a) o0).$init(o1);
        api.s3.CleverSubscriber.n = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.s3.CleverSubscriber.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.s3.CleverSubscriber.o = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object lambda) throws Throwable {
        Object o0 = null;
        o0 = "lambda";
        api.kotlin.jvm.internal.Intrinsics.g(lambda, o0);
        ((api.s3.Subscriber) self).$init(lambda);
        ((api.s3.CleverSubscriber) self).lambda = lambda;
        return;
    }

    /** accept(Ljava/lang/Object;)V */
    public static void accept(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "t";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.s3.CleverSubscriber.o;
                case 1:
                    try {
                        i1 = (arg1 instanceof api.m3.Commons$r ? 1 : 0);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.s3.Subscriber) self).dispose();
                        arg1 = "The clever subscriber disposed";
                        ((api.C3.Logger) o0).debug(arg1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.s3.CleverSubscriber) self).lambda;
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
                        arg1 = "The clever subscriber processed a new data chunk";
                        ((api.C3.Logger) o0).debug(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = "Error occurred while receiver\'s lambda disposing";
                    ((api.C3.Logger) o0).error(o1, arg1);
                case 7:
                    return;
            }
        }
    }
}
