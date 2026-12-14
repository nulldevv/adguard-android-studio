package androidx.appcompat.widget;

/** Toolbar.java */
public class Toolbar$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    int expandedMenuItemId;
    boolean isOverflowOpen;

    static {
        androidx.appcompat.widget.Toolbar$SavedState$1 item = new androidx.appcompat.widget.Toolbar$SavedState$1();
        CREATOR = item;
    }

    public Toolbar$SavedState(android.os.Parcel parcel) {
        this(parcel, (ClassLoader) null);
    }

    public Toolbar$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int value = parcel.readInt();
        this.expandedMenuItemId = value;
        int value2 = parcel.readInt();
        if (value2 == 0) {
            this.isOverflowOpen = false;
            return;
        }
        this.isOverflowOpen = true;
    }

    public Toolbar$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.expandedMenuItemId;
        parcel.writeInt(value2);
        boolean flag = this.isOverflowOpen;
        parcel.writeInt((flag ? 1 : 0));
    }
}
