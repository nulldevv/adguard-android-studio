package androidx.recyclerview.widget;

/** SortedList.java */
public class SortedList$BatchedCallback extends androidx.recyclerview.widget.SortedList$Callback {
    private final androidx.recyclerview.widget.BatchingListUpdateCallback mBatchingListUpdateCallback;
    final androidx.recyclerview.widget.SortedList$Callback mWrappedCallback;

    public SortedList$BatchedCallback(androidx.recyclerview.widget.SortedList$Callback callback) {
        super();
        this.mWrappedCallback = callback;
        androidx.recyclerview.widget.BatchingListUpdateCallback batchingListUpdateCallback = new androidx.recyclerview.widget.BatchingListUpdateCallback((androidx.recyclerview.widget.ListUpdateCallback) callback);
        this.mBatchingListUpdateCallback = batchingListUpdateCallback;
    }

    public boolean areContentsTheSame(Object object, Object object2) {
        androidx.recyclerview.widget.SortedList$Callback callback = this.mWrappedCallback;
        return callback.areContentsTheSame(object, object2);
    }

    public boolean areItemsTheSame(Object object, Object object2) {
        androidx.recyclerview.widget.SortedList$Callback callback = this.mWrappedCallback;
        return callback.areItemsTheSame(object, object2);
    }

    public int compare(Object object, Object object2) {
        androidx.recyclerview.widget.SortedList$Callback callback = this.mWrappedCallback;
        return callback.compare(object, object2);
    }

    public void dispatchLastEvent() {
        androidx.recyclerview.widget.BatchingListUpdateCallback batchingListUpdateCallback = this.mBatchingListUpdateCallback;
        batchingListUpdateCallback.dispatchLastEvent();
    }

    public Object getChangePayload(Object object, Object object2) {
        androidx.recyclerview.widget.SortedList$Callback callback = this.mWrappedCallback;
        return callback.getChangePayload(object, object2);
    }

    public void onChanged(int value, int value2) {
        androidx.recyclerview.widget.BatchingListUpdateCallback batchingListUpdateCallback = this.mBatchingListUpdateCallback;
        batchingListUpdateCallback.onChanged(value, value2, (Object) null);
    }

    public void onChanged(int value, int value2, Object object) {
        androidx.recyclerview.widget.BatchingListUpdateCallback batchingListUpdateCallback = this.mBatchingListUpdateCallback;
        batchingListUpdateCallback.onChanged(value, value2, object);
    }

    public void onInserted(int value, int value2) {
        androidx.recyclerview.widget.BatchingListUpdateCallback batchingListUpdateCallback = this.mBatchingListUpdateCallback;
        batchingListUpdateCallback.onInserted(value, value2);
    }

    public void onMoved(int value, int value2) {
        androidx.recyclerview.widget.BatchingListUpdateCallback batchingListUpdateCallback = this.mBatchingListUpdateCallback;
        batchingListUpdateCallback.onMoved(value, value2);
    }

    public void onRemoved(int value, int value2) {
        androidx.recyclerview.widget.BatchingListUpdateCallback batchingListUpdateCallback = this.mBatchingListUpdateCallback;
        batchingListUpdateCallback.onRemoved(value, value2);
    }
}
