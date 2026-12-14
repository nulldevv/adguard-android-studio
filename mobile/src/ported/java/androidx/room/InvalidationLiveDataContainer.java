package androidx.room;

/** InvalidationLiveDataContainer.kt */
public final class InvalidationLiveDataContainer {
    private final androidx.room.RoomDatabase database;
    private final java.util.Set liveDataSet;

    public InvalidationLiveDataContainer(androidx.room.RoomDatabase database) {
        kotlin.jvm.internal.p.g((Object) database, "database");
        this.database = database;
        java.util.IdentityHashMap identityHashMap = new java.util.IdentityHashMap();
        java.util.Set set = java.util.Collections.newSetFromMap((java.util.Map) identityHashMap);
        kotlin.jvm.internal.p.f((Object) set, "newSetFromMap(IdentityHashMap())");
        this.liveDataSet = set;
    }

    public final androidx.lifecycle.LiveData create(String[] tableNames, boolean flag, java.util.concurrent.Callable computeFunction) {
        kotlin.jvm.internal.p.g((Object) tableNames, "tableNames");
        kotlin.jvm.internal.p.g((Object) computeFunction, "computeFunction");
        androidx.room.RoomDatabase roomDatabase = this.database;
        androidx.room.RoomTrackingLiveData roomTrackingLiveData = new androidx.room.RoomTrackingLiveData(roomDatabase, this, flag, computeFunction, tableNames);
        return roomTrackingLiveData;
    }

    public final java.util.Set getLiveDataSet$room_runtime_release() {
        return this.liveDataSet;
    }

    public final void onActive(androidx.lifecycle.LiveData liveData) {
        kotlin.jvm.internal.p.g((Object) liveData, "liveData");
        java.util.Set set = this.liveDataSet;
        set.add((Object) liveData);
    }

    public final void onInactive(androidx.lifecycle.LiveData liveData) {
        kotlin.jvm.internal.p.g((Object) liveData, "liveData");
        java.util.Set set = this.liveDataSet;
        set.remove((Object) liveData);
    }
}
