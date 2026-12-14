package androidx.fragment.app;

/** FragmentManagerState.java */
final class FragmentManagerState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    java.util.ArrayList mActive;
    java.util.ArrayList mAdded;
    androidx.fragment.app.BackStackRecordState[] mBackStack;
    int mBackStackIndex;
    java.util.ArrayList mBackStackStateKeys;
    java.util.ArrayList mBackStackStates;
    java.util.ArrayList mLaunchedFragments;
    String mPrimaryNavActiveWho;

    static {
        androidx.fragment.app.FragmentManagerState$1 item = new androidx.fragment.app.FragmentManagerState$1();
        CREATOR = item;
    }

    public FragmentManagerState() {
        this.mPrimaryNavActiveWho = null;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.mBackStackStateKeys = arrayList;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.mBackStackStates = arrayList2;
    }

    public FragmentManagerState(android.os.Parcel parcel) {
        this.mPrimaryNavActiveWho = null;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.mBackStackStateKeys = arrayList;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.mBackStackStates = arrayList2;
        java.util.ArrayList arrayList3 = parcel.createStringArrayList();
        this.mActive = arrayList3;
        java.util.ArrayList arrayList4 = parcel.createStringArrayList();
        this.mAdded = arrayList4;
        android.os.Parcelable.Creator creator = androidx.fragment.app.BackStackRecordState.CREATOR;
        Object[] array = parcel.createTypedArray(creator);
        androidx.fragment.app.BackStackRecordState[] array2 = (androidx.fragment.app.BackStackRecordState[]) array;
        this.mBackStack = array2;
        int value = parcel.readInt();
        this.mBackStackIndex = value;
        String text = parcel.readString();
        this.mPrimaryNavActiveWho = text;
        java.util.ArrayList arrayList5 = parcel.createStringArrayList();
        this.mBackStackStateKeys = arrayList5;
        android.os.Parcelable.Creator creator2 = androidx.fragment.app.BackStackState.CREATOR;
        java.util.ArrayList arrayList6 = parcel.createTypedArrayList(creator2);
        this.mBackStackStates = arrayList6;
        android.os.Parcelable.Creator creator3 = androidx.fragment.app.FragmentManager$LaunchedFragmentInfo.CREATOR;
        java.util.ArrayList arrayList7 = parcel.createTypedArrayList(creator3);
        this.mLaunchedFragments = arrayList7;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        java.util.ArrayList arrayList = this.mActive;
        parcel.writeStringList((java.util.List) arrayList);
        java.util.ArrayList arrayList2 = this.mAdded;
        parcel.writeStringList((java.util.List) arrayList2);
        androidx.fragment.app.BackStackRecordState[] array = this.mBackStack;
        parcel.writeTypedArray((android.os.Parcelable[]) array, value);
        int value2 = this.mBackStackIndex;
        parcel.writeInt(value2);
        String text = this.mPrimaryNavActiveWho;
        parcel.writeString(text);
        java.util.ArrayList arrayList3 = this.mBackStackStateKeys;
        parcel.writeStringList((java.util.List) arrayList3);
        java.util.ArrayList arrayList4 = this.mBackStackStates;
        parcel.writeTypedList((java.util.List) arrayList4);
        java.util.ArrayList arrayList5 = this.mLaunchedFragments;
        parcel.writeTypedList((java.util.List) arrayList5);
    }
}
