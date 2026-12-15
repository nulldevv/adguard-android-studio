package lowered.androidx.lifecycle;

/** LiveData.java (androidx.lifecycle.LiveData$1) */
public final class LiveData$1 {
    /** Landroidx/lifecycle/LiveData; */
    public Object this$0;

    /** <init>(Landroidx/lifecycle/LiveData;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.LiveData$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LiveData$1) self).this$0;
                    o0 = ((api.androidx.lifecycle.LiveData) o0).mDataLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.lifecycle.LiveData$1) self).this$0;
                        o1 = ((api.androidx.lifecycle.LiveData) o1).mPendingData;
                        o2 = ((api.androidx.lifecycle.LiveData$1) self).this$0;
                        o3 = api.androidx.lifecycle.LiveData.NOT_SET;
                        ((api.androidx.lifecycle.LiveData) o2).mPendingData = o3;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.androidx.lifecycle.LiveData$1) self).this$0;
                    ((api.androidx.lifecycle.LiveData) o0).setValue(o1);
                    return;
                case 3:
                    o1 = caughtError;
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    throw (Throwable) o1;
            }
        }
    }
}
