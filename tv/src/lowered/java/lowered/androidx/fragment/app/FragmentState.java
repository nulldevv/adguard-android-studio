package lowered.androidx.fragment.app;

/** FragmentState.java (androidx.fragment.app.FragmentState) */
public final class FragmentState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public String mClassName;
    public int mContainerId;
    public boolean mDetached;
    public int mFragmentId;
    public boolean mFromLayout;
    public boolean mHidden;
    public int mMaxLifecycleState;
    public boolean mRemoving;
    public boolean mRetainInstance;
    public String mTag;
    public int mTargetRequestCode;
    public String mTargetWho;
    public boolean mUserVisibleHint;
    public String mWho;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.FragmentState$1.$allocate();
        ((api.androidx.fragment.app.FragmentState$1) o0).$init();
        api.androidx.fragment.app.FragmentState.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.android.os.Parcel) arg1).readString();
                    ((api.androidx.fragment.app.FragmentState) self).mClassName = o0;
                    o0 = ((api.android.os.Parcel) arg1).readString();
                    ((api.androidx.fragment.app.FragmentState) self).mWho = o0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.androidx.fragment.app.FragmentState) self).mFromLayout = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.FragmentState) self).mFragmentId = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.FragmentState) self).mContainerId = i0;
                    o0 = ((api.android.os.Parcel) arg1).readString();
                    ((api.androidx.fragment.app.FragmentState) self).mTag = o0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    ((api.androidx.fragment.app.FragmentState) self).mRetainInstance = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = i2;
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    ((api.androidx.fragment.app.FragmentState) self).mRemoving = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = i2;
                    block = 12; continue;
                case 11:
                    i0 = i1;
                case 12:
                    ((api.androidx.fragment.app.FragmentState) self).mDetached = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = i2;
                    block = 15; continue;
                case 14:
                    i0 = i1;
                case 15:
                    ((api.androidx.fragment.app.FragmentState) self).mHidden = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.FragmentState) self).mMaxLifecycleState = i0;
                    o0 = ((api.android.os.Parcel) arg1).readString();
                    ((api.androidx.fragment.app.FragmentState) self).mTargetWho = o0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.FragmentState) self).mTargetRequestCode = i0;
                    iA1 = ((api.android.os.Parcel) arg1).readInt();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    i1 = i2;
                case 17:
                    ((api.androidx.fragment.app.FragmentState) self).mUserVisibleHint = i1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/fragment/app/Fragment;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.java.lang.Object) arg1).$getClass();
        o0 = ((api.java.lang.Class) o0).getName();
        ((api.androidx.fragment.app.FragmentState) self).mClassName = o0;
        o0 = ((api.androidx.fragment.app.Fragment) arg1).mWho;
        ((api.androidx.fragment.app.FragmentState) self).mWho = o0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mFromLayout;
        ((api.androidx.fragment.app.FragmentState) self).mFromLayout = i0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mFragmentId;
        ((api.androidx.fragment.app.FragmentState) self).mFragmentId = i0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mContainerId;
        ((api.androidx.fragment.app.FragmentState) self).mContainerId = i0;
        o0 = ((api.androidx.fragment.app.Fragment) arg1).mTag;
        ((api.androidx.fragment.app.FragmentState) self).mTag = o0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mRetainInstance;
        ((api.androidx.fragment.app.FragmentState) self).mRetainInstance = i0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mRemoving;
        ((api.androidx.fragment.app.FragmentState) self).mRemoving = i0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mDetached;
        ((api.androidx.fragment.app.FragmentState) self).mDetached = i0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mHidden;
        ((api.androidx.fragment.app.FragmentState) self).mHidden = i0;
        o0 = ((api.androidx.fragment.app.Fragment) arg1).mMaxState;
        i0 = ((api.java.lang.Enum) o0).ordinal();
        ((api.androidx.fragment.app.FragmentState) self).mMaxLifecycleState = i0;
        o0 = ((api.androidx.fragment.app.Fragment) arg1).mTargetWho;
        ((api.androidx.fragment.app.FragmentState) self).mTargetWho = o0;
        i0 = ((api.androidx.fragment.app.Fragment) arg1).mTargetRequestCode;
        ((api.androidx.fragment.app.FragmentState) self).mTargetRequestCode = i0;
        iA1 = ((api.androidx.fragment.app.Fragment) arg1).mUserVisibleHint;
        ((api.androidx.fragment.app.FragmentState) self).mUserVisibleHint = iA1;
        return;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** instantiate(Landroidx/fragment/app/FragmentFactory;Ljava/lang/ClassLoader;)Landroidx/fragment/app/Fragment; */
    public static Object instantiate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = ((api.androidx.fragment.app.FragmentState) self).mClassName;
        arg1 = ((api.androidx.fragment.app.FragmentFactory) arg1).instantiate(arg2, o0);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mWho;
        ((api.androidx.fragment.app.Fragment) arg1).mWho = arg2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mFromLayout;
        ((api.androidx.fragment.app.Fragment) arg1).mFromLayout = iA2;
        iA2 = 1;
        ((api.androidx.fragment.app.Fragment) arg1).mRestored = iA2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mFragmentId;
        ((api.androidx.fragment.app.Fragment) arg1).mFragmentId = iA2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mContainerId;
        ((api.androidx.fragment.app.Fragment) arg1).mContainerId = iA2;
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mTag;
        ((api.androidx.fragment.app.Fragment) arg1).mTag = arg2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mRetainInstance;
        ((api.androidx.fragment.app.Fragment) arg1).mRetainInstance = iA2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mRemoving;
        ((api.androidx.fragment.app.Fragment) arg1).mRemoving = iA2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mDetached;
        ((api.androidx.fragment.app.Fragment) arg1).mDetached = iA2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mHidden;
        ((api.androidx.fragment.app.Fragment) arg1).mHidden = iA2;
        arg2 = api.androidx.lifecycle.Lifecycle$State.values();
        i0 = ((api.androidx.fragment.app.FragmentState) self).mMaxLifecycleState;
        arg2 = ((Object[]) arg2)[i0];
        ((api.androidx.fragment.app.Fragment) arg1).mMaxState = arg2;
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mTargetWho;
        ((api.androidx.fragment.app.Fragment) arg1).mTargetWho = arg2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mTargetRequestCode;
        ((api.androidx.fragment.app.Fragment) arg1).mTargetRequestCode = iA2;
        iA2 = ((api.androidx.fragment.app.FragmentState) self).mUserVisibleHint;
        ((api.androidx.fragment.app.Fragment) arg1).mUserVisibleHint = iA2;
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 128;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "FragmentState{";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentState) self).mClassName;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentState) self).mWho;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ")}:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mFromLayout;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = " fromLayout";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mContainerId;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = " id=0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mContainerId;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o1 = ((api.androidx.fragment.app.FragmentState) self).mTag;
                    if (o1 == null) { block = 7; continue; }
                case 5:
                    i1 = ((api.java.lang.String) o1).isEmpty();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = " tag=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentState) self).mTag;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 7:
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mRetainInstance;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = " retainInstance";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 9:
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mRemoving;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = " removing";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 11:
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mDetached;
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = " detached";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 13:
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mHidden;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = " hidden";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 15:
                    o1 = ((api.androidx.fragment.app.FragmentState) self).mTargetWho;
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    o1 = " targetWho=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.FragmentState) self).mTargetWho;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " targetRequestCode=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mTargetRequestCode;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                case 17:
                    i1 = ((api.androidx.fragment.app.FragmentState) self).mUserVisibleHint;
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = " userVisibleHint";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 19:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.androidx.fragment.app.FragmentState) self).mClassName;
        ((api.android.os.Parcel) arg1).writeString(oA2);
        oA2 = ((api.androidx.fragment.app.FragmentState) self).mWho;
        ((api.android.os.Parcel) arg1).writeString(oA2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mFromLayout;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mFragmentId;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mContainerId;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        oA2 = ((api.androidx.fragment.app.FragmentState) self).mTag;
        ((api.android.os.Parcel) arg1).writeString(oA2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mRetainInstance;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mRemoving;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mDetached;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mHidden;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mMaxLifecycleState;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        oA2 = ((api.androidx.fragment.app.FragmentState) self).mTargetWho;
        ((api.android.os.Parcel) arg1).writeString(oA2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mTargetRequestCode;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.FragmentState) self).mUserVisibleHint;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        return;
    }
}
