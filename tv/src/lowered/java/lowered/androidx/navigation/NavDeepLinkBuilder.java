package lowered.androidx.navigation;

/** NavDeepLinkBuilder.kt (androidx.navigation.NavDeepLinkBuilder) */
public final class NavDeepLinkBuilder {
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/util/List; */
    public Object destinations;
    /** Landroid/os/Bundle; */
    public Object globalArgs;
    /** Landroidx/navigation/NavGraph; */
    public Object graph;
    /** Landroid/content/Intent; */
    public Object intent;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).context = context;
                    i0 = (context instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = ((api.java.lang.Object) context).$getClass();
                    ((api.android.content.Intent) o0).$init(context, o1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.android.content.Context) context).getPackageManager();
                    context = ((api.android.content.Context) context).getPackageName();
                    o0 = ((api.android.content.pm.PackageManager) o0).getLaunchIntentForPackage(context);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                case 4:
                    iA1 = 0x10008000;
                    ((api.android.content.Intent) o0).addFlags(iA1);
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).intent = o0;
                    context = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) context).$init();
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations = context;
                    return;
            }
        }
    }

    /** <init>(Landroidx/navigation/NavController;)V */
    public static void initialize$2(Object self, Object navController) throws Throwable {
        Object o0 = null;
        o0 = "navController";
        api.kotlin.jvm.internal.Intrinsics.f(navController, o0);
        o0 = ((api.androidx.navigation.NavController) navController).getContext();
        ((api.androidx.navigation.NavDeepLinkBuilder) self).$init$2(o0);
        navController = ((api.androidx.navigation.NavController) navController).getGraph();
        ((api.androidx.navigation.NavDeepLinkBuilder) self).graph = navController;
        return;
    }

    /** addDestination$default(Landroidx/navigation/NavDeepLinkBuilder;ILandroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object addDestination$default(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.androidx.navigation.NavDeepLinkBuilder) arg1).addDestination(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** addDestination$default(Landroidx/navigation/NavDeepLinkBuilder;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object addDestination$default$2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.androidx.navigation.NavDeepLinkBuilder) arg1).addDestination(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** fillInIntent()V */
    public static void fillInIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    o2 = ((api.java.util.List) o2).iterator();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination.class);
                    i5 = ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o4).getDestinationId();
                    o4 = ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o4).getArguments();
                    o6 = ((api.androidx.navigation.NavDeepLinkBuilder) self).findDestination(i5);
                    if (o6 == null) { block = 7; continue; }
                case 3:
                    o3 = ((api.androidx.navigation.NavDestination) o6).buildDeepLinkIds(o3);
                    i5 = java.lang.reflect.Array.getLength(o3);
                    i7 = 0;
                    o7 = null;
                case 4:
                    if (i7 >= i5) { block = 6; continue; }
                case 5:
                    i8 = ((int[]) o3)[i7];
                    o8 = api.java.lang.Integer.valueOf(i8);
                    ((api.java.util.List) o0).add(o8);
                    ((api.java.util.ArrayList) o1).add(o4);
                    i7 = i7 + 1;
                    block = 4; continue;
                case 6:
                    o3 = o6;
                    block = 1; continue;
                case 7:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o1 = ((api.androidx.navigation.NavDeepLinkBuilder) self).context;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(o1, i5);
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Navigation destination ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " cannot be found in the navigation graph ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 8:
                    o0 = api.n6.q.Y0(o0);
                    o2 = ((api.androidx.navigation.NavDeepLinkBuilder) self).intent;
                    o3 = "android-support-nav:controller:deepLinkIds";
                    ((api.android.content.Intent) o2).putExtra$4(o3, o0);
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).intent;
                    o2 = "android-support-nav:controller:deepLinkArgs";
                    ((api.android.content.Intent) o0).putParcelableArrayListExtra(o2, o1);
                    return;
            }
        }
    }

    /** findDestination(I)Landroidx/navigation/NavDestination; */
    public static Object findDestination(Object self, int destId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.ArrayDeque.$allocate();
                    ((api.n6.ArrayDeque) o0).$init();
                    o1 = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    ((api.n6.ArrayDeque) o0).add(o1);
                case 1:
                    i1 = ((api.n6.ArrayDeque) o0).isEmpty();
                    if (i1 != 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.n6.ArrayDeque) o0).removeFirst();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavDestination.class);
                    i2 = ((api.androidx.navigation.NavDestination) o1).getId();
                    if (i2 != destId) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i2 = (o1 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavGraph.class);
                    o1 = ((api.androidx.navigation.NavGraph) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavDestination.class);
                    ((api.n6.ArrayDeque) o0).add(o2);
                    block = 6; continue;
                case 8:
                    destId = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** setDestination$default(Landroidx/navigation/NavDeepLinkBuilder;ILandroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setDestination$default(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.androidx.navigation.NavDeepLinkBuilder) arg1).setDestination(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** setDestination$default(Landroidx/navigation/NavDeepLinkBuilder;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setDestination$default$2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.androidx.navigation.NavDeepLinkBuilder) arg1).setDestination(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** verifyAllDestinations()V */
    public static void verifyAllDestinations(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination.class);
                    i1 = ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o1).getDestinationId();
                    o2 = ((api.androidx.navigation.NavDeepLinkBuilder) self).findDestination(i1);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o2 = ((api.androidx.navigation.NavDeepLinkBuilder) self).context;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(o2, i1);
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Navigation destination ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " cannot be found in the navigation graph ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 5:
                    return;
            }
        }
    }

    /** addDestination(I)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object addDestination(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        oA1 = api.androidx.navigation.NavDeepLinkBuilder.addDestination$default(self, arg1, o0, i1, o0);
        return oA1;
    }

    /** addDestination(ILandroid/os/Bundle;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object addDestination2(Object self, int destId, Object args) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    o1 = api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination.$allocate();
                    ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o1).$init(destId, args);
                    ((api.java.util.List) o0).add(o1);
                    oA1 = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).verifyAllDestinations();
                case 2:
                    return self;
            }
        }
    }

    /** addDestination(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object addDestination$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        arg1 = api.androidx.navigation.NavDeepLinkBuilder.addDestination$default(self, arg1, o0, i1, o0);
        return arg1;
    }

    /** addDestination(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object addDestination3(Object self, Object route, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.f(route, o0);
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    o1 = api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination.$allocate();
                    o2 = api.androidx.navigation.NavDestination.Companion;
                    route = ((api.androidx.navigation.NavDestination$Companion) o2).createRoute(route);
                    iA1 = ((api.java.lang.String) route).$hashCode();
                    ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o1).$init(iA1, args);
                    ((api.java.util.List) o0).add(o1);
                    route = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    if (route == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).verifyAllDestinations();
                case 2:
                    return self;
            }
        }
    }

    /** createPendingIntent()Landroid/app/PendingIntent; */
    public static Object createPendingIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).globalArgs;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o2 = ((api.android.os.BaseBundle) o0).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                    i3 = i1;
                case 2:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o4 = ((api.android.os.BaseBundle) o0).get(o4);
                    i3 = i3 * 31;
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    i4 = ((api.java.lang.Object) o4).$hashCode();
                    block = 6; continue;
                case 5:
                    i4 = i1;
                case 6:
                    i3 = i3 + i4;
                    block = 2; continue;
                case 7:
                    i3 = i1;
                case 8:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    o0 = ((api.java.util.List) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination.class);
                    i4 = ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o2).getDestinationId();
                    i3 = i3 * 31;
                    i3 = i3 + i4;
                    o2 = ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o2).getArguments();
                    if (o2 == null) { block = 9; continue; }
                case 11:
                    o4 = ((api.android.os.BaseBundle) o2).keySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 12:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 9; continue; }
                case 13:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = ((api.android.os.BaseBundle) o2).get(o5);
                    i3 = i3 * 31;
                    if (o5 == null) { block = 15; continue; }
                case 14:
                    i5 = ((api.java.lang.Object) o5).$hashCode();
                    block = 16; continue;
                case 15:
                    i5 = i1;
                case 16:
                    i3 = i3 + i5;
                    block = 12; continue;
                case 17:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).createTaskStackBuilder();
                    i1 = 0xc000000;
                    o0 = ((api.androidx.core.app.TaskStackBuilder) o0).getPendingIntent(i3, i1);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    return o0;
            }
        }
    }

    /** createTaskStackBuilder()Landroidx/core/app/TaskStackBuilder; */
    public static Object createTaskStackBuilder(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).fillInIntent();
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).context;
                    o0 = api.androidx.core.app.TaskStackBuilder.create(o0);
                    o1 = api.android.content.Intent.$allocate();
                    o2 = ((api.androidx.navigation.NavDeepLinkBuilder) self).intent;
                    ((api.android.content.Intent) o1).$init$2(o2);
                    o0 = ((api.androidx.core.app.TaskStackBuilder) o0).addNextIntentWithParentStack(o1);
                    o1 = "create(context)\n        \u2026rentStack(Intent(intent))";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = ((api.androidx.core.app.TaskStackBuilder) o0).getIntentCount();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    o3 = ((api.androidx.core.app.TaskStackBuilder) o0).editIntentAt(i2);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o4 = "android-support-nav:controller:deepLinkIntent";
                    o5 = ((api.androidx.navigation.NavDeepLinkBuilder) self).intent;
                    ((api.android.content.Intent) o3).putExtra$5(o4, o5);
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return o0;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You must call setDestination() or addDestination() before constructing the deep link";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "You must call setGraph() before constructing the deep link";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setArguments(Landroid/os/Bundle;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setArguments(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.navigation.NavDeepLinkBuilder) self).globalArgs = args;
        o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).intent;
        o1 = "android-support-nav:controller:deepLinkExtras";
        ((api.android.content.Intent) o0).putExtra$2(o1, args);
        return self;
    }

    /** setComponentName(Landroid/content/ComponentName;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setComponentName(Object self, Object componentName) throws Throwable {
        Object o0 = null;
        o0 = "componentName";
        api.kotlin.jvm.internal.Intrinsics.f(componentName, o0);
        o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).intent;
        ((api.android.content.Intent) o0).setComponent(componentName);
        return self;
    }

    /** setComponentName(Ljava/lang/Class;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setComponentName2(Object self, Object activityClass) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "activityClass";
        api.kotlin.jvm.internal.Intrinsics.f(activityClass, o0);
        o0 = api.android.content.ComponentName.$allocate();
        o1 = ((api.androidx.navigation.NavDeepLinkBuilder) self).context;
        ((api.android.content.ComponentName) o0).$init$2(o1, activityClass);
        activityClass = ((api.androidx.navigation.NavDeepLinkBuilder) self).setComponentName(o0);
        return activityClass;
    }

    /** setDestination(I)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setDestination(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        oA1 = api.androidx.navigation.NavDeepLinkBuilder.setDestination$default(self, arg1, o0, i1, o0);
        return oA1;
    }

    /** setDestination(ILandroid/os/Bundle;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setDestination2(Object self, int destId, Object args) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    o1 = api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination.$allocate();
                    ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o1).$init(destId, args);
                    ((api.java.util.List) o0).add(o1);
                    oA1 = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).verifyAllDestinations();
                case 2:
                    return self;
            }
        }
    }

    /** setDestination(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setDestination$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "destRoute";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        arg1 = api.androidx.navigation.NavDeepLinkBuilder.setDestination$default(self, arg1, o0, i1, o0);
        return arg1;
    }

    /** setDestination(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setDestination3(Object self, Object destRoute, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "destRoute";
                    api.kotlin.jvm.internal.Intrinsics.f(destRoute, o0);
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.androidx.navigation.NavDeepLinkBuilder) self).destinations;
                    o1 = api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination.$allocate();
                    o2 = api.androidx.navigation.NavDestination.Companion;
                    destRoute = ((api.androidx.navigation.NavDestination$Companion) o2).createRoute(destRoute);
                    iA1 = ((api.java.lang.String) destRoute).$hashCode();
                    ((api.androidx.navigation.NavDeepLinkBuilder$DeepLinkDestination) o1).$init(iA1, args);
                    ((api.java.util.List) o0).add(o1);
                    destRoute = ((api.androidx.navigation.NavDeepLinkBuilder) self).graph;
                    if (destRoute == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavDeepLinkBuilder) self).verifyAllDestinations();
                case 2:
                    return self;
            }
        }
    }

    /** setGraph(I)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setGraph(Object self, int navGraphId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.androidx.navigation.NavInflater.$allocate();
        o1 = ((api.androidx.navigation.NavDeepLinkBuilder) self).context;
        o2 = api.androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider.$allocate();
        ((api.androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider) o2).$init();
        ((api.androidx.navigation.NavInflater) o0).$init(o1, o2);
        oA1 = ((api.androidx.navigation.NavInflater) o0).inflate(navGraphId);
        oA1 = ((api.androidx.navigation.NavDeepLinkBuilder) self).setGraph(oA1);
        return oA1;
    }

    /** setGraph(Landroidx/navigation/NavGraph;)Landroidx/navigation/NavDeepLinkBuilder; */
    public static Object setGraph2(Object self, Object navGraph) throws Throwable {
        Object o0 = null;
        o0 = "navGraph";
        api.kotlin.jvm.internal.Intrinsics.f(navGraph, o0);
        ((api.androidx.navigation.NavDeepLinkBuilder) self).graph = navGraph;
        ((api.androidx.navigation.NavDeepLinkBuilder) self).verifyAllDestinations();
        return self;
    }
}
