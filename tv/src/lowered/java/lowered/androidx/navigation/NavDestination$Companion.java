package lowered.androidx.navigation;

/** androidx.navigation.NavDestination$Companion */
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
    public static Object createRoute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "android-app://androidx.navigation/";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    arg1 = "";
                case 3:
                    return arg1;
            }
        }
    }

    /** getDisplayName(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object getDisplayName(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = 0xffffff;
                    if (arg2 > i0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.String.valueOf$2(arg2);
                    block = 6; continue;
                case 2:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.content.res.Resources) arg1).getResourceName(arg2);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.String.valueOf$2(arg2);
                case 5:
                    oA2 = "try {\n                co\u2026.toString()\n            }";
                    api.kotlin.jvm.internal.p.e(arg1, oA2);
                case 6:
                    return arg1;
            }
        }
    }

    /** getHierarchy(Landroidx/navigation/NavDestination;)LU7/h; */
    public static Object getHierarchy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.androidx.navigation.NavDestination$Companion$hierarchy$1.INSTANCE;
        arg1 = api.U7.k.i(arg1, o0);
        return arg1;
    }

    /** parseClassFromName(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object parseClassFromName(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "expectedClassType";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg2).charAt(i0);
                    i1 = 46;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = arg2;
                case 3:
                    o1 = api.androidx.navigation.NavDestination.access$getClasses$cp();
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    if (o1 != null) { block = 7; continue; }
                case 4:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getClassLoader();
                        i1 = 1;
                        o1 = api.java.lang.Class.forName(o0, i1, arg1);
                        arg1 = api.androidx.navigation.NavDestination.access$getClasses$cp();
                        ((api.java.util.Map) arg1).put(arg2, o1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
                case 7:
                    api.kotlin.jvm.internal.p.c(o1);
                    iA1 = ((api.java.lang.Class) arg3).isAssignableFrom(o1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = " must be a subclass of ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** parseClassFromNameInternal(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object parseClassFromNameInternal(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "expectedClassType";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        arg1 = api.androidx.navigation.NavDestination.parseClassFromName(arg1, arg2, arg3);
        return arg1;
    }
}
