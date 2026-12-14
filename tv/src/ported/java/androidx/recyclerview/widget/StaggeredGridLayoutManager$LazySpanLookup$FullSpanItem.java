package androidx.recyclerview.widget;

/** StaggeredGridLayoutManager.java */
class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    int mGapDir;
    int[] mGapPerSpan;
    boolean mHasUnwantedGapAfter;
    int mPosition;

    static {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$1 item = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$1();
        CREATOR = item;
    }

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem() {}

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem(android.os.Parcel parcel) {
        int value = parcel.readInt();
        this.mPosition = value;
        int value2 = parcel.readInt();
        this.mGapDir = value2;
        int value3 = parcel.readInt();
        if (value3 != 1) {
            this.mHasUnwantedGapAfter = false;
            int value4 = parcel.readInt();
            if (value4 <= 0) {
                return;
            }
            int[] array = new int[value4];
            this.mGapPerSpan = array;
            parcel.readIntArray(array);
            return;
        }
        this.mHasUnwantedGapAfter = true;
        int value5 = parcel.readInt();
        if (value5 <= 0) {
            return;
        }
        int[] array2 = new int[value5];
        this.mGapPerSpan = array2;
        parcel.readIntArray(array2);
    }

    public int describeContents() {
        return 0;
    }

    public int getGapForSpan(int value) {
        int[] array = this.mGapPerSpan;
        if (array != null) {
            return array[value];
        }
        return 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FullSpanItem{mPosition=");
        int value = this.mPosition;
        stringBuilder.append(value);
        stringBuilder.append(", mGapDir=");
        int value2 = this.mGapDir;
        stringBuilder.append(value2);
        stringBuilder.append(", mHasUnwantedGapAfter=");
        boolean flag = this.mHasUnwantedGapAfter;
        stringBuilder.append(flag);
        stringBuilder.append(", mGapPerSpan=");
        int[] array = this.mGapPerSpan;
        String text = java.util.Arrays.toString(array);
        stringBuilder.append(text);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.mPosition;
        parcel.writeInt(value2);
        int value3 = this.mGapDir;
        parcel.writeInt(value3);
        boolean flag = this.mHasUnwantedGapAfter;
        parcel.writeInt((flag ? 1 : 0));
        int[] array = this.mGapPerSpan;
        if (array == null) {
            parcel.writeInt(0);
            return;
        }
        int length = array.length;
        if (length <= 0) {
            parcel.writeInt(0);
            return;
        }
        int length2 = array.length;
        parcel.writeInt(length2);
        int[] array2 = this.mGapPerSpan;
        parcel.writeIntArray(array2);
    }
}
