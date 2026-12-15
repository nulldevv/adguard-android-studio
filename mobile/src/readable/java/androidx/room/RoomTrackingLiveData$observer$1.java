package androidx.room;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.room.InvalidationTracker$Observer;
import java.util.Set;
import kotlin.jvm.internal.p;

/** RoomTrackingLiveData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"androidx/room/RoomTrackingLiveData$observer$1", "Landroidx/room/InvalidationTracker$Observer;", "", "", "tables", "Le7/E;", "onInvalidated", "(Ljava/util/Set;)V", "room-runtime_release"},
    k = 1,
    mv = {1, 7, 1}
)
public final class RoomTrackingLiveData$observer$1 extends InvalidationTracker$Observer {
    final RoomTrackingLiveData this$0;

    public RoomTrackingLiveData$observer$1(String[] strings, RoomTrackingLiveData this$0) {
        super(strings);
        this.this$0 = this$0;
    }

    public void onInvalidated(Set tables) {
        p.g(tables, "tables");
        ArchTaskExecutor.getInstance().executeOnMainThread(this.this$0.getInvalidationRunnable());
    }
}
