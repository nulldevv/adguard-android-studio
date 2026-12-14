package lowered.androidx.lifecycle;

/** androidx.lifecycle.LiveData$AlwaysActiveObserver */
public final class LiveData$AlwaysActiveObserver {
    /** Landroidx/lifecycle/LiveData; */
    public Object this$0;

    /** <init>(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/Observer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.lifecycle.LiveData$AlwaysActiveObserver) self).this$0 = arg1;
        ((api.androidx.lifecycle.LiveData$ObserverWrapper) self).$init(arg1, arg2);
        return;
    }

    /** shouldBeActive()Z */
    public static int shouldBeActive(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
