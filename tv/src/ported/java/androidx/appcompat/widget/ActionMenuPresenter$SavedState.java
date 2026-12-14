package androidx.appcompat.widget;

/** ActionMenuPresenter.java */
class ActionMenuPresenter$SavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    public int openSubMenuId;

    static {
        androidx.appcompat.widget.ActionMenuPresenter$SavedState$1 item = new androidx.appcompat.widget.ActionMenuPresenter$SavedState$1();
        CREATOR = item;
    }

    public ActionMenuPresenter$SavedState() {}

    public ActionMenuPresenter$SavedState(android.os.Parcel parcel) {
        int value = parcel.readInt();
        this.openSubMenuId = value;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.openSubMenuId;
        parcel.writeInt(value2);
    }
}
