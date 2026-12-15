package lowered.androidx.navigation;

/** NavDestination.kt (androidx.navigation.NavDestination$DeepLinkMatch) */
public final class NavDestination$DeepLinkMatch {
    /** Landroidx/navigation/NavDestination; */
    public Object destination;
    public boolean hasMatchingAction;
    public boolean isExactDeepLink;
    /** Landroid/os/Bundle; */
    public Object matchingArgs;
    public int matchingPathSegments;
    public int mimeTypeMatchLevel;

    /** <init>(Landroidx/navigation/NavDestination;Landroid/os/Bundle;ZIZI)V */
    public static void initialize(Object self, Object destination, Object matchingArgs, int isExactDeepLink, int matchingPathSegments, int hasMatchingAction, int mimeTypeMatchLevel) throws Throwable {
        Object o0 = null;
        o0 = "destination";
        api.kotlin.jvm.internal.Intrinsics.f(destination, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).destination = destination;
        ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).matchingArgs = matchingArgs;
        ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).isExactDeepLink = isExactDeepLink;
        ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).matchingPathSegments = matchingPathSegments;
        ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).hasMatchingAction = hasMatchingAction;
        ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).mimeTypeMatchLevel = mimeTypeMatchLevel;
        return;
    }

    /** compareTo(Landroidx/navigation/NavDestination$DeepLinkMatch;)I */
    public static int compareTo(Object self, Object other) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(other, o0);
                    i0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).isExactDeepLink;
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).isExactDeepLink;
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i2 = -1;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).isExactDeepLink;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).matchingPathSegments;
                    i3 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).matchingPathSegments;
                    i0 = i0 - i3;
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    if (i0 >= 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).matchingArgs;
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o3 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).matchingArgs;
                    if (o3 != null) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    if (o0 != null) { block = 16; continue; }
                case 14:
                    o3 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).matchingArgs;
                    if (o3 == null) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    if (o0 == null) { block = 21; continue; }
                case 17:
                    i0 = ((api.android.os.BaseBundle) o0).size();
                    o3 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).matchingArgs;
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    i3 = ((api.android.os.BaseBundle) o3).size();
                    i0 = i0 - i3;
                    if (i0 <= 0) { block = 19; continue; }
                case 18:
                    return i1;
                case 19:
                    if (i0 >= 0) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    i0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).hasMatchingAction;
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    i3 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).hasMatchingAction;
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    return i1;
                case 24:
                    if (i0 != 0) { block = 27; continue; }
                case 25:
                    i0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).hasMatchingAction;
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    return i2;
                case 27:
                    i0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).mimeTypeMatchLevel;
                    iA1 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) other).mimeTypeMatchLevel;
                    i0 = i0 - iA1;
                    return i0;
            }
        }
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavDestination$DeepLinkMatch.class);
        iA1 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).compareTo(arg1);
        return iA1;
    }

    /** getDestination()Landroidx/navigation/NavDestination; */
    public static Object getDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).destination;
        return o0;
    }

    /** getMatchingArgs()Landroid/os/Bundle; */
    public static Object getMatchingArgs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).matchingArgs;
        return o0;
    }

    /** hasMatchingArgs(Landroid/os/Bundle;)Z */
    public static int hasMatchingArgs(Object self, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arguments == null) { block = 18; continue; }
                case 1:
                    o1 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).matchingArgs;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 18; continue;
                case 3:
                    o1 = ((api.android.os.BaseBundle) o1).keySet();
                    o2 = "matchingArgs.keySet()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = ((api.android.os.BaseBundle) arguments).containsKey(o2);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o3 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).destination;
                    o3 = api.androidx.navigation.NavDestination.access$get_arguments$p(o3);
                    o3 = ((api.java.util.Map) o3).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavArgument.class);
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o3 = ((api.androidx.navigation.NavArgument) o3).getType();
                    block = 10; continue;
                case 9:
                    o3 = o4;
                case 10:
                    o5 = "key";
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    o6 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) self).matchingArgs;
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o5);
                    o6 = ((api.androidx.navigation.NavType) o3).get(o6, o2);
                    block = 13; continue;
                case 12:
                    o6 = o4;
                case 13:
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o5);
                    o4 = ((api.androidx.navigation.NavType) o3).get(arguments, o2);
                case 15:
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o6, o4);
                    if (i2 != 0) { block = 4; continue; }
                case 16:
                    return i0;
                case 17:
                    iA1 = 1;
                    return iA1;
                case 18:
                    return i0;
            }
        }
    }
}
