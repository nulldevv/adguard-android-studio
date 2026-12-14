package androidx.customview.view;

/** AbsSavedState.java */
public abstract class AbsSavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    public static final androidx.customview.view.AbsSavedState EMPTY_STATE;
    private final android.os.Parcelable mSuperState;

    static {
        androidx.customview.view.AbsSavedState$1 item = new androidx.customview.view.AbsSavedState$1();
        EMPTY_STATE = item;
        androidx.customview.view.AbsSavedState$2 item2 = new androidx.customview.view.AbsSavedState$2();
        CREATOR = item2;
    }

    private AbsSavedState() {
        this.mSuperState = null;
    }

    public AbsSavedState(android.os.Parcel parcel) {
        this(parcel, (ClassLoader) null);
    }

    public AbsSavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        android.os.Parcelable parcelable = parcel.readParcelable(classLoader);
        if (parcelable == null) {
            androidx.customview.view.AbsSavedState absSavedState = androidx.customview.view.AbsSavedState.EMPTY_STATE;
            this.mSuperState = absSavedState;
            return;
        }
        this.mSuperState = parcelable;
    }

    public AbsSavedState(android.os.Parcelable parcelable) {
        if (parcelable == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("superState must not be null");
            throw illegalArgumentException;
        }
        androidx.customview.view.AbsSavedState absSavedState = androidx.customview.view.AbsSavedState.EMPTY_STATE;
        if (parcelable == absSavedState) {
            this.mSuperState = null;
            return;
        }
        this.mSuperState = parcelable;
    }

    public AbsSavedState(androidx.customview.view.AbsSavedState$1 item) {
        this();
    }

    public int describeContents() {
        return 0;
    }

    public final android.os.Parcelable getSuperState() {
        return this.mSuperState;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        android.os.Parcelable parcelable = this.mSuperState;
        parcel.writeParcelable(parcelable, value);
    }
}
