package lowered.androidx.navigation;

/** androidx.navigation.NavOptionsBuilder */
public final class NavOptionsBuilder {
    /** Landroidx/navigation/NavOptions$Builder; */
    public Object builder;
    public boolean inclusive;
    public boolean launchSingleTop;
    public int popUpToId;
    public String popUpToRoute;
    public boolean restoreState;
    public boolean saveState;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.navigation.NavOptions$Builder.$allocate();
        ((api.androidx.navigation.NavOptions$Builder) o0).$init();
        ((api.androidx.navigation.NavOptionsBuilder) self).builder = o0;
        i0 = -1;
        ((api.androidx.navigation.NavOptionsBuilder) self).popUpToId = i0;
        return;
    }

    /** getPopUpTo$annotations()V */
    public static void getPopUpTo$annotations() throws Throwable {
        return;
    }

    /** popUpTo$default(Landroidx/navigation/NavOptionsBuilder;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void popUpTo$default(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.navigation.NavOptionsBuilder$popUpTo$1.INSTANCE;
                case 2:
                    ((api.androidx.navigation.NavOptionsBuilder) arg1).popUpTo(arg2, arg3);
                    return;
            }
        }
    }

    /** popUpTo$default(Landroidx/navigation/NavOptionsBuilder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void popUpTo$default$2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.navigation.NavOptionsBuilder$popUpTo$2.INSTANCE;
                case 2:
                    ((api.androidx.navigation.NavOptionsBuilder) arg1).popUpTo(arg2, arg3);
                    return;
            }
        }
    }

    /** setPopUpToRoute(Ljava/lang/String;)V */
    public static void setPopUpToRoute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = api.N8.o.y(arg1);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.navigation.NavOptionsBuilder) self).popUpToRoute = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.navigation.NavOptionsBuilder) self).inclusive = iA1;
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pop up to an empty route";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    return;
            }
        }
    }

    /** anim(Lkotlin/jvm/functions/Function1;)V */
    public static void anim(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "animBuilder";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.navigation.AnimBuilder.$allocate();
        ((api.androidx.navigation.AnimBuilder) o0).$init();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.androidx.navigation.NavOptionsBuilder) self).builder;
        i1 = ((api.androidx.navigation.AnimBuilder) o0).getEnter();
        arg1 = ((api.androidx.navigation.NavOptions$Builder) arg1).setEnterAnim(i1);
        i1 = ((api.androidx.navigation.AnimBuilder) o0).getExit();
        arg1 = ((api.androidx.navigation.NavOptions$Builder) arg1).setExitAnim(i1);
        i1 = ((api.androidx.navigation.AnimBuilder) o0).getPopEnter();
        arg1 = ((api.androidx.navigation.NavOptions$Builder) arg1).setPopEnterAnim(i1);
        i0 = ((api.androidx.navigation.AnimBuilder) o0).getPopExit();
        ((api.androidx.navigation.NavOptions$Builder) arg1).setPopExitAnim(i0);
        return;
    }

    /** build$navigation_common_release()Landroidx/navigation/NavOptions; */
    public static Object build$navigation_common_release(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavOptionsBuilder) self).builder;
                    i1 = ((api.androidx.navigation.NavOptionsBuilder) self).launchSingleTop;
                    ((api.androidx.navigation.NavOptions$Builder) o0).setLaunchSingleTop(i1);
                    i1 = ((api.androidx.navigation.NavOptionsBuilder) self).restoreState;
                    ((api.androidx.navigation.NavOptions$Builder) o0).setRestoreState(i1);
                    o1 = ((api.androidx.navigation.NavOptionsBuilder) self).popUpToRoute;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.navigation.NavOptionsBuilder) self).inclusive;
                    i3 = ((api.androidx.navigation.NavOptionsBuilder) self).saveState;
                    ((api.androidx.navigation.NavOptions$Builder) o0).setPopUpTo(o1, i2, i3);
                    block = 3; continue;
                case 2:
                    i1 = ((api.androidx.navigation.NavOptionsBuilder) self).popUpToId;
                    i2 = ((api.androidx.navigation.NavOptionsBuilder) self).inclusive;
                    i3 = ((api.androidx.navigation.NavOptionsBuilder) self).saveState;
                    ((api.androidx.navigation.NavOptions$Builder) o0).setPopUpTo(i1, i2, i3);
                case 3:
                    o0 = ((api.androidx.navigation.NavOptions$Builder) o0).build();
                    return o0;
            }
        }
    }

    /** getLaunchSingleTop()Z */
    public static int getLaunchSingleTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptionsBuilder) self).launchSingleTop;
        return i0;
    }

    /** getPopUpTo()I */
    public static int getPopUpTo(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptionsBuilder) self).popUpToId;
        return i0;
    }

    /** getPopUpToId()I */
    public static int getPopUpToId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptionsBuilder) self).popUpToId;
        return i0;
    }

    /** getPopUpToRoute()Ljava/lang/String; */
    public static Object getPopUpToRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavOptionsBuilder) self).popUpToRoute;
        return o0;
    }

    /** getRestoreState()Z */
    public static int getRestoreState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavOptionsBuilder) self).restoreState;
        return i0;
    }

    /** popUpTo(ILkotlin/jvm/functions/Function1;)V */
    public static void popUpTo(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        o0 = "popUpToBuilder";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.androidx.navigation.NavOptionsBuilder) self).setPopUpToId$navigation_common_release(arg1);
        arg1 = 0;
        oA1 = null;
        ((api.androidx.navigation.NavOptionsBuilder) self).setPopUpToRoute(oA1);
        oA1 = api.androidx.navigation.PopUpToBuilder.$allocate();
        ((api.androidx.navigation.PopUpToBuilder) oA1).$init();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(oA1);
        iA2 = ((api.androidx.navigation.PopUpToBuilder) oA1).getInclusive();
        ((api.androidx.navigation.NavOptionsBuilder) self).inclusive = iA2;
        arg1 = ((api.androidx.navigation.PopUpToBuilder) oA1).getSaveState();
        ((api.androidx.navigation.NavOptionsBuilder) self).saveState = arg1;
        return;
    }

    /** popUpTo(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void popUpTo$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "popUpToBuilder";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.androidx.navigation.NavOptionsBuilder) self).setPopUpToRoute(arg1);
        iA1 = -1;
        ((api.androidx.navigation.NavOptionsBuilder) self).setPopUpToId$navigation_common_release(iA1);
        arg1 = api.androidx.navigation.PopUpToBuilder.$allocate();
        ((api.androidx.navigation.PopUpToBuilder) arg1).$init();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        iA2 = ((api.androidx.navigation.PopUpToBuilder) arg1).getInclusive();
        ((api.androidx.navigation.NavOptionsBuilder) self).inclusive = iA2;
        iA1 = ((api.androidx.navigation.PopUpToBuilder) arg1).getSaveState();
        ((api.androidx.navigation.NavOptionsBuilder) self).saveState = iA1;
        return;
    }

    /** setLaunchSingleTop(Z)V */
    public static void setLaunchSingleTop(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.NavOptionsBuilder) self).launchSingleTop = arg1;
        return;
    }

    /** setPopUpTo(I)V */
    public static void setPopUpTo(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.androidx.navigation.NavOptionsBuilder.popUpTo$default(self, arg1, o0, i1, o0);
        return;
    }

    /** setPopUpToId$navigation_common_release(I)V */
    public static void setPopUpToId$navigation_common_release(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.navigation.NavOptionsBuilder) self).popUpToId = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.navigation.NavOptionsBuilder) self).inclusive = arg1;
        return;
    }

    /** setRestoreState(Z)V */
    public static void setRestoreState(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.NavOptionsBuilder) self).restoreState = arg1;
        return;
    }
}
