package lowered.androidx.navigation;

/** ActivityNavigator.kt (androidx.navigation.ActivityNavigator) */
public final class ActivityNavigator {
    /** Landroidx/navigation/ActivityNavigator$Companion; */
    public static Object Companion;
    public static final String EXTRA_NAV_CURRENT = "android-support-navigation:ActivityNavigator:current";
    public static final String EXTRA_NAV_SOURCE = "android-support-navigation:ActivityNavigator:source";
    public static final String EXTRA_POP_ENTER_ANIM = "android-support-navigation:ActivityNavigator:popEnterAnim";
    public static final String EXTRA_POP_EXIT_ANIM = "android-support-navigation:ActivityNavigator:popExitAnim";
    public static final String LOG_TAG = "ActivityNavigator";
    /** Landroid/content/Context; */
    public Object context;
    /** Landroid/app/Activity; */
    public Object hostActivity;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.ActivityNavigator$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.ActivityNavigator$Companion) o0).$init(o1);
        api.androidx.navigation.ActivityNavigator.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    ((api.androidx.navigation.Navigator) self).$init();
                    ((api.androidx.navigation.ActivityNavigator) self).context = context;
                    o0 = api.androidx.navigation.ActivityNavigator$hostActivity$1.INSTANCE;
                    context = api.U7.k.i(context, o0);
                    context = ((api.U7.Sequence) context).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) context).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) context).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.content.Context.class);
                    i1 = (o1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    ((api.androidx.navigation.ActivityNavigator) self).hostActivity = o0;
                    return;
            }
        }
    }

    /** applyPopAnimationsToPendingTransition(Landroid/app/Activity;)V */
    public static void applyPopAnimationsToPendingTransition(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.ActivityNavigator.Companion;
        ((api.androidx.navigation.ActivityNavigator$Companion) o0).applyPopAnimationsToPendingTransition(arg1);
        return;
    }

    /** createDestination()Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object createDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.ActivityNavigator$Destination.$allocate();
        ((api.androidx.navigation.ActivityNavigator$Destination) o0).$init(self);
        return o0;
    }

    /** createDestination()Landroidx/navigation/NavDestination; */
    public static Object createDestination$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigator) self).createDestination();
        return o0;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigator) self).context;
        return o0;
    }

    /** navigate(Landroidx/navigation/ActivityNavigator$Destination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Landroidx/navigation/NavDestination; */
    public static Object navigate(Object self, Object destination, Object args, Object navOptions, Object navigatorExtras) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.f(destination, o0);
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) destination).getIntent();
                    if (o0 == null) { block = 45; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = ((api.androidx.navigation.ActivityNavigator$Destination) destination).getIntent();
                    ((api.android.content.Intent) o0).$init$2(o1);
                    if (args == null) { block = 11; continue; }
                case 2:
                    ((api.android.content.Intent) o0).putExtras(args);
                    o1 = ((api.androidx.navigation.ActivityNavigator$Destination) destination).getDataPattern();
                    if (o1 == null) { block = 11; continue; }
                case 3:
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    o3 = "\\{(.+?)\\}";
                    o3 = api.java.util.regex.Pattern.compile(o3);
                    o3 = ((api.java.util.regex.Pattern) o3).matcher(o1);
                case 6:
                    i4 = ((api.java.util.regex.Matcher) o3).find();
                    if (i4 == 0) { block = 10; continue; }
                case 7:
                    i4 = 1;
                    o4 = ((api.java.util.regex.Matcher) o3).group(i4);
                    i5 = ((api.android.os.BaseBundle) args).containsKey(o4);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o5 = "";
                    ((api.java.util.regex.Matcher) o3).appendReplacement(o2, o5);
                    o4 = ((api.android.os.BaseBundle) args).get(o4);
                    o4 = api.java.lang.String.valueOf(o4);
                    o4 = api.android.net.Uri.encode(o4);
                    ((api.java.lang.StringBuffer) o2).append(o4);
                    block = 6; continue;
                case 9:
                    destination = api.java.lang.IllegalArgumentException.$allocate();
                    navOptions = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) navOptions).$init();
                    navigatorExtras = "Could not find ";
                    ((api.java.lang.StringBuilder) navOptions).append(navigatorExtras);
                    ((api.java.lang.StringBuilder) navOptions).append(o4);
                    navigatorExtras = " in ";
                    ((api.java.lang.StringBuilder) navOptions).append(navigatorExtras);
                    ((api.java.lang.StringBuilder) navOptions).append$2(args);
                    args = " to fill data pattern ";
                    ((api.java.lang.StringBuilder) navOptions).append(args);
                    ((api.java.lang.StringBuilder) navOptions).append(o1);
                    args = ((api.java.lang.StringBuilder) navOptions).$toString();
                    ((api.java.lang.IllegalArgumentException) destination).$init(args);
                    throw (Throwable) destination;
                case 10:
                    ((api.java.util.regex.Matcher) o3).appendTail(o2);
                    args = ((api.java.lang.StringBuffer) o2).$toString();
                    args = api.android.net.Uri.parse(args);
                    ((api.android.content.Intent) o0).setData(args);
                case 11:
                    iA2 = (navigatorExtras instanceof api.androidx.navigation.ActivityNavigator$Extras ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    o1 = navigatorExtras;
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.ActivityNavigator$Extras.class);
                    i1 = ((api.androidx.navigation.ActivityNavigator$Extras) o1).getFlags();
                    ((api.android.content.Intent) o0).addFlags(i1);
                case 13:
                    o1 = ((api.androidx.navigation.ActivityNavigator) self).hostActivity;
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    i1 = 0x10000000;
                    ((api.android.content.Intent) o0).addFlags(i1);
                case 15:
                    if (navOptions == null) { block = 18; continue; }
                case 16:
                    i1 = ((api.androidx.navigation.NavOptions) navOptions).shouldLaunchSingleTop();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    i1 = 0x20000000;
                    ((api.android.content.Intent) o0).addFlags(i1);
                case 18:
                    o1 = ((api.androidx.navigation.ActivityNavigator) self).hostActivity;
                    o2 = "android-support-navigation:ActivityNavigator:current";
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 22; continue; }
                case 19:
                    o1 = ((api.android.app.Activity) o1).getIntent();
                    if (o1 == null) { block = 22; continue; }
                case 20:
                    i1 = ((api.android.content.Intent) o1).getIntExtra(o2, i3);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o4 = "android-support-navigation:ActivityNavigator:source";
                    ((api.android.content.Intent) o0).putExtra$2(o4, i1);
                case 22:
                    i1 = ((api.androidx.navigation.NavDestination) destination).getId();
                    ((api.android.content.Intent) o0).putExtra$2(o2, i1);
                    o1 = ((api.androidx.navigation.ActivityNavigator) self).context;
                    o1 = ((api.android.content.Context) o1).getResources();
                    o2 = "ActivityNavigator";
                    o4 = "animator";
                    if (navOptions == null) { block = 29; continue; }
                case 23:
                    i5 = ((api.androidx.navigation.NavOptions) navOptions).getPopEnterAnim();
                    i6 = ((api.androidx.navigation.NavOptions) navOptions).getPopExitAnim();
                    if (i5 <= 0) { block = 25; continue; }
                case 24:
                    o7 = ((api.android.content.res.Resources) o1).getResourceTypeName(i5);
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o4);
                    if (i7 != 0) { block = 27; continue; }
                case 25:
                    if (i6 <= 0) { block = 28; continue; }
                case 26:
                    o7 = ((api.android.content.res.Resources) o1).getResourceTypeName(i6);
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o4);
                    if (i7 == 0) { block = 28; continue; }
                case 27:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Activity destinations do not support Animator resource. Ignoring popEnter resource ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o5 = ((api.android.content.res.Resources) o1).getResourceName(i5);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = " and popExit resource ";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.android.content.res.Resources) o1).getResourceName(i6);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = " when launching ";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append$2(destination);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, o5);
                    block = 29; continue;
                case 28:
                    o7 = "android-support-navigation:ActivityNavigator:popEnterAnim";
                    ((api.android.content.Intent) o0).putExtra$2(o7, i5);
                    o5 = "android-support-navigation:ActivityNavigator:popExitAnim";
                    ((api.android.content.Intent) o0).putExtra$2(o5, i6);
                case 29:
                    if (iA2 == 0) { block = 33; continue; }
                case 30:
                    navigatorExtras = bridge.Runtime.cast(navigatorExtras, api.androidx.navigation.ActivityNavigator$Extras.class);
                    args = ((api.androidx.navigation.ActivityNavigator$Extras) navigatorExtras).getActivityOptions();
                    if (args == null) { block = 32; continue; }
                case 31:
                    navigatorExtras = ((api.androidx.navigation.ActivityNavigator) self).context;
                    args = ((api.androidx.core.app.ActivityOptionsCompat) args).toBundle();
                    api.androidx.core.content.ContextCompat.startActivity(navigatorExtras, o0, args);
                    block = 34; continue;
                case 32:
                    args = ((api.androidx.navigation.ActivityNavigator) self).context;
                    ((api.android.content.Context) args).startActivity(o0);
                    block = 34; continue;
                case 33:
                    args = ((api.androidx.navigation.ActivityNavigator) self).context;
                    ((api.android.content.Context) args).startActivity(o0);
                case 34:
                    if (navOptions == null) { block = 44; continue; }
                case 35:
                    args = ((api.androidx.navigation.ActivityNavigator) self).hostActivity;
                    if (args == null) { block = 44; continue; }
                case 36:
                    iA2 = ((api.androidx.navigation.NavOptions) navOptions).getEnterAnim();
                    iA3 = ((api.androidx.navigation.NavOptions) navOptions).getExitAnim();
                    if (iA2 <= 0) { block = 38; continue; }
                case 37:
                    navigatorExtras = ((api.android.content.res.Resources) o1).getResourceTypeName(iA2);
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(navigatorExtras, o4);
                    if (iA4 != 0) { block = 40; continue; }
                case 38:
                    if (iA3 <= 0) { block = 41; continue; }
                case 39:
                    navigatorExtras = ((api.android.content.res.Resources) o1).getResourceTypeName(iA3);
                    iA4 = api.kotlin.jvm.internal.Intrinsics.a(navigatorExtras, o4);
                    if (iA4 == 0) { block = 41; continue; }
                case 40:
                    navigatorExtras = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) navigatorExtras).$init();
                    o0 = "Activity destinations do not support Animator resource. Ignoring enter resource ";
                    ((api.java.lang.StringBuilder) navigatorExtras).append(o0);
                    args = ((api.android.content.res.Resources) o1).getResourceName(iA2);
                    ((api.java.lang.StringBuilder) navigatorExtras).append(args);
                    args = " and exit resource ";
                    ((api.java.lang.StringBuilder) navigatorExtras).append(args);
                    args = ((api.android.content.res.Resources) o1).getResourceName(iA3);
                    ((api.java.lang.StringBuilder) navigatorExtras).append(args);
                    args = "when launching ";
                    ((api.java.lang.StringBuilder) navigatorExtras).append(args);
                    ((api.java.lang.StringBuilder) navigatorExtras).append$2(destination);
                    destination = ((api.java.lang.StringBuilder) navigatorExtras).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, destination);
                    block = 44; continue;
                case 41:
                    if (iA2 >= 0) { block = 43; continue; }
                case 42:
                    if (iA3 < 0) { block = 44; continue; }
                case 43:
                    iA1 = api.H6.l.c(iA2, i3);
                    iA2 = api.H6.l.c(iA3, i3);
                    navOptions = ((api.androidx.navigation.ActivityNavigator) self).hostActivity;
                    ((api.android.app.Activity) navOptions).overridePendingTransition(iA1, iA2);
                case 44:
                    iA1 = 0;
                    destination = null;
                    return destination;
                case 45:
                    args = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) args).$init();
                    navOptions = "Destination ";
                    ((api.java.lang.StringBuilder) args).append(navOptions);
                    iA1 = ((api.androidx.navigation.NavDestination) destination).getId();
                    ((api.java.lang.StringBuilder) args).append(iA1);
                    destination = " does not have an Intent set.";
                    ((api.java.lang.StringBuilder) args).append(destination);
                    destination = ((api.java.lang.StringBuilder) args).$toString();
                    args = api.java.lang.IllegalStateException.$allocate();
                    destination = ((api.java.lang.Object) destination).$toString();
                    ((api.java.lang.IllegalStateException) args).$init(destination);
                    throw (Throwable) args;
            }
        }
    }

    /** navigate(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Landroidx/navigation/NavDestination; */
    public static Object navigate$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.ActivityNavigator$Destination.class);
        arg1 = ((api.androidx.navigation.ActivityNavigator) self).navigate(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** popBackStack()Z */
    public static int popBackStack(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator) self).hostActivity;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) o0).finish();
                    i0 = 1;
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }
}
