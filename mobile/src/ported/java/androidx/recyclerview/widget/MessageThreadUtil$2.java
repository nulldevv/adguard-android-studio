package androidx.recyclerview.widget;

/** MessageThreadUtil.java */
class MessageThreadUtil$2 implements androidx.recyclerview.widget.ThreadUtil$BackgroundCallback {
    static final int LOAD_TILE = 3;
    static final int RECYCLE_TILE = 4;
    static final int REFRESH = 1;
    static final int UPDATE_RANGE = 2;
    private Runnable mBackgroundRunnable;
    java.util.concurrent.atomic.AtomicBoolean mBackgroundRunning;
    private final java.util.concurrent.Executor mExecutor;
    final androidx.recyclerview.widget.MessageThreadUtil$MessageQueue mQueue;
    final androidx.recyclerview.widget.MessageThreadUtil this$0;
    final androidx.recyclerview.widget.ThreadUtil$BackgroundCallback val$callback;

    public MessageThreadUtil$2(androidx.recyclerview.widget.MessageThreadUtil messageThreadUtil, androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback) {
        this.this$0 = messageThreadUtil;
        this.val$callback = backgroundCallback;
        androidx.recyclerview.widget.MessageThreadUtil$MessageQueue messageQueue = new androidx.recyclerview.widget.MessageThreadUtil$MessageQueue();
        this.mQueue = messageQueue;
        java.util.concurrent.Executor executor = android.os.AsyncTask.THREAD_POOL_EXECUTOR;
        this.mExecutor = executor;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.mBackgroundRunning = atomicBoolean;
        androidx.recyclerview.widget.MessageThreadUtil$2$1 item = new androidx.recyclerview.widget.MessageThreadUtil$2$1(this);
        this.mBackgroundRunnable = item;
    }

    private void maybeExecuteBackgroundRunnable() {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.mBackgroundRunning;
        boolean flag = atomicBoolean.compareAndSet(false, true);
        if (!flag) {
            return;
        }
        java.util.concurrent.Executor executor = this.mExecutor;
        Runnable runnable = this.mBackgroundRunnable;
        executor.execute(runnable);
    }

    private void sendMessage(androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem) {
        androidx.recyclerview.widget.MessageThreadUtil$MessageQueue messageQueue = this.mQueue;
        messageQueue.sendMessage(syncQueueItem);
        this.maybeExecuteBackgroundRunnable();
    }

    private void sendMessageAtFrontOfQueue(androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem) {
        androidx.recyclerview.widget.MessageThreadUtil$MessageQueue messageQueue = this.mQueue;
        messageQueue.sendMessageAtFrontOfQueue(syncQueueItem);
        this.maybeExecuteBackgroundRunnable();
    }

    public void loadTile(int value, int value2) {
        androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem = androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(3, value, value2);
        this.sendMessage(syncQueueItem);
    }

    public void recycleTile(androidx.recyclerview.widget.TileList$Tile tile) {
        androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem = androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(4, 0, (Object) tile);
        this.sendMessage(syncQueueItem);
    }

    public void refresh(int value) {
        androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem = androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(1, value, (Object) null);
        this.sendMessageAtFrontOfQueue(syncQueueItem);
    }

    public void updateRange(int value, int value2, int value3, int value4, int value5) {
        androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem syncQueueItem = androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem.obtainMessage(2, value, value2, value3, value4, value5, (Object) null);
        this.sendMessageAtFrontOfQueue(syncQueueItem);
    }
}
