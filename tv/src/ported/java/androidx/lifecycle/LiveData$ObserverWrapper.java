package androidx.lifecycle;

/** LiveData.java */
abstract class LiveData$ObserverWrapper {
    boolean mActive;
    int mLastVersion;
    final androidx.lifecycle.Observer mObserver;
    final androidx.lifecycle.LiveData this$0;

    public LiveData$ObserverWrapper(androidx.lifecycle.LiveData liveData, androidx.lifecycle.Observer observer) {
        this.this$0 = liveData;
        this.mLastVersion = -1;
        this.mObserver = observer;
    }

    public void activeStateChanged(boolean flag) {
        boolean flag2 = this.mActive;
        if (flag != flag2) {
            this.mActive = flag;
            androidx.lifecycle.LiveData liveData = this.this$0;
            if (!flag) {
                liveData.changeActiveCounter(-1);
                boolean flag3 = this.mActive;
                if (!flag3) {
                    return;
                }
                androidx.lifecycle.LiveData liveData2 = this.this$0;
                liveData2.dispatchingValue(this);
                return;
            }
            liveData.changeActiveCounter(1);
            boolean flag4 = this.mActive;
            if (!flag4) {
                return;
            }
            androidx.lifecycle.LiveData liveData3 = this.this$0;
            liveData3.dispatchingValue(this);
            return;
        }
    }

    public void detachObserver() {

    }

    public boolean isAttachedTo(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        return false;
    }

    public abstract boolean shouldBeActive();
}
