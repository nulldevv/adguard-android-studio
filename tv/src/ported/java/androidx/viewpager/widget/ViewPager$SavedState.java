package androidx.viewpager.widget;

/** ViewPager.java */
public class ViewPager$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    android.os.Parcelable adapterState;
    ClassLoader loader;
    int position;

    static {
        androidx.viewpager.widget.ViewPager$SavedState$1 item = new androidx.viewpager.widget.ViewPager$SavedState$1();
        CREATOR = item;
    }

    public ViewPager$SavedState(android.os.Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader != null) {
            int value = parcel.readInt();
            this.position = value;
            android.os.Parcelable parcelable = parcel.readParcelable(classLoader);
            this.adapterState = parcelable;
            this.loader = classLoader;
            return;
        }
        Class type = this.getClass();
        ClassLoader classLoader2 = type.getClassLoader();
        int value2 = parcel.readInt();
        this.position = value2;
        android.os.Parcelable parcelable2 = parcel.readParcelable(classLoader2);
        this.adapterState = parcelable2;
        this.loader = classLoader2;
    }

    public ViewPager$SavedState(android.os.Parcelable parcelable) {
        super(parcelable);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FragmentPager.SavedState{");
        int value = System.identityHashCode((Object) this);
        String text = Integer.toHexString(value);
        stringBuilder.append(text);
        stringBuilder.append(" position=");
        int value2 = this.position;
        stringBuilder.append(value2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        super.writeToParcel(parcel, value);
        int value2 = this.position;
        parcel.writeInt(value2);
        android.os.Parcelable parcelable = this.adapterState;
        parcel.writeParcelable(parcelable, value);
    }
}
