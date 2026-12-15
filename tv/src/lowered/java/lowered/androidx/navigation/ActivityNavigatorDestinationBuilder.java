package lowered.androidx.navigation;

/** ActivityNavigatorDestinationBuilder.kt (androidx.navigation.ActivityNavigatorDestinationBuilder) */
public final class ActivityNavigatorDestinationBuilder {
    public String action;
    /** Lkotlin/reflect/KClass; */
    public Object activityClass;
    /** Landroid/content/Context; */
    public Object context;
    /** Landroid/net/Uri; */
    public Object data;
    public String dataPattern;
    public String targetPackage;

    /** <init>(Landroidx/navigation/ActivityNavigator;I)V */
    public static void initialize(Object self, Object navigator, int id) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.f(navigator, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, id);
        navigator = ((api.androidx.navigation.ActivityNavigator) navigator).getContext();
        ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).context = navigator;
        return;
    }

    /** <init>(Landroidx/navigation/ActivityNavigator;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object navigator, Object route) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.f(navigator, o0);
        o0 = "route";
        api.kotlin.jvm.internal.Intrinsics.f(route, o0);
        ((api.androidx.navigation.NavDestinationBuilder) self).$init(navigator, route);
        navigator = ((api.androidx.navigation.ActivityNavigator) navigator).getContext();
        ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).context = navigator;
        return;
    }

    /** build()Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDestinationBuilder) self).build2();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.ActivityNavigator$Destination.class);
                    o1 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).targetPackage;
                    ((api.androidx.navigation.ActivityNavigator$Destination) o0).setTargetPackage(o1);
                    o1 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).activityClass;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.android.content.ComponentName.$allocate();
                    o3 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).context;
                    o1 = api.A6.JvmClassMapping.b(o1);
                    ((api.android.content.ComponentName) o2).$init$2(o3, o1);
                    ((api.androidx.navigation.ActivityNavigator$Destination) o0).setComponentName(o2);
                case 2:
                    o1 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).action;
                    ((api.androidx.navigation.ActivityNavigator$Destination) o0).setAction(o1);
                    o1 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).data;
                    ((api.androidx.navigation.ActivityNavigator$Destination) o0).setData(o1);
                    o1 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).dataPattern;
                    ((api.androidx.navigation.ActivityNavigator$Destination) o0).setDataPattern(o1);
                    return o0;
            }
        }
    }

    /** build()Landroidx/navigation/NavDestination; */
    public static Object build$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).build();
        return o0;
    }

    /** getAction()Ljava/lang/String; */
    public static Object getAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).action;
        return o0;
    }

    /** getActivityClass()Lkotlin/reflect/KClass; */
    public static Object getActivityClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).activityClass;
        return o0;
    }

    /** getData()Landroid/net/Uri; */
    public static Object getData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).data;
        return o0;
    }

    /** getDataPattern()Ljava/lang/String; */
    public static Object getDataPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).dataPattern;
        return o0;
    }

    /** getTargetPackage()Ljava/lang/String; */
    public static Object getTargetPackage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).targetPackage;
        return o0;
    }

    /** setAction(Ljava/lang/String;)V */
    public static void setAction(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).action = arg1;
        return;
    }

    /** setActivityClass(Lkotlin/reflect/KClass;)V */
    public static void setActivityClass(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).activityClass = arg1;
        return;
    }

    /** setData(Landroid/net/Uri;)V */
    public static void setData(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).data = arg1;
        return;
    }

    /** setDataPattern(Ljava/lang/String;)V */
    public static void setDataPattern(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).dataPattern = arg1;
        return;
    }

    /** setTargetPackage(Ljava/lang/String;)V */
    public static void setTargetPackage(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.ActivityNavigatorDestinationBuilder) self).targetPackage = arg1;
        return;
    }
}
