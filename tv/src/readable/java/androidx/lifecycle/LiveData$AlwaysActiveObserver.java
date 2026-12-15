package androidx.lifecycle;

import androidx.lifecycle.LiveData$ObserverWrapper;

/** LiveData.java */
class LiveData$AlwaysActiveObserver extends LiveData$ObserverWrapper {
    final LiveData this$0;

    public LiveData$AlwaysActiveObserver(LiveData this$0, Observer observer) {
        super(this$0, observer);
        this.this$0 = this$0;
    }

    public boolean shouldBeActive() {
        return true;
    }
}
