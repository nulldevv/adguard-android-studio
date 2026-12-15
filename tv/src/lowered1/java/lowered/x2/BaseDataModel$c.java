package lowered.x2;

/** BaseDataModel.kt (x2.a$c) */
public final class BaseDataModel$c {
    /** Lx2/a; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    /** Lkotlin/jvm/internal/F; */
    public Object j;

    /** <init>(Lx2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/F;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.x2.BaseDataModel$c) self).e = arg1;
        ((api.x2.BaseDataModel$c) self).i = arg2;
        ((api.x2.BaseDataModel$c) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x2.BaseDataModel$c) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.x2.BaseDataModel.d(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.x2.BaseDataModel$c) self).i;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o1 = ((api.x2.BaseDataModel$c) self).e;
                    o2 = ((api.x2.BaseDataModel$c) self).j;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        api.x2.BaseDataModel.f(o1, o0);
                        o3 = api.x2.BaseDataModel.c(o1);
                        o2 = ((api.kotlin.jvm.internal.Ref$F) o2).e;
                        if (o3 != o2) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i2 = 0;
                        o2 = null;
                        api.x2.BaseDataModel.e(o1, o2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o2 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o1);
                    return o0;
                case 8:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
                case 9:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
