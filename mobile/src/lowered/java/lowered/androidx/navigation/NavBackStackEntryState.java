package lowered.androidx.navigation;

/** NavBackStackEntryState.kt (androidx.navigation.NavBackStackEntryState) */
public final class NavBackStackEntryState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Landroidx/navigation/NavBackStackEntryState$Companion; */
    public static Object Companion;
    /** Landroid/os/Bundle; */
    public Object args;
    public int destinationId;
    public String id;
    /** Landroid/os/Bundle; */
    public Object savedState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavBackStackEntryState$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavBackStackEntryState$Companion) o0).$init(o1);
        api.androidx.navigation.NavBackStackEntryState.Companion = o0;
        o0 = api.androidx.navigation.NavBackStackEntryState$Companion$CREATOR$1.$allocate();
        ((api.androidx.navigation.NavBackStackEntryState$Companion$CREATOR$1) o0).$init();
        api.androidx.navigation.NavBackStackEntryState.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object inParcel) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "inParcel";
        api.kotlin.jvm.internal.Intrinsics.g(inParcel, o0);
        ((api.java.lang.Object) self).$init();
        o0 = ((api.android.os.Parcel) inParcel).readString();
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        ((api.androidx.navigation.NavBackStackEntryState) self).id = o0;
        i0 = ((api.android.os.Parcel) inParcel).readInt();
        ((api.androidx.navigation.NavBackStackEntryState) self).destinationId = i0;
        o0 = api.androidx.navigation.NavBackStackEntryState.class;
        o1 = ((api.java.lang.Class) o0).getClassLoader();
        o1 = ((api.android.os.Parcel) inParcel).readBundle(o1);
        ((api.androidx.navigation.NavBackStackEntryState) self).args = o1;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        inParcel = ((api.android.os.Parcel) inParcel).readBundle(o0);
        api.kotlin.jvm.internal.Intrinsics.d(inParcel);
        ((api.androidx.navigation.NavBackStackEntryState) self).savedState = inParcel;
        return;
    }

    /** <init>(Landroidx/navigation/NavBackStackEntry;)V */
    public static void initialize$2(Object self, Object entry) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "entry";
        api.kotlin.jvm.internal.Intrinsics.g(entry, o0);
        ((api.java.lang.Object) self).$init();
        o0 = ((api.androidx.navigation.NavBackStackEntry) entry).getId();
        ((api.androidx.navigation.NavBackStackEntryState) self).id = o0;
        o0 = ((api.androidx.navigation.NavBackStackEntry) entry).getDestination();
        i0 = ((api.androidx.navigation.NavDestination) o0).getId();
        ((api.androidx.navigation.NavBackStackEntryState) self).destinationId = i0;
        o0 = ((api.androidx.navigation.NavBackStackEntry) entry).getArguments();
        ((api.androidx.navigation.NavBackStackEntryState) self).args = o0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        ((api.androidx.navigation.NavBackStackEntryState) self).savedState = o0;
        ((api.androidx.navigation.NavBackStackEntry) entry).saveState(o0);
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

    /** getArgs()Landroid/os/Bundle; */
    public static Object getArgs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntryState) self).args;
        return o0;
    }

    /** getDestinationId()I */
    public static int getDestinationId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavBackStackEntryState) self).destinationId;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntryState) self).id;
        return o0;
    }

    /** getSavedState()Landroid/os/Bundle; */
    public static Object getSavedState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavBackStackEntryState) self).savedState;
        return o0;
    }

    /** instantiate(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/NavControllerViewModel;)Landroidx/navigation/NavBackStackEntry; */
    public static Object instantiate(Object self, Object context, Object destination, Object hostLifecycleState, Object viewModel) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(destination, o0);
                    o0 = "hostLifecycleState";
                    api.kotlin.jvm.internal.Intrinsics.g(hostLifecycleState, o0);
                    o0 = ((api.androidx.navigation.NavBackStackEntryState) self).args;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.android.content.Context) context).getClassLoader();
                    ((api.android.os.Bundle) o0).setClassLoader(o1);
                case 2:
                    o4 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o1 = api.androidx.navigation.NavBackStackEntry.Companion;
                    o7 = ((api.androidx.navigation.NavBackStackEntryState) self).id;
                    o8 = ((api.androidx.navigation.NavBackStackEntryState) self).savedState;
                    o2 = context;
                    o3 = destination;
                    o5 = hostLifecycleState;
                    o6 = viewModel;
                    context = ((api.androidx.navigation.NavBackStackEntry$Companion) o1).create(o2, o3, o4, o5, o6, o7, o8);
                    return context;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object parcel, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = "parcel";
        api.kotlin.jvm.internal.Intrinsics.g(parcel, oA2);
        oA2 = ((api.androidx.navigation.NavBackStackEntryState) self).id;
        ((api.android.os.Parcel) parcel).writeString(oA2);
        arg2 = ((api.androidx.navigation.NavBackStackEntryState) self).destinationId;
        ((api.android.os.Parcel) parcel).writeInt(arg2);
        oA2 = ((api.androidx.navigation.NavBackStackEntryState) self).args;
        ((api.android.os.Parcel) parcel).writeBundle(oA2);
        oA2 = ((api.androidx.navigation.NavBackStackEntryState) self).savedState;
        ((api.android.os.Parcel) parcel).writeBundle(oA2);
        return;
    }
}
