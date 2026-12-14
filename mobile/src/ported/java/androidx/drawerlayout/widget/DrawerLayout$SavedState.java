package androidx.drawerlayout.widget;

/** DrawerLayout.java */
public class DrawerLayout$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    int lockModeEnd;
    int lockModeLeft;
    int lockModeRight;
    int lockModeStart;
    int openDrawerGravity;

    static {
        androidx.drawerlayout.widget.DrawerLayout$SavedState$1 item = new androidx.drawerlayout.widget.DrawerLayout$SavedState$1();
        CREATOR = item;
    }

    public DrawerLayout$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.openDrawerGravity = 0;
        int value = parcel.readInt();
        this.openDrawerGravity = value;
        int value2 = parcel.readInt();
        this.lockModeLeft = value2;
        int value3 = parcel.readInt();
        this.lockModeRight = value3;
        int value4 = parcel.readInt();
        this.lockModeStart = value4;
        int value5 = parcel.readInt();
        this.lockModeEnd = value5;
    }

    public DrawerLayout$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
        this.openDrawerGravity = 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.openDrawerGravity;
        parcel.writeInt(value2);
        int value3 = this.lockModeLeft;
        parcel.writeInt(value3);
        int value4 = this.lockModeRight;
        parcel.writeInt(value4);
        int value5 = this.lockModeStart;
        parcel.writeInt(value5);
        int value6 = this.lockModeEnd;
        parcel.writeInt(value6);
    }
}
