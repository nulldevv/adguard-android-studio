package lowered.androidx.lifecycle;

/** androidx.lifecycle.ComputableLiveData$_liveData$1 */
public final class ComputableLiveData$_liveData$1 {
    /** Landroidx/lifecycle/ComputableLiveData; */
    public Object this$0;

    /** <init>(Landroidx/lifecycle/ComputableLiveData;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.ComputableLiveData$_liveData$1) self).this$0 = arg1;
        ((api.androidx.lifecycle.LiveData) self).$init();
        return;
    }

    /** onActive()V */
    public static void onActive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.lifecycle.ComputableLiveData$_liveData$1) self).this$0;
        o0 = ((api.androidx.lifecycle.ComputableLiveData) o0).getExecutor$lifecycle_livedata_release();
        o1 = ((api.androidx.lifecycle.ComputableLiveData$_liveData$1) self).this$0;
        o1 = ((api.androidx.lifecycle.ComputableLiveData) o1).refreshRunnable;
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        return;
    }
}
