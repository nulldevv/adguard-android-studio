package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.EdgeToEdgeUtils */
public final class EdgeToEdgeUtils {
    public static final int EDGE_TO_EDGE_BAR_ALPHA = 128;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** applyEdgeToEdge(Landroid/view/Window;Z)V */
    public static void applyEdgeToEdge(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.internal.EdgeToEdgeUtils.applyEdgeToEdge(arg1, arg2, o0, o0);
        return;
    }

    /** applyEdgeToEdge(Landroid/view/Window;ZLjava/lang/Integer;Ljava/lang/Integer;)V */
    public static void applyEdgeToEdge$2(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    i2 = ((api.java.lang.Integer) arg3).intValue();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i2 = i0;
                    block = 5; continue;
                case 4:
                    i2 = i1;
                case 5:
                    if (arg4 == null) { block = 7; continue; }
                case 6:
                    i3 = ((api.java.lang.Integer) arg4).intValue();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    i0 = i1;
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    if (i0 == 0) { block = 14; continue; }
                case 10:
                    o1 = ((api.android.view.Window) arg1).getContext();
                    i3 = 0x1010031;
                    i4 = -16777216;
                    i1 = api.com.google.android.material.color.MaterialColors.getColor(o1, i3, i4);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    arg3 = api.java.lang.Integer.valueOf(i1);
                case 12:
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg4 = api.java.lang.Integer.valueOf(i1);
                case 14:
                    i0 = arg2 ^ 1;
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(arg1, i0);
                    o0 = ((api.android.view.Window) arg1).getContext();
                    i0 = api.com.google.android.material.internal.EdgeToEdgeUtils.getStatusBarColor(o0, arg2);
                    o1 = ((api.android.view.Window) arg1).getContext();
                    arg2 = api.com.google.android.material.internal.EdgeToEdgeUtils.getNavigationBarColor(o1, arg2);
                    ((api.android.view.Window) arg1).setStatusBarColor(i0);
                    ((api.android.view.Window) arg1).setNavigationBarColor(arg2);
                    iA2 = ((api.java.lang.Integer) arg3).intValue();
                    iA2 = api.com.google.android.material.color.MaterialColors.isColorLight(iA2);
                    iA2 = api.com.google.android.material.internal.EdgeToEdgeUtils.isUsingLightSystemBar(i0, iA2);
                    api.com.google.android.material.internal.EdgeToEdgeUtils.setLightStatusBar(arg1, iA2);
                    iA2 = ((api.java.lang.Integer) arg4).intValue();
                    iA2 = api.com.google.android.material.color.MaterialColors.isColorLight(iA2);
                    arg2 = api.com.google.android.material.internal.EdgeToEdgeUtils.isUsingLightSystemBar(arg2, iA2);
                    api.com.google.android.material.internal.EdgeToEdgeUtils.setLightNavigationBar(arg1, arg2);
                    return;
            }
        }
    }

    /** getNavigationBarColor(Landroid/content/Context;Z)I */
    public static int getNavigationBarColor(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    arg2 = 0x1010452;
                    i0 = -16777216;
                    iA0 = api.com.google.android.material.color.MaterialColors.getColor(arg1, arg2, i0);
                    return iA0;
            }
        }
    }

    /** getStatusBarColor(Landroid/content/Context;Z)I */
    public static int getStatusBarColor(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    arg2 = 0x1010451;
                    i0 = -16777216;
                    iA0 = api.com.google.android.material.color.MaterialColors.getColor(arg1, arg2, i0);
                    return iA0;
            }
        }
    }

    /** isUsingLightSystemBar(IZ)Z */
    public static int isUsingLightSystemBar(int arg1, int arg2) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.color.MaterialColors.isColorLight(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    if (arg1 != 0) { block = 4; continue; }
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    block = 6; continue;
                case 5:
                    arg1 = 1;
                case 6:
                    return arg1;
            }
        }
    }

    /** setLightNavigationBar(Landroid/view/Window;Z)V */
    public static void setLightNavigationBar(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.Window) arg1).getDecorView();
        arg1 = api.androidx.core.view.WindowCompat.getInsetsController(arg1, o0);
        ((api.androidx.core.view.WindowInsetsControllerCompat) arg1).setAppearanceLightNavigationBars(arg2);
        return;
    }

    /** setLightStatusBar(Landroid/view/Window;Z)V */
    public static void setLightStatusBar(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.Window) arg1).getDecorView();
        arg1 = api.androidx.core.view.WindowCompat.getInsetsController(arg1, o0);
        ((api.androidx.core.view.WindowInsetsControllerCompat) arg1).setAppearanceLightStatusBars(arg2);
        return;
    }
}
