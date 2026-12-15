package lowered.com.google.android.material.color;

/** DynamicColors.java (com.google.android.material.color.DynamicColors) */
public final class DynamicColors {
    /** Lcom/google/android/material/color/DynamicColors$DeviceSupportCondition; */
    public static Object DEFAULT_DEVICE_SUPPORT_CONDITION;
    /** Ljava/util/Map; */
    public static Object DYNAMIC_COLOR_SUPPORTED_BRANDS;
    /** Ljava/util/Map; */
    public static Object DYNAMIC_COLOR_SUPPORTED_MANUFACTURERS;
    /** [I */
    public static int[] DYNAMIC_COLOR_THEME_OVERLAY_ATTRIBUTE;
    /** Lcom/google/android/material/color/DynamicColors$DeviceSupportCondition; */
    public static Object SAMSUNG_DEVICE_SUPPORT_CONDITION;
    public static int USE_DEFAULT_THEME_OVERLAY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.dynamicColorThemeOverlay;
        o0 = new int[] {i0};
        api.com.google.android.material.color.DynamicColors.DYNAMIC_COLOR_THEME_OVERLAY_ATTRIBUTE = o0;
        o0 = api.com.google.android.material.color.DynamicColors$1.$allocate();
        ((api.com.google.android.material.color.DynamicColors$1) o0).$init();
        api.com.google.android.material.color.DynamicColors.DEFAULT_DEVICE_SUPPORT_CONDITION = o0;
        o1 = api.com.google.android.material.color.DynamicColors$2.$allocate();
        ((api.com.google.android.material.color.DynamicColors$2) o1).$init();
        api.com.google.android.material.color.DynamicColors.SAMSUNG_DEVICE_SUPPORT_CONDITION = o1;
        o2 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o2).$init();
        o3 = "fcnt";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "google";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "hmd global";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "infinix";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "infinix mobility limited";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "itel";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "kyocera";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "lenovo";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "lge";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "motorola";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "nothing";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "oneplus";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "oppo";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "realme";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "robolectric";
        ((api.java.util.Map) o2).put(o3, o0);
        o3 = "samsung";
        ((api.java.util.Map) o2).put(o3, o1);
        o1 = "sharp";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = "sony";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = "tcl";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = "tecno";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = "tecno mobile limited";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = "vivo";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = "wingtech";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = "xiaomi";
        ((api.java.util.Map) o2).put(o1, o0);
        o1 = api.java.util.Collections.unmodifiableMap(o2);
        api.com.google.android.material.color.DynamicColors.DYNAMIC_COLOR_SUPPORTED_MANUFACTURERS = o1;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        o2 = "asus";
        ((api.java.util.Map) o1).put(o2, o0);
        o2 = "jio";
        ((api.java.util.Map) o1).put(o2, o0);
        o0 = api.java.util.Collections.unmodifiableMap(o1);
        api.com.google.android.material.color.DynamicColors.DYNAMIC_COLOR_SUPPORTED_BRANDS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** applyIfAvailable(Landroid/app/Activity;)V */
    public static void applyIfAvailable(Object arg1) throws Throwable {
        api.com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(arg1);
        return;
    }

    /** applyIfAvailable(Landroid/app/Activity;I)V */
    public static void applyIfAvailable$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
        ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
        oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).setThemeOverlay(arg2);
        oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) oA1).build();
        api.com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(arg1, oA1);
        return;
    }

    /** applyIfAvailable(Landroid/app/Activity;Lcom/google/android/material/color/DynamicColors$Precondition;)V */
    public static void applyIfAvailable$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
        ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
        arg2 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).setPrecondition(arg2);
        arg2 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) arg2).build();
        api.com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(arg1, arg2);
        return;
    }

    /** applyToActivitiesIfAvailable(Landroid/app/Application;)V */
    public static void applyToActivitiesIfAvailable(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
        ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
        o0 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).build();
        api.com.google.android.material.color.DynamicColors.applyToActivitiesIfAvailable(arg1, o0);
        return;
    }

    /** applyToActivitiesIfAvailable(Landroid/app/Application;I)V */
    public static void applyToActivitiesIfAvailable$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
        ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
        oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).setThemeOverlay(arg2);
        oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) oA1).build();
        api.com.google.android.material.color.DynamicColors.applyToActivitiesIfAvailable(arg1, oA1);
        return;
    }

    /** applyToActivitiesIfAvailable(Landroid/app/Application;ILcom/google/android/material/color/DynamicColors$Precondition;)V */
    public static void applyToActivitiesIfAvailable$3(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
        ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
        oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).setThemeOverlay(arg2);
        oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) oA1).setPrecondition(arg3);
        oA1 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) oA1).build();
        api.com.google.android.material.color.DynamicColors.applyToActivitiesIfAvailable(arg1, oA1);
        return;
    }

    /** applyToActivitiesIfAvailable(Landroid/app/Application;Lcom/google/android/material/color/DynamicColors$Precondition;)V */
    public static void applyToActivitiesIfAvailable$4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
        ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
        arg2 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).setPrecondition(arg2);
        arg2 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) arg2).build();
        api.com.google.android.material.color.DynamicColors.applyToActivitiesIfAvailable(arg1, arg2);
        return;
    }

    /** applyToActivitiesIfAvailable(Landroid/app/Application;Lcom/google/android/material/color/DynamicColorsOptions;)V */
    public static void applyToActivitiesIfAvailable$5(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.DynamicColors$DynamicColorsActivityLifecycleCallbacks.$allocate();
        ((api.com.google.android.material.color.DynamicColors$DynamicColorsActivityLifecycleCallbacks) o0).$init(arg2);
        ((api.android.app.Application) arg1).registerActivityLifecycleCallbacks(o0);
        return;
    }

    /** applyToActivityIfAvailable(Landroid/app/Activity;)V */
    public static void applyToActivityIfAvailable(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.DynamicColorsOptions$Builder.$allocate();
        ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).$init();
        o0 = ((api.com.google.android.material.color.DynamicColorsOptions$Builder) o0).build();
        api.com.google.android.material.color.DynamicColors.applyToActivityIfAvailable(arg1, o0);
        return;
    }

    /** applyToActivityIfAvailable(Landroid/app/Activity;Lcom/google/android/material/color/DynamicColorsOptions;)V */
    public static void applyToActivityIfAvailable$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.color.DynamicColorsOptions) arg2).getContentBasedSeedColor();
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.color.DynamicColorsOptions) arg2).getThemeOverlay();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = api.com.google.android.material.color.DynamicColors.getDefaultThemeOverlay(arg1);
                    block = 7; continue;
                case 5:
                    i0 = ((api.com.google.android.material.color.DynamicColorsOptions) arg2).getThemeOverlay();
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o1 = ((api.com.google.android.material.color.DynamicColorsOptions) arg2).getPrecondition();
                    i1 = ((api.com.google.android.material.color.DynamicColors$Precondition) o1).shouldApplyDynamicColors(arg1, i0);
                    if (i1 == 0) { block = 15; continue; }
                case 8:
                    o1 = ((api.com.google.android.material.color.DynamicColorsOptions) arg2).getContentBasedSeedColor();
                    if (o1 == null) { block = 13; continue; }
                case 9:
                    o0 = api.com.google.android.material.color.utilities.SchemeContent.$allocate();
                    o1 = ((api.com.google.android.material.color.DynamicColorsOptions) arg2).getContentBasedSeedColor();
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = api.com.google.android.material.color.utilities.Hct.fromInt(i1);
                    i2 = api.com.google.android.material.R$attr.isLightTheme;
                    i3 = 1;
                    i2 = api.com.google.android.material.resources.MaterialAttributes.resolveBoolean(arg1, i2, i3);
                    i2 = i2 ^ i3;
                    l3 = 0L;
                    ((api.com.google.android.material.color.utilities.SchemeContent) o0).$init(o1, i2, Double.longBitsToDouble(l3));
                    o1 = api.com.google.android.material.color.ColorResourcesOverride.getInstance();
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o0 = api.com.google.android.material.color.MaterialColorUtilitiesHelper.createColorResourcesIdsToColorValues(o0);
                    i0 = ((api.com.google.android.material.color.ColorResourcesOverride) o1).applyIfPossible(arg1, o0);
                    if (i0 != 0) { block = 14; continue; }
                case 12:
                    return;
                case 13:
                    api.com.google.android.material.color.ThemeUtils.applyThemeOverlay(arg1, i0);
                case 14:
                    arg2 = ((api.com.google.android.material.color.DynamicColorsOptions) arg2).getOnAppliedCallback();
                    ((api.com.google.android.material.color.DynamicColors$OnAppliedCallback) arg2).onApplied(arg1);
                case 15:
                    return;
            }
        }
    }

    /** getDefaultThemeOverlay(Landroid/content/Context;)I */
    public static int getDefaultThemeOverlay(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.google.android.material.color.DynamicColors.DYNAMIC_COLOR_THEME_OVERLAY_ATTRIBUTE;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o0);
        i0 = 0;
        o0 = null;
        i0 = ((api.android.content.res.TypedArray) arg1).getResourceId(i0, i0);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return i0;
    }

    /** isDynamicColorAvailable()Z */
    public static int isDynamicColorAvailable() throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = api.androidx.core.os.BuildCompat.isAtLeastT();
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = api.com.google.android.material.color.DynamicColors.DYNAMIC_COLOR_SUPPORTED_MANUFACTURERS;
                    o3 = api.android.os.Build.MANUFACTURER;
                    o3 = ((api.java.lang.String) o3).toLowerCase();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.DynamicColors$DeviceSupportCondition.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.com.google.android.material.color.DynamicColors.DYNAMIC_COLOR_SUPPORTED_BRANDS;
                    o3 = api.android.os.Build.BRAND;
                    o3 = ((api.java.lang.String) o3).toLowerCase();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.DynamicColors$DeviceSupportCondition.class);
                case 6:
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.com.google.android.material.color.DynamicColors$DeviceSupportCondition) o0).isSupported();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i2 = i1;
                case 9:
                    return i2;
            }
        }
    }

    /** wrapContextIfAvailable(Landroid/content/Context;)Landroid/content/Context; */
    public static Object wrapContextIfAvailable(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.color.DynamicColors.wrapContextIfAvailable(arg1, i0);
        return arg1;
    }

    /** wrapContextIfAvailable(Landroid/content/Context;I)Landroid/content/Context; */
    public static Object wrapContextIfAvailable$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.color.DynamicColors.isDynamicColorAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    arg2 = api.com.google.android.material.color.DynamicColors.getDefaultThemeOverlay(arg1);
                case 4:
                    if (arg2 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.android.view.ContextThemeWrapper.$allocate();
                    ((api.android.view.ContextThemeWrapper) o0).$init(arg1, arg2);
                    arg1 = o0;
                case 7:
                    return arg1;
            }
        }
    }
}
