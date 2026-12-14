package androidx.recyclerview.widget;

/** AsyncListDiffer.java */
class AsyncListDiffer$1$2 implements Runnable {
    final androidx.recyclerview.widget.AsyncListDiffer$1 this$1;
    final androidx.recyclerview.widget.DiffUtil$DiffResult val$result;

    public AsyncListDiffer$1$2(androidx.recyclerview.widget.AsyncListDiffer$1 item, androidx.recyclerview.widget.DiffUtil$DiffResult diffResult) {
        this.this$1 = item;
        this.val$result = diffResult;
    }

    public void run() {
        androidx.recyclerview.widget.AsyncListDiffer$1 item = this.this$1;
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = item.this$0;
        int value = asyncListDiffer.mMaxScheduledGeneration;
        int value2 = item.val$runGeneration;
        if (value != value2) {
            return;
        }
        java.util.List list = item.val$newList;
        androidx.recyclerview.widget.DiffUtil$DiffResult diffResult = this.val$result;
        Runnable runnable = item.val$commitCallback;
        asyncListDiffer.latchList(list, diffResult, runnable);
    }
}
