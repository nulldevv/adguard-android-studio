package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.MediatorLiveData$Source;
import java.util.Iterator;
import java.util.Map.Entry;

public class MediatorLiveData extends MutableLiveData {
    private SafeIterableMap mSources = new SafeIterableMap();

    public MediatorLiveData() {
    }

    public MediatorLiveData(Object value) {
        super(value);
    }

    public void addSource(LiveData liveData, Observer observer) {
        if (liveData != null) {
            MediatorLiveData$Source source = new MediatorLiveData$Source(liveData, observer);
            MediatorLiveData$Source source2 = (MediatorLiveData$Source)this.mSources.putIfAbsent(liveData, source);
            if (source2 != null && source2.mObserver != observer) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            } else if (source2 == null) {
                if (this.hasActiveObservers()) {
                    source.plug();
                }
            }
        } else {
            throw new NullPointerException("source cannot be null");
        }
    }

    public void onActive() {
        Iterator iterator = this.mSources.iterator();

        while (iterator.hasNext()) {
            ((MediatorLiveData$Source)((Entry)iterator.next()).getValue()).plug();
        }
    }

    public void onInactive() {
        Iterator iterator = this.mSources.iterator();

        while (iterator.hasNext()) {
            ((MediatorLiveData$Source)((Entry)iterator.next()).getValue()).unplug();
        }
    }

    public void removeSource(LiveData liveData) {
        MediatorLiveData$Source source = (MediatorLiveData$Source)this.mSources.remove(liveData);
        if (source != null) {
            source.unplug();
        }
    }
}
