package androidx.recyclerview.widget;

/** AsyncListDiffer.java */
class AsyncListDiffer$1 implements Runnable {
    final androidx.recyclerview.widget.AsyncListDiffer this$0;
    final Runnable val$commitCallback;
    final java.util.List val$newList;
    final java.util.List val$oldList;
    final int val$runGeneration;

    public AsyncListDiffer$1(androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer, java.util.List list, java.util.List list2, int value, Runnable runnable) {
        this.this$0 = asyncListDiffer;
        this.val$oldList = list;
        this.val$newList = list2;
        this.val$runGeneration = value;
        this.val$commitCallback = runnable;
    }

    public void run() {
        androidx.recyclerview.widget.AsyncListDiffer$1$1 item = new androidx.recyclerview.widget.AsyncListDiffer$1$1(this);
        androidx.recyclerview.widget.DiffUtil$DiffResult diffResult = androidx.recyclerview.widget.DiffUtil.calculateDiff((androidx.recyclerview.widget.DiffUtil$Callback) item);
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = this.this$0;
        java.util.concurrent.Executor executor = asyncListDiffer.mMainThreadExecutor;
        androidx.recyclerview.widget.AsyncListDiffer$1$2 item2 = new androidx.recyclerview.widget.AsyncListDiffer$1$2(this, diffResult);
        executor.execute((Runnable) item2);
    }
}
