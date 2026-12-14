package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$SavedState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    boolean mShowDropdown;

    static {
        androidx.appcompat.widget.AppCompatSpinner$SavedState$1 item = new androidx.appcompat.widget.AppCompatSpinner$SavedState$1();
        CREATOR = item;
    }

    public AppCompatSpinner$SavedState(android.os.Parcel parcel) {
        super(parcel);
        byte value = parcel.readByte();
        if ((int) value == 0) {
            this.mShowDropdown = false;
            return;
        }
        this.mShowDropdown = true;
    }

    public AppCompatSpinner$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        boolean flag = this.mShowDropdown;
        byte value2 = (byte) (flag ? 1 : 0);
        parcel.writeByte(value2);
    }
}
