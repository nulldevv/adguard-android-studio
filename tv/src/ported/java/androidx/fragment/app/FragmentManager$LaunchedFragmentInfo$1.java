package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$LaunchedFragmentInfo$1 implements android.os.Parcelable.Creator {
    public FragmentManager$LaunchedFragmentInfo$1() {}

    public androidx.fragment.app.FragmentManager$LaunchedFragmentInfo createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.fragment.app.FragmentManager$LaunchedFragmentInfo(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.fragment.app.FragmentManager$LaunchedFragmentInfo launchedFragmentInfo = this.createFromParcelTyped(parcel);
        return launchedFragmentInfo;
    }

    public androidx.fragment.app.FragmentManager$LaunchedFragmentInfo[] newArrayTyped(int value) {
        return new androidx.fragment.app.FragmentManager$LaunchedFragmentInfo[value];
    }

    public Object[] newArray(int value) {
        androidx.fragment.app.FragmentManager$LaunchedFragmentInfo[] array = this.newArrayTyped(value);
        return array;
    }
}
