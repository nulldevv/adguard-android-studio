package lowered.androidx.work.impl.utils;

/** LiveDataUtils.java (androidx.work.impl.utils.LiveDataUtils$1$1) */
public final class LiveDataUtils$1$1 {
    /** Landroidx/work/impl/utils/LiveDataUtils$1; */
    public Object this$0;
    /** Ljava/lang/Object; */
    public Object val$input;

    /** <init>(Landroidx/work/impl/utils/LiveDataUtils$1;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.utils.LiveDataUtils$1$1) self).this$0 = arg1;
        ((api.androidx.work.impl.utils.LiveDataUtils$1$1) self).val$input = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.LiveDataUtils$1$1) self).this$0;
                    o0 = ((api.androidx.work.impl.utils.LiveDataUtils$1) o0).val$lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.LiveDataUtils$1$1) self).this$0;
                        o1 = ((api.androidx.work.impl.utils.LiveDataUtils$1) o1).val$mappingMethod;
                        o2 = ((api.androidx.work.impl.utils.LiveDataUtils$1$1) self).val$input;
                        o1 = ((api.androidx.arch.core.util.Function) o1).apply(o2);
                        o2 = ((api.androidx.work.impl.utils.LiveDataUtils$1$1) self).this$0;
                        o3 = ((api.androidx.work.impl.utils.LiveDataUtils$1) o2).mCurrentOutput;
                        if (o3 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.work.impl.utils.LiveDataUtils$1) o2).mCurrentOutput = o1;
                        o2 = ((api.androidx.work.impl.utils.LiveDataUtils$1) o2).val$outputLiveData;
                        ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        if (o3 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i2 = ((api.java.lang.Object) o3).$equals(o1);
                        if (i2 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.androidx.work.impl.utils.LiveDataUtils$1$1) self).this$0;
                        ((api.androidx.work.impl.utils.LiveDataUtils$1) o2).mCurrentOutput = o1;
                        o2 = ((api.androidx.work.impl.utils.LiveDataUtils$1) o2).val$outputLiveData;
                        ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    throw (Throwable) o1;
            }
        }
    }
}
