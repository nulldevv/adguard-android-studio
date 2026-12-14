package androidx.appcompat.widget;

/** ActionMenuPresenter.java */
class ActionMenuPresenter$SavedState$1 implements android.os.Parcelable.Creator {
    public ActionMenuPresenter$SavedState$1() {}

    public androidx.appcompat.widget.ActionMenuPresenter$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.appcompat.widget.ActionMenuPresenter$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.appcompat.widget.ActionMenuPresenter$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.appcompat.widget.ActionMenuPresenter$SavedState[] newArrayTyped(int value) {
        return new androidx.appcompat.widget.ActionMenuPresenter$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.appcompat.widget.ActionMenuPresenter$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
