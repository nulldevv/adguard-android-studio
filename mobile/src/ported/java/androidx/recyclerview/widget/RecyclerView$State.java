package androidx.recyclerview.widget;

/** RecyclerView.java */
public class RecyclerView$State {
    static final int STEP_ANIMATIONS = 4;
    static final int STEP_LAYOUT = 2;
    static final int STEP_START = 1;
    private android.util.SparseArray mData;
    int mDeletedInvisibleItemCountSincePreviousLayout;
    long mFocusedItemId;
    int mFocusedItemPosition;
    int mFocusedSubChildId;
    boolean mInPreLayout;
    boolean mIsMeasuring;
    int mItemCount;
    int mLayoutStep;
    int mPreviousLayoutItemCount;
    int mRemainingScrollHorizontal;
    int mRemainingScrollVertical;
    boolean mRunPredictiveAnimations;
    boolean mRunSimpleAnimations;
    boolean mStructureChanged;
    int mTargetPosition;
    boolean mTrackOldChangeHolders;

    public RecyclerView$State() {
        this.mTargetPosition = -1;
        this.mPreviousLayoutItemCount = 0;
        this.mDeletedInvisibleItemCountSincePreviousLayout = 0;
        this.mLayoutStep = 1;
        this.mItemCount = 0;
        this.mStructureChanged = false;
        this.mInPreLayout = false;
        this.mTrackOldChangeHolders = false;
        this.mIsMeasuring = false;
        this.mRunSimpleAnimations = false;
        this.mRunPredictiveAnimations = false;
    }

    public void assertLayoutStep(int value) {
        int value2 = this.mLayoutStep;
        int value3 = (value2 & value);
        if (value3 == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Layout state should be one of ");
            String text = Integer.toBinaryString(value);
            stringBuilder.append(text);
            stringBuilder.append(" but it is ");
            int value4 = this.mLayoutStep;
            String text2 = Integer.toBinaryString(value4);
            stringBuilder.append(text2);
            String text3 = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text3);
            throw illegalStateException;
        }
    }

    public boolean didStructureChange() {
        return this.mStructureChanged;
    }

    public Object get(int value) {
        android.util.SparseArray sparseArray = this.mData;
        if (sparseArray != null) {
            return sparseArray.get(value);
        }
        return null;
    }

    public int getItemCount() {
        boolean flag = this.mInPreLayout;
        if (!flag) {
            return this.mItemCount;
        }
        int value = this.mPreviousLayoutItemCount;
        int value2 = this.mDeletedInvisibleItemCountSincePreviousLayout;
        int value3 = (value - value2);
        return value3;
    }

    public int getRemainingScrollHorizontal() {
        return this.mRemainingScrollHorizontal;
    }

    public int getRemainingScrollVertical() {
        return this.mRemainingScrollVertical;
    }

    public int getTargetScrollPosition() {
        return this.mTargetPosition;
    }

    public boolean hasTargetScrollPosition() {
        int value = this.mTargetPosition;
        if (value == -1) {
            return false;
        }
        return true;
    }

    public boolean isMeasuring() {
        return this.mIsMeasuring;
    }

    public boolean isPreLayout() {
        return this.mInPreLayout;
    }

    public void prepareForNestedPrefetch(androidx.recyclerview.widget.RecyclerView$Adapter adapter) {
        this.mLayoutStep = 1;
        int value = adapter.getItemCount();
        this.mItemCount = value;
        this.mInPreLayout = false;
        this.mTrackOldChangeHolders = false;
        this.mIsMeasuring = false;
    }

    public void put(int value, Object object) {
        android.util.SparseArray sparseArray = this.mData;
        if (sparseArray != null) {
            android.util.SparseArray sparseArray2 = this.mData;
            sparseArray2.put(value, object);
            return;
        }
        android.util.SparseArray sparseArray3 = new android.util.SparseArray();
        this.mData = sparseArray3;
        android.util.SparseArray sparseArray4 = this.mData;
        sparseArray4.put(value, object);
    }

    public void remove(int value) {
        android.util.SparseArray sparseArray = this.mData;
        if (sparseArray != null) {
            sparseArray.remove(value);
            return;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("State{mTargetPosition=");
        int value = this.mTargetPosition;
        stringBuilder.append(value);
        stringBuilder.append(", mData=");
        android.util.SparseArray sparseArray = this.mData;
        stringBuilder.append((Object) sparseArray);
        stringBuilder.append(", mItemCount=");
        int value2 = this.mItemCount;
        stringBuilder.append(value2);
        stringBuilder.append(", mIsMeasuring=");
        boolean flag = this.mIsMeasuring;
        stringBuilder.append(flag);
        stringBuilder.append(", mPreviousLayoutItemCount=");
        int value3 = this.mPreviousLayoutItemCount;
        stringBuilder.append(value3);
        stringBuilder.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        int value4 = this.mDeletedInvisibleItemCountSincePreviousLayout;
        stringBuilder.append(value4);
        stringBuilder.append(", mStructureChanged=");
        boolean flag2 = this.mStructureChanged;
        stringBuilder.append(flag2);
        stringBuilder.append(", mInPreLayout=");
        boolean flag3 = this.mInPreLayout;
        stringBuilder.append(flag3);
        stringBuilder.append(", mRunSimpleAnimations=");
        boolean flag4 = this.mRunSimpleAnimations;
        stringBuilder.append(flag4);
        stringBuilder.append(", mRunPredictiveAnimations=");
        boolean flag5 = this.mRunPredictiveAnimations;
        stringBuilder.append(flag5);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }

    public boolean willRunPredictiveAnimations() {
        return this.mRunPredictiveAnimations;
    }

    public boolean willRunSimpleAnimations() {
        return this.mRunSimpleAnimations;
    }
}
