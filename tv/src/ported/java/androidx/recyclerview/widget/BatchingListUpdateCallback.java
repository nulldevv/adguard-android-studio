package androidx.recyclerview.widget;

/** BatchingListUpdateCallback.java */
public class BatchingListUpdateCallback implements androidx.recyclerview.widget.ListUpdateCallback {
    private static final int TYPE_ADD = 1;
    private static final int TYPE_CHANGE = 3;
    private static final int TYPE_NONE = 0;
    private static final int TYPE_REMOVE = 2;
    int mLastEventCount;
    Object mLastEventPayload;
    int mLastEventPosition;
    int mLastEventType;
    final androidx.recyclerview.widget.ListUpdateCallback mWrapped;

    public BatchingListUpdateCallback(androidx.recyclerview.widget.ListUpdateCallback listUpdateCallback) {
        this.mLastEventType = 0;
        this.mLastEventPosition = -1;
        this.mLastEventCount = -1;
        this.mLastEventPayload = null;
        this.mWrapped = listUpdateCallback;
    }

    public void dispatchLastEvent() {
        int value = this.mLastEventType;
        if (value != 0) {
            if (value == 1) {
                androidx.recyclerview.widget.ListUpdateCallback listUpdateCallback = this.mWrapped;
                int value2 = this.mLastEventPosition;
                int value3 = this.mLastEventCount;
                listUpdateCallback.onInserted(value2, value3);
                this.mLastEventPayload = null;
                this.mLastEventType = 0;
                return;
            }
            if (value == 2) {
                androidx.recyclerview.widget.ListUpdateCallback listUpdateCallback2 = this.mWrapped;
                int value4 = this.mLastEventPosition;
                int value5 = this.mLastEventCount;
                listUpdateCallback2.onRemoved(value4, value5);
                this.mLastEventPayload = null;
                this.mLastEventType = 0;
                return;
            }
            if (value == 3) {
                androidx.recyclerview.widget.ListUpdateCallback listUpdateCallback3 = this.mWrapped;
                int value6 = this.mLastEventPosition;
                int value7 = this.mLastEventCount;
                Object object = this.mLastEventPayload;
                listUpdateCallback3.onChanged(value6, value7, object);
                this.mLastEventPayload = null;
                this.mLastEventType = 0;
                return;
            }
            this.mLastEventPayload = null;
            this.mLastEventType = 0;
            return;
        }
    }

    public void onChanged(int value, int value2, Object object) {
        int value3 = this.mLastEventType;
        if (value3 != 3) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventPayload = object;
            this.mLastEventType = 3;
            return;
        }
        int value4 = this.mLastEventPosition;
        int value5 = this.mLastEventCount;
        int value6 = (value4 + value5);
        if (value > value6) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventPayload = object;
            this.mLastEventType = 3;
            return;
        }
        int value7 = (value + value2);
        if (value7 < value4) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventPayload = object;
            this.mLastEventType = 3;
            return;
        }
        Object object2 = this.mLastEventPayload;
        if (object2 != object) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventPayload = object;
            this.mLastEventType = 3;
            return;
        }
        int value8 = (value5 + value4);
        int value9 = Math.min(value, value4);
        this.mLastEventPosition = value9;
        int value10 = Math.max(value8, value7);
        int value11 = this.mLastEventPosition;
        int value12 = (value10 - value11);
        this.mLastEventCount = value12;
    }

    public void onInserted(int value, int value2) {
        int value3 = this.mLastEventType;
        if (value3 != 1) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventType = 1;
            return;
        }
        int value4 = this.mLastEventPosition;
        if (value < value4) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventType = 1;
            return;
        }
        int value5 = this.mLastEventCount;
        int value6 = (value4 + value5);
        if (value > value6) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventType = 1;
            return;
        }
        int value7 = (value5 + value2);
        this.mLastEventCount = value7;
        int value8 = Math.min(value, value4);
        this.mLastEventPosition = value8;
    }

    public void onMoved(int value, int value2) {
        this.dispatchLastEvent();
        androidx.recyclerview.widget.ListUpdateCallback listUpdateCallback = this.mWrapped;
        listUpdateCallback.onMoved(value, value2);
    }

    public void onRemoved(int value, int value2) {
        int value3 = this.mLastEventType;
        if (value3 != 2) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventType = 2;
            return;
        }
        int value4 = this.mLastEventPosition;
        if (value4 < value) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventType = 2;
            return;
        }
        int value5 = (value + value2);
        if (value4 > value5) {
            this.dispatchLastEvent();
            this.mLastEventPosition = value;
            this.mLastEventCount = value2;
            this.mLastEventType = 2;
            return;
        }
        int value6 = this.mLastEventCount;
        int value7 = (value6 + value2);
        this.mLastEventCount = value7;
        this.mLastEventPosition = value;
    }
}
