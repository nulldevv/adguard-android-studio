package androidx.appcompat.widget;

/** AppCompatSpinner.java */
class AppCompatSpinner$SavedState$1 implements android.os.Parcelable.Creator {
    public AppCompatSpinner$SavedState$1() {}

    public androidx.appcompat.widget.AppCompatSpinner$SavedState createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.appcompat.widget.AppCompatSpinner$SavedState(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.appcompat.widget.AppCompatSpinner$SavedState savedState = this.createFromParcelTyped(parcel);
        return savedState;
    }

    public androidx.appcompat.widget.AppCompatSpinner$SavedState[] newArrayTyped(int value) {
        return new androidx.appcompat.widget.AppCompatSpinner$SavedState[value];
    }

    public Object[] newArray(int value) {
        androidx.appcompat.widget.AppCompatSpinner$SavedState[] array = this.newArrayTyped(value);
        return array;
    }
}
