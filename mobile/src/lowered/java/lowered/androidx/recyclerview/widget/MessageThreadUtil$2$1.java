package lowered.androidx.recyclerview.widget;

/** MessageThreadUtil.java (androidx.recyclerview.widget.MessageThreadUtil$2$1) */
public final class MessageThreadUtil$2$1 {
    /** Landroidx/recyclerview/widget/MessageThreadUtil$2; */
    public Object this$1;

    /** <init>(Landroidx/recyclerview/widget/MessageThreadUtil$2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o0).mQueue;
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) o0).next();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o0).mBackgroundRunning;
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    return;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).what;
                    i2 = 1;
                    if (i1 == i2) { block = 10; continue; }
                case 3:
                    i2 = 3;
                    i3 = 2;
                    if (i1 == i3) { block = 9; continue; }
                case 4:
                    if (i1 == i2) { block = 8; continue; }
                case 5:
                    i2 = 4;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported message, what=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).what;
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "ThreadUtil";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    block = 0; continue;
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).data;
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.TileList$Tile.class);
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o1).val$callback;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) o1).recycleTile(o0);
                    block = 0; continue;
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o1).val$callback;
                    i2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg1;
                    i0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg2;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) o1).loadTile(i2, i0);
                    block = 0; continue;
                case 9:
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o1).mQueue;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) o1).removeMessages(i3);
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o1).mQueue;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) o1).removeMessages(i2);
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o1).val$callback;
                    i3 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg1;
                    i4 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg2;
                    i5 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg3;
                    i6 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg4;
                    i7 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg5;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) o2).updateRange(i3, i4, i5, i6, i7);
                    block = 0; continue;
                case 10:
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o1).mQueue;
                    ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) o1).removeMessages(i2);
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$2) o1).val$callback;
                    i0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg1;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) o1).refresh(i0);
                    block = 0; continue;
            }
        }
    }
}
