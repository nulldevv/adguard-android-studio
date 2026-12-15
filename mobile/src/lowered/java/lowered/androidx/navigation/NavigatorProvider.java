package lowered.androidx.navigation;

/** NavigatorProvider.kt (androidx.navigation.NavigatorProvider) */
public final class NavigatorProvider {
    /** Landroidx/navigation/NavigatorProvider$Companion; */
    public static Object Companion;
    /** Ljava/util/Map; */
    public static Object annotationNames;
    /** Ljava/util/Map; */
    public Object _navigators;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavigatorProvider$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavigatorProvider$Companion) o0).$init(o1);
        api.androidx.navigation.NavigatorProvider.Companion = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        api.androidx.navigation.NavigatorProvider.annotationNames = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.navigation.NavigatorProvider) self)._navigators = o0;
        return;
    }

    /** access$getAnnotationNames$cp()Ljava/util/Map; */
    public static Object access$getAnnotationNames$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavigatorProvider.annotationNames;
        return o0;
    }

    /** getNameForNavigator$navigation_common_release(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object getNameForNavigator$navigation_common_release(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavigatorProvider.Companion;
        arg1 = ((api.androidx.navigation.NavigatorProvider$Companion) o0).getNameForNavigator(arg1);
        return arg1;
    }

    /** addNavigator(Landroidx/navigation/Navigator;)Landroidx/navigation/Navigator; */
    public static Object addNavigator(Object self, Object navigator) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.g(navigator, o0);
        o0 = api.androidx.navigation.NavigatorProvider.Companion;
        o1 = ((api.java.lang.Object) navigator).$getClass();
        o0 = ((api.androidx.navigation.NavigatorProvider$Companion) o0).getNameForNavigator(o1);
        navigator = ((api.androidx.navigation.NavigatorProvider) self).addNavigator(o0, navigator);
        return navigator;
    }

    /** addNavigator(Ljava/lang/String;Landroidx/navigation/Navigator;)Landroidx/navigation/Navigator; */
    public static Object addNavigator2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "navigator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.androidx.navigation.NavigatorProvider.Companion;
                    i0 = ((api.androidx.navigation.NavigatorProvider$Companion) o0).validateName(arg1);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavigatorProvider) self)._navigators;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.Navigator.class);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i3 = ((api.androidx.navigation.Navigator) o0).isAttached();
                    if (i3 != i2) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    i1 = i1 ^ i2;
                    o3 = "Navigator ";
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    i0 = ((api.androidx.navigation.Navigator) arg2).isAttached();
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.navigation.NavigatorProvider) self)._navigators;
                    arg1 = ((api.java.util.Map) o0).put(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.Navigator.class);
                    return arg1;
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " is already attached to another NavController";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " is replacing an already attached ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "navigator name cannot be an empty string";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getNavigator(Ljava/lang/Class;)Landroidx/navigation/Navigator; */
    public static Object getNavigator(Object self, Object navigatorClass) throws Throwable {
        Object o0 = null;
        o0 = "navigatorClass";
        api.kotlin.jvm.internal.Intrinsics.g(navigatorClass, o0);
        o0 = api.androidx.navigation.NavigatorProvider.Companion;
        navigatorClass = ((api.androidx.navigation.NavigatorProvider$Companion) o0).getNameForNavigator(navigatorClass);
        navigatorClass = ((api.androidx.navigation.NavigatorProvider) self).getNavigator2(navigatorClass);
        return navigatorClass;
    }

    /** getNavigator(Ljava/lang/String;)Landroidx/navigation/Navigator; */
    public static Object getNavigator2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.androidx.navigation.NavigatorProvider.Companion;
                    i0 = ((api.androidx.navigation.NavigatorProvider$Companion) o0).validateName(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavigatorProvider) self)._navigators;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.Navigator.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not find Navigator with name \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\". You must call NavController.addNavigator() for each navigation type.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "navigator name cannot be an empty string";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getNavigators()Ljava/util/Map; */
    public static Object getNavigators(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavigatorProvider) self)._navigators;
        o0 = api.f7.L.u(o0);
        return o0;
    }
}
