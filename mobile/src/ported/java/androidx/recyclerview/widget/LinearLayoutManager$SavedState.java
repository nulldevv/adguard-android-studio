package androidx.recyclerview.widget;

/** LinearLayoutManager.java */
public class LinearLayoutManager$SavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean mAnchorLayoutFromEnd;
    int mAnchorOffset;
    int mAnchorPosition;

    static {
        androidx.recyclerview.widget.LinearLayoutManager$SavedState$1 item = new androidx.recyclerview.widget.LinearLayoutManager$SavedState$1();
        CREATOR = item;
    }

    public LinearLayoutManager$SavedState() {}

    public LinearLayoutManager$SavedState(android.os.Parcel parcel) {
        int value = parcel.readInt();
        this.mAnchorPosition = value;
        int value2 = parcel.readInt();
        this.mAnchorOffset = value2;
        int value3 = parcel.readInt();
        if (value3 != 1) {
            this.mAnchorLayoutFromEnd = false;
            return;
        }
        this.mAnchorLayoutFromEnd = true;
    }

    public LinearLayoutManager$SavedState(androidx.recyclerview.widget.LinearLayoutManager$SavedState savedState) {
        int value = savedState.mAnchorPosition;
        this.mAnchorPosition = value;
        int value2 = savedState.mAnchorOffset;
        this.mAnchorOffset = value2;
        boolean flag = savedState.mAnchorLayoutFromEnd;
        this.mAnchorLayoutFromEnd = flag;
    }

    public int describeContents() {
        return 0;
    }

    public boolean hasValidAnchor() {
        int value = this.mAnchorPosition;
        if (value < 0) {
            return false;
        }
        return true;
    }

    public void invalidateAnchor() {
        this.mAnchorPosition = -1;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.mAnchorPosition;
        parcel.writeInt(value2);
        int value3 = this.mAnchorOffset;
        parcel.writeInt(value3);
        boolean flag = this.mAnchorLayoutFromEnd;
        parcel.writeInt((flag ? 1 : 0));
    }
}
