package androidx.recyclerview.widget;

/** MessageThreadUtil.java */
class MessageThreadUtil$1 implements androidx.recyclerview.widget.ThreadUtil$MainThreadCallback {
    static final int ADD_TILE = 2;
    static final int REMOVE_TILE = 3;
    static final int UPDATE_ITEM_COUNT = 1;
    private final android.os.Handler mMainThreadHandler;
    private Runnable mMainThreadRunnable;
    final androidx.recyclerview.widget.MessageThreadUtil$MessageQueue mQueue;
    final androidx.recyclerview.widget.MessageThreadUtil this$0;
    final androidx.recyclerview.widget.ThreadUtil$MainThreadCallback val$callback;

    public MessageThreadUtil$1(androidx.recyclerview.widget.MessageThreadUtil messageThreadUtil, androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mainThreadCallback) {
        this.this$0 = messageThreadUtil;
        this.val$callback = mainThreadCallback;
        androidx.recyclerview.widget.MessageThreadUtil$MessageQueue messageQueue = new androidx.recyclerview.widget.MessageThreadUtil$MessageQueue();
        this.mQueue = messageQueue;
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.mMainThreadHandler = handler;
        androidx.recyclerview.widget.MessageThreadUtil$1$1 item = new androidx.recyclerview.widget.MessageThreadUtil$1$1(this);
        this.mMainThreadRunnable = item;
    }

    private void sendMessage(androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem) {
        androidx.recyclerview.widget.MessageThreadUtil$MessageQueue messageQueue = this.mQueue;
        messageQueue.sendMessage(syncQueueItem);
        android.os.Handler handler = this.mMainThreadHandler;
        Runnable runnable = this.mMainThreadRunnable;
        handler.post(runnable);
    }

    public void addTile(int value, androidx.recyclerview.widget.TileList$Tile tile) {
        androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem = androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(2, value, (Object) tile);
        this.sendMessage(syncQueueItem);
    }

    public void removeTile(int value, int value2) {
        androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem = androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(3, value, value2);
        this.sendMessage(syncQueueItem);
    }

    public void updateItemCount(int value, int value2) {
        androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem = androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(1, value, value2);
        this.sendMessage(syncQueueItem);
    }
}
