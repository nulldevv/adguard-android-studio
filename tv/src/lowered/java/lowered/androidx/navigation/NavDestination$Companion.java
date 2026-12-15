package lowered.androidx.navigation;

/** NavDestination.kt (androidx.navigation.NavDestination$Companion) */
public final class NavDestination$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDestination$Companion) self).$init();
        return;
    }

    /** getHierarchy$annotations(Landroidx/navigation/NavDestination;)V */
    public static void getHierarchy$annotations(Object arg1) throws Throwable {
        return;
    }

    /** createRoute(Ljava/lang/String;)Ljava/lang/String; */
    public static Object createRoute(Object self, Object route) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (route == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "android-app://androidx.navigation/";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(route);
                    route = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    route = "";
                case 3:
                    return route;
            }
        }
    }

    /** getDisplayName(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object getDisplayName(Object self, Object context, int id) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    i0 = 0xffffff;
                    if (id > i0) { block = 2; continue; }
                case 1:
                    context = api.java.lang.String.valueOf$2(id);
                    block = 6; continue;
                case 2:
                    try {
                        context = ((api.android.content.Context) context).getResources();
                        context = ((api.android.content.res.Resources) context).getResourceName(id);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    context = api.java.lang.String.valueOf$2(id);
                case 5:
                    oA2 = "try {\n                co\u2026.toString()\n            }";
                    api.kotlin.jvm.internal.Intrinsics.e(context, oA2);
                case 6:
                    return context;
            }
        }
    }

    /** getHierarchy(Landroidx/navigation/NavDestination;)LU7/h; */
    public static Object getHierarchy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.androidx.navigation.NavDestination$Companion$hierarchy$1.INSTANCE;
        arg1 = api.U7.k.i(arg1, o0);
        return arg1;
    }

    /** parseClassFromName(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object parseClassFromName(Object self, Object context, Object name, Object expectedClassType) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    o0 = "expectedClassType";
                    api.kotlin.jvm.internal.Intrinsics.f(expectedClassType, o0);
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) name).charAt(i0);
                    i1 = 46;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.android.content.Context) context).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(name);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = name;
                case 3:
                    o1 = api.androidx.navigation.NavDestination.access$getClasses$cp();
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    if (o1 != null) { block = 7; continue; }
                case 4:
                    try {
                        context = ((api.android.content.Context) context).getClassLoader();
                        i1 = 1;
                        o1 = api.java.lang.Class.forName(o0, i1, context);
                        context = api.androidx.navigation.NavDestination.access$getClasses$cp();
                        ((api.java.util.Map) context).put(name, o1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    context = caughtError;
                    name = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) name).$init$2(context);
                    throw (Throwable) name;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    iA1 = ((api.java.lang.Class) expectedClassType).isAssignableFrom(o1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    context = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) context).$init();
                    ((api.java.lang.StringBuilder) context).append(o0);
                    name = " must be a subclass of ";
                    ((api.java.lang.StringBuilder) context).append(name);
                    ((api.java.lang.StringBuilder) context).append$2(expectedClassType);
                    context = ((api.java.lang.StringBuilder) context).$toString();
                    name = api.java.lang.IllegalArgumentException.$allocate();
                    context = ((api.java.lang.Object) context).$toString();
                    ((api.java.lang.IllegalArgumentException) name).$init(context);
                    throw (Throwable) name;
            }
        }
    }

    /** parseClassFromNameInternal(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object parseClassFromNameInternal(Object self, Object context, Object name, Object expectedClassType) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "expectedClassType";
        api.kotlin.jvm.internal.Intrinsics.f(expectedClassType, o0);
        context = api.androidx.navigation.NavDestination.parseClassFromName(context, name, expectedClassType);
        return context;
    }
}
