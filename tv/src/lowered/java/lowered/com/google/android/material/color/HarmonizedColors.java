package lowered.com.google.android.material.color;

/** HarmonizedColors.java (com.google.android.material.color.HarmonizedColors) */
public final class HarmonizedColors {
    public static final String TAG = "HarmonizedColors";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addHarmonizedColorAttributesToReplacementMap(Ljava/util/Map;Landroid/content/res/TypedArray;Landroid/content/res/TypedArray;I)V */
    public static void addHarmonizedColorAttributesToReplacementMap(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = arg2;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 4:
                    i2 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    if (i1 >= i2) { block = 10; continue; }
                case 5:
                    i2 = ((api.android.content.res.TypedArray) arg3).getResourceId(i1, i0);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    i3 = ((api.android.content.res.TypedArray) arg2).hasValue(i1);
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    i3 = ((api.android.content.res.TypedArray) arg2).getType(i1);
                    i3 = api.com.google.android.material.color.ResourcesLoaderUtils.isColorResource(i3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i3 = ((api.android.content.res.TypedArray) arg2).getColor(i1, i0);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.com.google.android.material.color.MaterialColors.harmonize(i3, arg4);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Map) arg1).put(o2, o3);
                case 9:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 10:
                    return;
            }
        }
    }

    /** applyToContextIfAvailable(Landroid/content/Context;Lcom/google/android/material/color/HarmonizedColorsOptions;)V */
    public static void applyToContextIfAvailable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.color.HarmonizedColors.isHarmonizedColorAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.google.android.material.color.HarmonizedColors.createHarmonizedColorReplacementMap(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    iA1 = ((api.com.google.android.material.color.HarmonizedColorsOptions) arg2).getThemeOverlayResourceId(i1);
                    i0 = api.com.google.android.material.color.ResourcesLoaderUtils.addResourcesLoaderToContext(arg1, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    api.com.google.android.material.color.ThemeUtils.applyThemeOverlay(arg1, iA1);
                case 5:
                    return;
            }
        }
    }

    /** createHarmonizedColorReplacementMap(Landroid/content/Context;Lcom/google/android/material/color/HarmonizedColorsOptions;)Ljava/util/Map; */
    public static Object createHarmonizedColorReplacementMap(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    i1 = ((api.com.google.android.material.color.HarmonizedColorsOptions) arg2).getColorAttributeToHarmonizeWith();
                    o2 = api.com.google.android.material.color.HarmonizedColors.TAG;
                    i1 = api.com.google.android.material.color.MaterialColors.getColor(arg1, i1, o2);
                    o2 = ((api.com.google.android.material.color.HarmonizedColorsOptions) arg2).getColorResourceIds();
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                case 1:
                    if (i4 >= i3) { block = 3; continue; }
                case 2:
                    i5 = ((int[]) o2)[i4];
                    i6 = api.androidx.core.content.ContextCompat.getColor(arg1, i5);
                    i6 = api.com.google.android.material.color.MaterialColors.harmonize(i6, i1);
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.java.util.Map) o0).put(o5, o6);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = ((api.com.google.android.material.color.HarmonizedColorsOptions) arg2).getColorAttributes();
                    if (arg2 == null) { block = 10; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.color.HarmonizedColorAttributes) arg2).getAttributes();
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= 0) { block = 10; continue; }
                case 5:
                    iA1 = ((api.com.google.android.material.color.HarmonizedColorAttributes) arg2).getThemeOverlay();
                    o3 = ((api.android.content.Context) arg1).obtainStyledAttributes(o2);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    o4 = api.android.view.ContextThemeWrapper.$allocate();
                    ((api.android.view.ContextThemeWrapper) o4).$init(arg1, iA1);
                    arg1 = ((api.android.content.Context) o4).obtainStyledAttributes(o2);
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    api.com.google.android.material.color.HarmonizedColors.addHarmonizedColorAttributesToReplacementMap(o0, o3, arg1, i1);
                    ((api.android.content.res.TypedArray) o3).recycle();
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 10:
                    return o0;
            }
        }
    }

    /** isHarmonizedColorAvailable()Z */
    public static int isHarmonizedColorAvailable() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** wrapContextIfAvailable(Landroid/content/Context;Lcom/google/android/material/color/HarmonizedColorsOptions;)Landroid/content/Context; */
    public static Object wrapContextIfAvailable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.color.HarmonizedColors.isHarmonizedColorAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.com.google.android.material.color.HarmonizedColors.createHarmonizedColorReplacementMap(arg1, arg2);
                    i1 = api.com.google.android.material.R$style.ThemeOverlay_Material3_HarmonizedColors_Empty;
                    iA1 = ((api.com.google.android.material.color.HarmonizedColorsOptions) arg2).getThemeOverlayResourceId(i1);
                    o1 = api.android.view.ContextThemeWrapper.$allocate();
                    ((api.android.view.ContextThemeWrapper) o1).$init(arg1, iA1);
                    arg2 = api.android.content.res.Configuration.$allocate();
                    ((api.android.content.res.Configuration) arg2).$init();
                    ((api.android.view.ContextThemeWrapper) o1).applyOverrideConfiguration(arg2);
                    iA1 = api.com.google.android.material.color.ResourcesLoaderUtils.addResourcesLoaderToContext(o1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = o1;
                case 4:
                    return arg1;
            }
        }
    }
}
