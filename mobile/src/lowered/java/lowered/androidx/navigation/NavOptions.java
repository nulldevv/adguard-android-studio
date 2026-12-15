package lowered.androidx.navigation;

/** NavOptions.kt (androidx.navigation.NavOptions) */
public final class NavOptions {
    public int enterAnim;
    public int exitAnim;
    public int popEnterAnim;
    public int popExitAnim;
    public int popUpToId;
    public boolean popUpToInclusive;
    public String popUpToRoute;
    public boolean popUpToSaveState;
    public boolean restoreState;
    public boolean singleTop;

    /** <init>(ZZIZZIIII)V */
    public static void initialize(Object self, int singleTop, int restoreState, int popUpToId, int popUpToInclusive, int popUpToSaveState, int enterAnim, int exitAnim, int popEnterAnim, int popExitAnim) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavOptions) self).singleTop = singleTop;
        ((api.androidx.navigation.NavOptions) self).restoreState = restoreState;
        ((api.androidx.navigation.NavOptions) self).popUpToId = popUpToId;
        ((api.androidx.navigation.NavOptions) self).popUpToInclusive = popUpToInclusive;
        ((api.androidx.navigation.NavOptions) self).popUpToSaveState = popUpToSaveState;
        ((api.androidx.navigation.NavOptions) self).enterAnim = enterAnim;
        ((api.androidx.navigation.NavOptions) self).exitAnim = exitAnim;
        ((api.androidx.navigation.NavOptions) self).popEnterAnim = popEnterAnim;
        ((api.androidx.navigation.NavOptions) self).popExitAnim = popExitAnim;
        return;
    }

    /** <init>(ZZLjava/lang/String;ZZIIII)V */
    public static void initialize$2(Object self, int singleTop, int restoreState, Object popUpToRoute, int popUpToInclusive, int popUpToSaveState, int enterAnim, int exitAnim, int popEnterAnim, int popExitAnim) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = popUpToRoute;
        o1 = api.androidx.navigation.NavDestination.Companion;
        o1 = ((api.androidx.navigation.NavDestination$Companion) o1).createRoute(popUpToRoute);
        i5 = ((api.java.lang.String) o1).$hashCode();
        o2 = self;
        i3 = singleTop;
        i4 = restoreState;
        i6 = popUpToInclusive;
        i7 = popUpToSaveState;
        i8 = enterAnim;
        i9 = exitAnim;
        i10 = popEnterAnim;
        i11 = popExitAnim;
        ((api.androidx.navigation.NavOptions) o2).$init(i3, i4, i5, i6, i7, i8, i9, i10, i11);
        o1 = self;
        ((api.androidx.navigation.NavOptions) o1).popUpToRoute = o0;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (other == null) { block = 18; continue; }
                case 3:
                    i2 = (other instanceof api.androidx.navigation.NavOptions ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 18; continue;
                case 5:
                    i2 = ((api.androidx.navigation.NavOptions) self).singleTop;
                    other = bridge.Runtime.cast(other, api.androidx.navigation.NavOptions.class);
                    i3 = ((api.androidx.navigation.NavOptions) other).singleTop;
                    if (i2 != i3) { block = 16; continue; }
                case 6:
                    i2 = ((api.androidx.navigation.NavOptions) self).restoreState;
                    i3 = ((api.androidx.navigation.NavOptions) other).restoreState;
                    if (i2 != i3) { block = 16; continue; }
                case 7:
                    i2 = ((api.androidx.navigation.NavOptions) self).popUpToId;
                    i3 = ((api.androidx.navigation.NavOptions) other).popUpToId;
                    if (i2 != i3) { block = 16; continue; }
                case 8:
                    o2 = ((api.androidx.navigation.NavOptions) self).popUpToRoute;
                    o3 = ((api.androidx.navigation.NavOptions) other).popUpToRoute;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 16; continue; }
                case 9:
                    i2 = ((api.androidx.navigation.NavOptions) self).popUpToInclusive;
                    i3 = ((api.androidx.navigation.NavOptions) other).popUpToInclusive;
                    if (i2 != i3) { block = 16; continue; }
                case 10:
                    i2 = ((api.androidx.navigation.NavOptions) self).popUpToSaveState;
                    i3 = ((api.androidx.navigation.NavOptions) other).popUpToSaveState;
                    if (i2 != i3) { block = 16; continue; }
                case 11:
                    i2 = ((api.androidx.navigation.NavOptions) self).enterAnim;
                    i3 = ((api.androidx.navigation.NavOptions) other).enterAnim;
                    if (i2 != i3) { block = 16; continue; }
                case 12:
                    i2 = ((api.androidx.navigation.NavOptions) self).exitAnim;
                    i3 = ((api.androidx.navigation.NavOptions) other).exitAnim;
                    if (i2 != i3) { block = 16; continue; }
                case 13:
                    i2 = ((api.androidx.navigation.NavOptions) self).popEnterAnim;
                    i3 = ((api.androidx.navigation.NavOptions) other).popEnterAnim;
                    if (i2 != i3) { block = 16; continue; }
                case 14:
                    i2 = ((api.androidx.navigation.NavOptions) self).popExitAnim;
                    iA1 = ((api.androidx.navigation.NavOptions) other).popExitAnim;
                    if (i2 != iA1) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = i1;
                case 17:
                    return i0;
                case 18:
                    return i1;
            }
        }
    }

    /** getEnterAnim()I */
    public static int getEnterAnim(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).enterAnim;
        return i0;
    }

    /** getExitAnim()I */
    public static int getExitAnim(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).exitAnim;
        return i0;
    }

    /** getPopEnterAnim()I */
    public static int getPopEnterAnim(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).popEnterAnim;
        return i0;
    }

    /** getPopExitAnim()I */
    public static int getPopExitAnim(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).popExitAnim;
        return i0;
    }

    /** getPopUpTo()I */
    public static int getPopUpTo(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).popUpToId;
        return i0;
    }

    /** getPopUpToId()I */
    public static int getPopUpToId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).popUpToId;
        return i0;
    }

    /** getPopUpToRoute()Ljava/lang/String; */
    public static Object getPopUpToRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavOptions) self).popUpToRoute;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavOptions) self).shouldLaunchSingleTop();
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).shouldRestoreState();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).popUpToId;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.NavOptions) self).popUpToRoute;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).isPopUpToInclusive();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).shouldPopUpToSaveState();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).enterAnim;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).exitAnim;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).popEnterAnim;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.navigation.NavOptions) self).popExitAnim;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isPopUpToInclusive()Z */
    public static int isPopUpToInclusive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).popUpToInclusive;
        return i0;
    }

    /** shouldLaunchSingleTop()Z */
    public static int shouldLaunchSingleTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).singleTop;
        return i0;
    }

    /** shouldPopUpToSaveState()Z */
    public static int shouldPopUpToSaveState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).popUpToSaveState;
        return i0;
    }

    /** shouldRestoreState()Z */
    public static int shouldRestoreState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptions) self).restoreState;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.androidx.navigation.NavOptions.class;
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavOptions) self).singleTop;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "launchSingleTop ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    i1 = ((api.androidx.navigation.NavOptions) self).restoreState;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = "restoreState ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o1 = ((api.androidx.navigation.NavOptions) self).popUpToRoute;
                    o2 = ")";
                    i3 = -1;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    i4 = ((api.androidx.navigation.NavOptions) self).popUpToId;
                    if (i4 == i3) { block = 15; continue; }
                case 6:
                    if (o1 == null) { block = 15; continue; }
                case 7:
                    o1 = "popUpTo(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavOptions) self).popUpToRoute;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 10; continue;
                case 9:
                    o1 = "0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavOptions) self).popUpToId;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 10:
                    i1 = ((api.androidx.navigation.NavOptions) self).popUpToInclusive;
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = " inclusive";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 12:
                    i1 = ((api.androidx.navigation.NavOptions) self).popUpToSaveState;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = " saveState";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 14:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 15:
                    i1 = ((api.androidx.navigation.NavOptions) self).enterAnim;
                    if (i1 != i3) { block = 19; continue; }
                case 16:
                    i1 = ((api.androidx.navigation.NavOptions) self).exitAnim;
                    if (i1 != i3) { block = 19; continue; }
                case 17:
                    i1 = ((api.androidx.navigation.NavOptions) self).popEnterAnim;
                    if (i1 != i3) { block = 19; continue; }
                case 18:
                    i1 = ((api.androidx.navigation.NavOptions) self).popExitAnim;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    o1 = "anim(enterAnim=0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavOptions) self).enterAnim;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " exitAnim=0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavOptions) self).exitAnim;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " popEnterAnim=0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavOptions) self).popEnterAnim;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " popExitAnim=0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavOptions) self).popExitAnim;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 20:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }
}
