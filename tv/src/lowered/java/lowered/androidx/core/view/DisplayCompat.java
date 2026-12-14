package lowered.androidx.core.view;

/** androidx.core.view.DisplayCompat */
public final class DisplayCompat {
    public static final int DISPLAY_SIZE_4K_HEIGHT = 2160;
    public static final int DISPLAY_SIZE_4K_WIDTH = 3840;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getCurrentDisplaySizeFromWorkarounds(Landroid/content/Context;Landroid/view/Display;)Landroid/graphics/Point; */
    public static Object getCurrentDisplaySizeFromWorkarounds(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "vendor.display-size";
                    o0 = api.androidx.core.view.DisplayCompat.parsePhysicalDisplaySizeFromSystemProperties(o0, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    iA0 = api.androidx.core.view.DisplayCompat.isSonyBravia4kTv(arg1);
                    i0 = 0;
                    o0 = null;
                    if (iA0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = api.androidx.core.view.DisplayCompat.isCurrentModeTheLargestMode(arg2);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.android.graphics.Point.$allocate();
                    iA0 = 3840;
                    iA1 = 2160;
                    ((api.android.graphics.Point) o0).$init(iA0, iA1);
                case 5:
                    return o0;
            }
        }
    }

    /** getDisplaySize(Landroid/content/Context;Landroid/view/Display;)Landroid/graphics/Point; */
    public static Object getDisplaySize(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.view.DisplayCompat.getCurrentDisplaySizeFromWorkarounds(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.android.graphics.Point.$allocate();
                    ((api.android.graphics.Point) arg1).$init();
                    ((api.android.view.Display) arg2).getRealSize(arg1);
                    return arg1;
            }
        }
    }

    /** getMode(Landroid/content/Context;Landroid/view/Display;)Landroidx/core/view/DisplayCompat$ModeCompat; */
    public static Object getMode(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.view.DisplayCompat$Api23Impl.getMode(arg1, arg2);
        return arg1;
    }

    /** getSupportedModes(Landroid/content/Context;Landroid/view/Display;)[Landroidx/core/view/DisplayCompat$ModeCompat; */
    public static Object getSupportedModes(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.view.DisplayCompat$Api23Impl.getSupportedModes(arg1, arg2);
        return arg1;
    }

    /** getSystemProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getSystemProperty(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "android.os.SystemProperties";
                        o0 = api.java.lang.Class.forName(o0);
                        o1 = "get";
                        o2 = api.java.lang.String.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o1 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        arg1 = ((api.java.lang.reflect.Method) o1).invoke(o0, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isCurrentModeTheLargestMode(Landroid/view/Display;)Z */
    public static int isCurrentModeTheLargestMode(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.DisplayCompat$Api23Impl.isCurrentModeTheLargestMode(arg1);
        return iA0;
    }

    /** isSonyBravia4kTv(Landroid/content/Context;)Z */
    public static int isSonyBravia4kTv(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.DisplayCompat.isTv(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = "Sony";
                    o1 = api.android.os.Build.MANUFACTURER;
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = api.android.os.Build.MODEL;
                    o1 = "BRAVIA";
                    i0 = ((api.java.lang.String) o0).startsWith(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    o0 = "com.sony.dtv.hardware.panel.qfhd";
                    iA0 = ((api.android.content.pm.PackageManager) arg1).hasSystemFeature(o0);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** isTv(Landroid/content/Context;)Z */
    public static int isTv(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uimode";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.UiModeManager.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.app.UiModeManager) arg1).getCurrentModeType();
                    i0 = 4;
                    if (iA0 != i0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** parseDisplaySize(Ljava/lang/String;)Landroid/graphics/Point; */
    public static Object parseDisplaySize(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o0 = "x";
                    i1 = -1;
                    arg1 = ((api.java.lang.String) arg1).split(o0, i1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((Object[]) arg1)[i0];
                    i0 = api.java.lang.Integer.parseInt(o0);
                    i1 = 1;
                    arg1 = ((Object[]) arg1)[i1];
                    iA0 = api.java.lang.Integer.parseInt(arg1);
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    if (iA0 <= 0) { block = 4; continue; }
                case 3:
                    o1 = api.android.graphics.Point.$allocate();
                    ((api.android.graphics.Point) o1).$init(i0, iA0);
                    return o1;
                case 4:
                    arg1 = api.java.lang.NumberFormatException.$allocate();
                    ((api.java.lang.NumberFormatException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** parsePhysicalDisplaySizeFromSystemProperties(Ljava/lang/String;Landroid/view/Display;)Landroid/graphics/Point; */
    public static Object parsePhysicalDisplaySizeFromSystemProperties(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.Display) arg2).getDisplayId();
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = api.androidx.core.view.DisplayCompat.getSystemProperty(arg1);
                    iA1 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA1 != 0) { block = 7; continue; }
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    try {
                        arg1 = api.androidx.core.view.DisplayCompat.parseDisplaySize(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    return o0;
            }
        }
    }
}
