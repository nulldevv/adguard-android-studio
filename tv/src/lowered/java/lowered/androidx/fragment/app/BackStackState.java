package lowered.androidx.fragment.app;

/** BackStackState.java (androidx.fragment.app.BackStackState) */
public final class BackStackState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Ljava/util/List; */
    public Object mFragments;
    /** Ljava/util/List; */
    public Object mTransactions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.BackStackState$1.$allocate();
        ((api.androidx.fragment.app.BackStackState$1) o0).$init();
        api.androidx.fragment.app.BackStackState.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.android.os.Parcel) arg1).createStringArrayList();
        ((api.androidx.fragment.app.BackStackState) self).mFragments = o0;
        o0 = api.androidx.fragment.app.BackStackRecordState.CREATOR;
        arg1 = ((api.android.os.Parcel) arg1).createTypedArrayList(o0);
        ((api.androidx.fragment.app.BackStackState) self).mTransactions = arg1;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.fragment.app.BackStackState) self).mFragments = arg1;
        ((api.androidx.fragment.app.BackStackState) self).mTransactions = arg2;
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

    /** instantiate(Landroidx/fragment/app/FragmentManager;Ljava/util/Map;)Ljava/util/List; */
    public static Object instantiate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    o1 = ((api.androidx.fragment.app.BackStackState) self).mFragments;
                    i1 = ((api.java.util.List) o1).size();
                    ((api.java.util.HashMap) o0).$init(i1);
                    o1 = ((api.androidx.fragment.app.BackStackState) self).mFragments;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.java.util.Map) arg2).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.fragment.app.Fragment) o3).mWho;
                    ((api.java.util.HashMap) o0).put(o2, o3);
                    block = 1; continue;
                case 4:
                    o3 = ((api.androidx.fragment.app.FragmentManager) arg1).getFragmentStore();
                    i4 = 0;
                    o4 = null;
                    o2 = ((api.androidx.fragment.app.FragmentStore) o3).setSavedState(o2, o4);
                    if (o2 == null) { block = 1; continue; }
                case 5:
                    o3 = ((api.androidx.fragment.app.FragmentManager) arg1).getHost();
                    o3 = ((api.androidx.fragment.app.FragmentHostCallback) o3).getContext();
                    o3 = ((api.android.content.Context) o3).getClassLoader();
                    o4 = "state";
                    o4 = ((api.android.os.Bundle) o2).getParcelable(o4);
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.FragmentState.class);
                    o5 = ((api.androidx.fragment.app.FragmentManager) arg1).getFragmentFactory();
                    o4 = ((api.androidx.fragment.app.FragmentState) o4).instantiate(o5, o3);
                    ((api.androidx.fragment.app.Fragment) o4).mSavedFragmentState = o2;
                    o5 = "savedInstanceState";
                    o6 = ((api.android.os.Bundle) o2).getBundle(o5);
                    if (o6 != null) { block = 7; continue; }
                case 6:
                    o6 = ((api.androidx.fragment.app.Fragment) o4).mSavedFragmentState;
                    o7 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o7).$init();
                    ((api.android.os.Bundle) o6).putBundle(o5, o7);
                case 7:
                    o5 = "arguments";
                    o2 = ((api.android.os.Bundle) o2).getBundle(o5);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    ((api.android.os.Bundle) o2).setClassLoader(o3);
                case 9:
                    ((api.androidx.fragment.app.Fragment) o4).setArguments(o2);
                    o2 = ((api.androidx.fragment.app.Fragment) o4).mWho;
                    ((api.java.util.HashMap) o0).put(o2, o4);
                    block = 1; continue;
                case 10:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    o1 = ((api.androidx.fragment.app.BackStackState) self).mTransactions;
                    o1 = ((api.java.util.List) o1).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.BackStackRecordState.class);
                    o2 = ((api.androidx.fragment.app.BackStackRecordState) o2).instantiate(arg1, o0);
                    ((api.java.util.ArrayList) arg2).add(o2);
                    block = 11; continue;
                case 13:
                    return arg2;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.androidx.fragment.app.BackStackState) self).mFragments;
        ((api.android.os.Parcel) arg1).writeStringList(oA2);
        oA2 = ((api.androidx.fragment.app.BackStackState) self).mTransactions;
        ((api.android.os.Parcel) arg1).writeTypedList(oA2);
        return;
    }
}
