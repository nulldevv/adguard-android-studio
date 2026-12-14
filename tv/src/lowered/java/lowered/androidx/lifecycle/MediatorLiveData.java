package lowered.androidx.lifecycle;

/** androidx.lifecycle.MediatorLiveData */
public final class MediatorLiveData {
    /** Landroidx/arch/core/internal/SafeIterableMap; */
    public Object mSources;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.lifecycle.MutableLiveData) self).$init();
        o0 = api.androidx.arch.core.internal.SafeIterableMap.$allocate();
        ((api.androidx.arch.core.internal.SafeIterableMap) o0).$init();
        ((api.androidx.lifecycle.MediatorLiveData) self).mSources = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.MutableLiveData) self).$init(arg1);
        arg1 = api.androidx.arch.core.internal.SafeIterableMap.$allocate();
        ((api.androidx.arch.core.internal.SafeIterableMap) arg1).$init();
        ((api.androidx.lifecycle.MediatorLiveData) self).mSources = arg1;
        return;
    }

    /** addSource(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/Observer;)V */
    public static void addSource(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.MediatorLiveData$Source.$allocate();
                    ((api.androidx.lifecycle.MediatorLiveData$Source) o0).$init(arg1, arg2);
                    o1 = ((api.androidx.lifecycle.MediatorLiveData) self).mSources;
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) o1).putIfAbsent(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.MediatorLiveData$Source.class);
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.lifecycle.MediatorLiveData$Source) arg1).mObserver;
                    if (o1 != arg2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "This source was already added with the different observer";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    iA1 = ((api.androidx.lifecycle.LiveData) self).hasActiveObservers();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.lifecycle.MediatorLiveData$Source) o0).plug();
                case 9:
                    return;
                case 10:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "source cannot be null";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onActive()V */
    public static void onActive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.MediatorLiveData) self).mSources;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.MediatorLiveData$Source.class);
                    ((api.androidx.lifecycle.MediatorLiveData$Source) o1).plug();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onInactive()V */
    public static void onInactive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.MediatorLiveData) self).mSources;
                    o0 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.MediatorLiveData$Source.class);
                    ((api.androidx.lifecycle.MediatorLiveData$Source) o1).unplug();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeSource(Landroidx/lifecycle/LiveData;)V */
    public static void removeSource(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.MediatorLiveData) self).mSources;
                    arg1 = ((api.androidx.arch.core.internal.SafeIterableMap) o0).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.MediatorLiveData$Source.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.MediatorLiveData$Source) arg1).unplug();
                case 2:
                    return;
            }
        }
    }
}
