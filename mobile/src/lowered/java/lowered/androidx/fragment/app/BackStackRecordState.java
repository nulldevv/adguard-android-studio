package lowered.androidx.fragment.app;

/** BackStackRecordState.java (androidx.fragment.app.BackStackRecordState) */
public final class BackStackRecordState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public static final String TAG = "FragmentManager";
    public int mBreadCrumbShortTitleRes;
    /** Ljava/lang/CharSequence; */
    public Object mBreadCrumbShortTitleText;
    public int mBreadCrumbTitleRes;
    /** Ljava/lang/CharSequence; */
    public Object mBreadCrumbTitleText;
    /** [I */
    public int[] mCurrentMaxLifecycleStates;
    /** Ljava/util/ArrayList; */
    public Object mFragmentWhos;
    public int mIndex;
    public String mName;
    /** [I */
    public int[] mOldMaxLifecycleStates;
    /** [I */
    public int[] mOps;
    public boolean mReorderingAllowed;
    /** Ljava/util/ArrayList; */
    public Object mSharedElementSourceNames;
    /** Ljava/util/ArrayList; */
    public Object mSharedElementTargetNames;
    public int mTransition;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.BackStackRecordState$1.$allocate();
        ((api.androidx.fragment.app.BackStackRecordState$1) o0).$init();
        api.androidx.fragment.app.BackStackRecordState.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.android.os.Parcel) arg1).createIntArray();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mOps = o0;
                    o0 = ((api.android.os.Parcel) arg1).createStringArrayList();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos = o0;
                    o0 = ((api.android.os.Parcel) arg1).createIntArray();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mOldMaxLifecycleStates = o0;
                    o0 = ((api.android.os.Parcel) arg1).createIntArray();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mCurrentMaxLifecycleStates = o0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mTransition = i0;
                    o0 = ((api.android.os.Parcel) arg1).readString();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mName = o0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mIndex = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleRes = i0;
                    o0 = api.android.text.TextUtils.CHAR_SEQUENCE_CREATOR;
                    o1 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.CharSequence.class);
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleText = o1;
                    i1 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleRes = i1;
                    o0 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleText = o0;
                    o0 = ((api.android.os.Parcel) arg1).createStringArrayList();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementSourceNames = o0;
                    o0 = ((api.android.os.Parcel) arg1).createStringArrayList();
                    ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementTargetNames = o0;
                    iA1 = ((api.android.os.Parcel) arg1).readInt();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.androidx.fragment.app.BackStackRecordState) self).mReorderingAllowed = iA1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/fragment/app/BackStackRecord;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mOps;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = i0 * 6;
                    o1 = new int[i1];
                    ((api.androidx.fragment.app.BackStackRecordState) self).mOps = o1;
                    i1 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mAddToBackStack;
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos = o1;
                    o1 = new int[i0];
                    ((api.androidx.fragment.app.BackStackRecordState) self).mOldMaxLifecycleStates = o1;
                    o1 = new int[i0];
                    ((api.androidx.fragment.app.BackStackRecordState) self).mCurrentMaxLifecycleStates = o1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    if (i1 >= i0) { block = 7; continue; }
                case 3:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mOps;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o4 = ((api.androidx.fragment.app.BackStackRecordState) self).mOps;
                    i5 = i2 + 1;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mCmd;
                    ((int[]) o4)[i2] = i6;
                    o4 = ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos;
                    o6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFragment;
                    if (o6 == null) { block = 5; continue; }
                case 4:
                    o6 = ((api.androidx.fragment.app.Fragment) o6).mWho;
                    block = 6; continue;
                case 5:
                    i6 = 0;
                    o6 = null;
                case 6:
                    ((api.java.util.ArrayList) o4).add(o6);
                    o4 = ((api.androidx.fragment.app.BackStackRecordState) self).mOps;
                    i6 = i2 + 2;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFromExpandedOp;
                    ((int[]) o4)[i5] = i7;
                    i5 = i2 + 3;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim;
                    ((int[]) o4)[i6] = i7;
                    i6 = i2 + 4;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim;
                    ((int[]) o4)[i5] = i7;
                    i5 = i2 + 5;
                    i7 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim;
                    ((int[]) o4)[i6] = i7;
                    i2 = i2 + 6;
                    i6 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim;
                    ((int[]) o4)[i5] = i6;
                    o4 = ((api.androidx.fragment.app.BackStackRecordState) self).mOldMaxLifecycleStates;
                    o5 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mOldMaxState;
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    ((int[]) o4)[i1] = i5;
                    o4 = ((api.androidx.fragment.app.BackStackRecordState) self).mCurrentMaxLifecycleStates;
                    o3 = ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mCurrentMaxState;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    ((int[]) o4)[i1] = i3;
                    i1 = i1 + 1;
                    block = 2; continue;
                case 7:
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mTransition;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mTransition = i0;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mName;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mName = o0;
                    i0 = ((api.androidx.fragment.app.BackStackRecord) arg1).mIndex;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mIndex = i0;
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbTitleRes;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleRes = i0;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbTitleText;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleText = o0;
                    i0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbShortTitleRes;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleRes = i0;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbShortTitleText;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleText = o0;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mSharedElementSourceNames;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementSourceNames = o0;
                    o0 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mSharedElementTargetNames;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementTargetNames = o0;
                    iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg1).mReorderingAllowed;
                    ((api.androidx.fragment.app.BackStackRecordState) self).mReorderingAllowed = iA1;
                    return;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Not on back stack";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** fillInBackStackRecord(Landroidx/fragment/app/BackStackRecord;)V */
    public static void fillInBackStackRecord(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    o3 = ((api.androidx.fragment.app.BackStackRecordState) self).mOps;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i4 = 1;
                    if (i1 >= i3) { block = 8; continue; }
                case 2:
                    o3 = api.androidx.fragment.app.FragmentTransaction$Op.$allocate();
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).$init();
                    o5 = ((api.androidx.fragment.app.BackStackRecordState) self).mOps;
                    i6 = i1 + 1;
                    i5 = ((int[]) o5)[i1];
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mCmd = i5;
                    i5 = 2;
                    i5 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i5);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = "Instantiate ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append$2(arg1);
                    o7 = " op #";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o7 = " base fragment #";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    o7 = ((api.androidx.fragment.app.BackStackRecordState) self).mOps;
                    i7 = ((int[]) o7)[i6];
                    ((api.java.lang.StringBuilder) o5).append(i7);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    o7 = "FragmentManager";
                    api.android.util.Log.v(o7, o5);
                case 4:
                    o5 = api.androidx.lifecycle.Lifecycle$State.values();
                    o7 = ((api.androidx.fragment.app.BackStackRecordState) self).mOldMaxLifecycleStates;
                    i7 = ((int[]) o7)[i2];
                    o5 = ((Object[]) o5)[i7];
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mOldMaxState = o5;
                    o5 = api.androidx.lifecycle.Lifecycle$State.values();
                    o7 = ((api.androidx.fragment.app.BackStackRecordState) self).mCurrentMaxLifecycleStates;
                    i7 = ((int[]) o7)[i2];
                    o5 = ((Object[]) o5)[i7];
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mCurrentMaxState = o5;
                    o5 = ((api.androidx.fragment.app.BackStackRecordState) self).mOps;
                    i7 = i1 + 2;
                    i6 = ((int[]) o5)[i6];
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i4 = i0;
                case 7:
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFromExpandedOp = i4;
                    i4 = i1 + 3;
                    i6 = ((int[]) o5)[i7];
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mEnterAnim = i6;
                    i7 = i1 + 4;
                    i4 = ((int[]) o5)[i4];
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mExitAnim = i4;
                    i8 = i1 + 5;
                    i7 = ((int[]) o5)[i7];
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopEnterAnim = i7;
                    i1 = i1 + 6;
                    i5 = ((int[]) o5)[i8];
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mPopExitAnim = i5;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mEnterAnim = i6;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mExitAnim = i4;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mPopEnterAnim = i7;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mPopExitAnim = i5;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).addOp(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    i0 = ((api.androidx.fragment.app.BackStackRecordState) self).mTransition;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mTransition = i0;
                    o0 = ((api.androidx.fragment.app.BackStackRecordState) self).mName;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mName = o0;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mAddToBackStack = i4;
                    i0 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleRes;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbTitleRes = i0;
                    o0 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleText;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbTitleText = o0;
                    i0 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleRes;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbShortTitleRes = i0;
                    o0 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleText;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mBreadCrumbShortTitleText = o0;
                    o0 = ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementSourceNames;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mSharedElementSourceNames = o0;
                    o0 = ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementTargetNames;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mSharedElementTargetNames = o0;
                    i0 = ((api.androidx.fragment.app.BackStackRecordState) self).mReorderingAllowed;
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).mReorderingAllowed = i0;
                    return;
            }
        }
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** instantiate(Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/BackStackRecord; */
    public static Object instantiate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.BackStackRecord.$allocate();
                    ((api.androidx.fragment.app.BackStackRecord) o0).$init(arg1);
                    ((api.androidx.fragment.app.BackStackRecordState) self).fillInBackStackRecord(o0);
                    i1 = ((api.androidx.fragment.app.BackStackRecordState) self).mIndex;
                    ((api.androidx.fragment.app.BackStackRecord) o0).mIndex = i1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    o2 = ((api.androidx.fragment.app.FragmentManager) arg1).findActiveFragment(o2);
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o3).mFragment = o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 1;
                    ((api.androidx.fragment.app.BackStackRecord) o0).bumpBackStackNesting(iA1);
                    return o0;
            }
        }
    }

    /** instantiate(Landroidx/fragment/app/FragmentManager;Ljava/util/Map;)Landroidx/fragment/app/BackStackRecord; */
    public static Object instantiate$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.BackStackRecord.$allocate();
                    ((api.androidx.fragment.app.BackStackRecord) o0).$init(arg1);
                    ((api.androidx.fragment.app.BackStackRecordState) self).fillInBackStackRecord(o0);
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    o1 = ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (iA1 >= i1) { block = 7; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos;
                    o1 = ((api.java.util.ArrayList) o1).get(iA1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Map) arg2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment.class);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.fragment.app.FragmentTransaction) o0).mOps;
                    o1 = ((api.java.util.ArrayList) o1).get(iA1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentTransaction$Op.class);
                    ((api.androidx.fragment.app.FragmentTransaction$Op) o1).mFragment = o2;
                    block = 6; continue;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Restoring FragmentTransaction ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.androidx.fragment.app.BackStackRecordState) self).mName;
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = " failed due to missing saved state for Fragment (";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mOps;
        ((api.android.os.Parcel) arg1).writeIntArray(oA2);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mFragmentWhos;
        ((api.android.os.Parcel) arg1).writeStringList(oA2);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mOldMaxLifecycleStates;
        ((api.android.os.Parcel) arg1).writeIntArray(oA2);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mCurrentMaxLifecycleStates;
        ((api.android.os.Parcel) arg1).writeIntArray(oA2);
        arg2 = ((api.androidx.fragment.app.BackStackRecordState) self).mTransition;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mName;
        ((api.android.os.Parcel) arg1).writeString(oA2);
        arg2 = ((api.androidx.fragment.app.BackStackRecordState) self).mIndex;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleRes;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbTitleText;
        i0 = 0;
        o0 = null;
        api.android.text.TextUtils.writeToParcel(oA2, arg1, i0);
        arg2 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleRes;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mBreadCrumbShortTitleText;
        api.android.text.TextUtils.writeToParcel(oA2, arg1, i0);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementSourceNames;
        ((api.android.os.Parcel) arg1).writeStringList(oA2);
        oA2 = ((api.androidx.fragment.app.BackStackRecordState) self).mSharedElementTargetNames;
        ((api.android.os.Parcel) arg1).writeStringList(oA2);
        arg2 = ((api.androidx.fragment.app.BackStackRecordState) self).mReorderingAllowed;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        return;
    }
}
