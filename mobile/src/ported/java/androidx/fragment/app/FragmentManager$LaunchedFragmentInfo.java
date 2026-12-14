package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$LaunchedFragmentInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    int mRequestCode;
    String mWho;

    static {
        androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$1 item = new androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$1();
        CREATOR = item;
    }

    public FragmentManager$LaunchedFragmentInfo(android.os.Parcel parcel) {
        String text = parcel.readString();
        this.mWho = text;
        int value = parcel.readInt();
        this.mRequestCode = value;
    }

    public FragmentManager$LaunchedFragmentInfo(String text, int value) {
        this.mWho = text;
        this.mRequestCode = value;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        String text = this.mWho;
        parcel.writeString(text);
        int value2 = this.mRequestCode;
        parcel.writeInt(value2);
    }
}
