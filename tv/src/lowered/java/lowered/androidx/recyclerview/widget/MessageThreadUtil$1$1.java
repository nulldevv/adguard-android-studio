package lowered.androidx.recyclerview.widget;

/** MessageThreadUtil.java (androidx.recyclerview.widget.MessageThreadUtil$1$1) */
public final class MessageThreadUtil$1$1 {
    /** Landroidx/recyclerview/widget/MessageThreadUtil$1; */
    public Object this$1;

    /** <init>(Landroidx/recyclerview/widget/MessageThreadUtil$1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.MessageThreadUtil$1$1) self).this$1 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1) o0).mQueue;
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) o0).next();
                case 1:
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).what;
                    i2 = 1;
                    if (i1 == i2) { block = 8; continue; }
                case 3:
                    i2 = 2;
                    if (i1 == i2) { block = 7; continue; }
                case 4:
                    i2 = 3;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported message, what=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).what;
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "ThreadUtil";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    block = 9; continue;
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1) o1).val$callback;
                    i2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg1;
                    i0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg2;
                    ((api.androidx.recyclerview.widget.ThreadUtil$MainThreadCallback) o1).removeTile(i2, i0);
                    block = 9; continue;
                case 7:
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).data;
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.TileList$Tile.class);
                    o2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1$1) self).this$1;
                    o2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1) o2).val$callback;
                    i0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg1;
                    ((api.androidx.recyclerview.widget.ThreadUtil$MainThreadCallback) o2).addTile(i0, o1);
                    block = 9; continue;
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1$1) self).this$1;
                    o1 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1) o1).val$callback;
                    i2 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg1;
                    i0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem) o0).arg2;
                    ((api.androidx.recyclerview.widget.ThreadUtil$MainThreadCallback) o1).updateItemCount(i2, i0);
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$1) o0).mQueue;
                    o0 = ((api.androidx.recyclerview.widget.MessageThreadUtil$MessageQueue) o0).next();
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }
}
