package lowered.androidx.navigation;

/** androidx.navigation.NavBackStackEntryState */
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
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "inParcel";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        o0 = ((api.android.os.Parcel) arg1).readString();
        api.kotlin.jvm.internal.p.c(o0);
        ((api.androidx.navigation.NavBackStackEntryState) self).id = o0;
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.androidx.navigation.NavBackStackEntryState) self).destinationId = i0;
        o0 = api.androidx.navigation.NavBackStackEntryState.class;
        o1 = ((api.java.lang.Class) o0).getClassLoader();
        o1 = ((api.android.os.Parcel) arg1).readBundle(o1);
        ((api.androidx.navigation.NavBackStackEntryState) self).args = o1;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        arg1 = ((api.android.os.Parcel) arg1).readBundle(o0);
        api.kotlin.jvm.internal.p.c(arg1);
        ((api.androidx.navigation.NavBackStackEntryState) self).savedState = arg1;
        return;
    }

    /** <init>(Landroidx/navigation/NavBackStackEntry;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "entry";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        o0 = ((api.androidx.navigation.NavBackStackEntry) arg1).getId();
        ((api.androidx.navigation.NavBackStackEntryState) self).id = o0;
        o0 = ((api.androidx.navigation.NavBackStackEntry) arg1).getDestination();
        i0 = ((api.androidx.navigation.NavDestination) o0).getId();
        ((api.androidx.navigation.NavBackStackEntryState) self).destinationId = i0;
        o0 = ((api.androidx.navigation.NavBackStackEntry) arg1).getArguments();
        ((api.androidx.navigation.NavBackStackEntryState) self).args = o0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        ((api.androidx.navigation.NavBackStackEntryState) self).savedState = o0;
        ((api.androidx.navigation.NavBackStackEntry) arg1).saveState(o0);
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
    public static Object instantiate(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "hostLifecycleState";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.androidx.navigation.NavBackStackEntryState) self).args;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.android.content.Context) arg1).getClassLoader();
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
                    o2 = arg1;
                    o3 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    arg1 = ((api.androidx.navigation.NavBackStackEntry$Companion) o1).create(o2, o3, o4, o5, o6, o7, o8);
                    return arg1;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = "parcel";
        api.kotlin.jvm.internal.p.f(arg1, oA2);
        oA2 = ((api.androidx.navigation.NavBackStackEntryState) self).id;
        ((api.android.os.Parcel) arg1).writeString(oA2);
        arg2 = ((api.androidx.navigation.NavBackStackEntryState) self).destinationId;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        oA2 = ((api.androidx.navigation.NavBackStackEntryState) self).args;
        ((api.android.os.Parcel) arg1).writeBundle(oA2);
        oA2 = ((api.androidx.navigation.NavBackStackEntryState) self).savedState;
        ((api.android.os.Parcel) arg1).writeBundle(oA2);
        return;
    }
}
