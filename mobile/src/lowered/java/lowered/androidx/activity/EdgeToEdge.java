package lowered.androidx.activity;

/** EdgeToEdge.kt (androidx.activity.EdgeToEdge) */
public final class EdgeToEdge {
    public static int DefaultDarkScrim;
    public static int DefaultLightScrim;
    /** Landroidx/activity/EdgeToEdgeImpl; */
    public static Object Impl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 230;
        i1 = 255;
        i0 = api.android.graphics.Color.argb(i0, i1, i1, i1);
        api.androidx.activity.EdgeToEdge.DefaultLightScrim = i0;
        i0 = 128;
        i1 = 27;
        i0 = api.android.graphics.Color.argb(i0, i1, i1, i1);
        api.androidx.activity.EdgeToEdge.DefaultDarkScrim = i0;
        return;
    }

    /** enable(Landroidx/activity/ComponentActivity;)V */
    public static void enable(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 3;
        api.androidx.activity.EdgeToEdge.enable$default(arg1, o0, o0, i1, o0);
        return;
    }

    /** enable(Landroidx/activity/ComponentActivity;Landroidx/activity/SystemBarStyle;)V */
    public static void enable$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "statusBarStyle";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        api.androidx.activity.EdgeToEdge.enable$default(arg1, arg2, o0, i1, o0);
        return;
    }

    /** enable(Landroidx/activity/ComponentActivity;Landroidx/activity/SystemBarStyle;Landroidx/activity/SystemBarStyle;)V */
    public static void enableEdgeToEdge(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "statusBarStyle";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "navigationBarStyle";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.android.app.Activity) arg1).getWindow();
                    o5 = ((api.android.view.Window) o0).getDecorView();
                    o0 = "window.decorView";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    o0 = ((api.androidx.activity.SystemBarStyle) arg2).getDetectDarkMode();
                    o1 = ((api.android.view.View) o5).getResources();
                    o2 = "view.resources";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i6 = ((api.java.lang.Boolean) o0).booleanValue();
                    o0 = ((api.androidx.activity.SystemBarStyle) arg3).getDetectDarkMode();
                    o1 = ((api.android.view.View) o5).getResources();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i7 = ((api.java.lang.Boolean) o0).booleanValue();
                    o0 = api.androidx.activity.EdgeToEdge.Impl;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 2:
                    o0 = api.androidx.activity.EdgeToEdgeApi29.$allocate();
                    ((api.androidx.activity.EdgeToEdgeApi29) o0).$init();
                case 3:
                    o1 = o0;
                    block = 5; continue;
                case 4:
                    o0 = api.androidx.activity.EdgeToEdgeApi26.$allocate();
                    ((api.androidx.activity.EdgeToEdgeApi26) o0).$init();
                    block = 3; continue;
                case 5:
                    o4 = ((api.android.app.Activity) arg1).getWindow();
                    arg1 = "window";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, arg1);
                    o2 = arg2;
                    o3 = arg3;
                    ((api.androidx.activity.EdgeToEdgeImpl) o1).setUp(o2, o3, o4, o5, i6, i7);
                    return;
            }
        }
    }

    /** enable$default(Landroidx/activity/ComponentActivity;Landroidx/activity/SystemBarStyle;Landroidx/activity/SystemBarStyle;ILjava/lang/Object;)V */
    public static void enable$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.activity.SystemBarStyle.Companion;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    arg2 = api.androidx.activity.SystemBarStyle$Companion.auto$default(o0, i1, i2, o3, i4, o5);
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.activity.SystemBarStyle.Companion;
                    i1 = api.androidx.activity.EdgeToEdge.DefaultLightScrim;
                    i2 = api.androidx.activity.EdgeToEdge.DefaultDarkScrim;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    arg3 = api.androidx.activity.SystemBarStyle$Companion.auto$default(o0, i1, i2, o3, i4, o5);
                case 4:
                    api.androidx.activity.EdgeToEdge.enableEdgeToEdge(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** getDefaultDarkScrim()I */
    public static int getDefaultDarkScrim() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.activity.EdgeToEdge.DefaultDarkScrim;
        return i0;
    }

    /** getDefaultDarkScrim$annotations()V */
    public static void getDefaultDarkScrim$annotations() throws Throwable {
        return;
    }

    /** getDefaultLightScrim()I */
    public static int getDefaultLightScrim() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.activity.EdgeToEdge.DefaultLightScrim;
        return i0;
    }

    /** getDefaultLightScrim$annotations()V */
    public static void getDefaultLightScrim$annotations() throws Throwable {
        return;
    }
}
