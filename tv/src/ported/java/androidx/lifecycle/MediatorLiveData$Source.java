package androidx.lifecycle;

/** MediatorLiveData.java */
class MediatorLiveData$Source implements androidx.lifecycle.Observer {
    final androidx.lifecycle.LiveData mLiveData;
    final androidx.lifecycle.Observer mObserver;
    int mVersion;

    public MediatorLiveData$Source(androidx.lifecycle.LiveData liveData, androidx.lifecycle.Observer observer) {
        this.mVersion = -1;
        this.mLiveData = liveData;
        this.mObserver = observer;
    }

    public void onChanged(Object object) {
        int value = this.mVersion;
        androidx.lifecycle.LiveData liveData = this.mLiveData;
        int value2 = liveData.getVersion();
        if (value == value2) {
            return;
        }
        androidx.lifecycle.LiveData liveData2 = this.mLiveData;
        int value3 = liveData2.getVersion();
        this.mVersion = value3;
        androidx.lifecycle.Observer observer = this.mObserver;
        observer.onChanged(object);
    }

    public void plug() {
        androidx.lifecycle.LiveData liveData = this.mLiveData;
        liveData.observeForever((androidx.lifecycle.Observer) this);
    }

    public void unplug() {
        androidx.lifecycle.LiveData liveData = this.mLiveData;
        liveData.removeObserver((androidx.lifecycle.Observer) this);
    }
}
