package lowered.com.google.android.material.switchmaterial;

/** SwitchMaterial.java (com.google.android.material.switchmaterial.SwitchMaterial) */
public final class SwitchMaterial {
    public static int DEF_STYLE_RES;
    /** [[I */
    public static int[][] ENABLED_CHECKED_STATES;
    /** Lcom/google/android/material/elevation/ElevationOverlayProvider; */
    public Object elevationOverlayProvider;
    /** Landroid/content/res/ColorStateList; */
    public Object materialThemeColorsThumbTintList;
    /** Landroid/content/res/ColorStateList; */
    public Object materialThemeColorsTrackTintList;
    public boolean useMaterialThemeColors;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_CompoundButton_Switch;
        api.com.google.android.material.switchmaterial.SwitchMaterial.DEF_STYLE_RES = i0;
        i0 = 0x101009e;
        i1 = 0x10100a0;
        o2 = new int[] {i0, i1};
        i3 = -16842912;
        o0 = new int[] {i0, i3};
        i4 = -16842910;
        o1 = new int[] {i4, i1};
        o3 = new int[] {i4, i3};
        o0 = new int[][] {(int[]) o2, (int[]) o0, (int[]) o1, (int[]) o3};
        api.com.google.android.material.switchmaterial.SwitchMaterial.ENABLED_CHECKED_STATES = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.switchStyle;
        ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0, iA1 = 0;
        i4 = api.com.google.android.material.switchmaterial.SwitchMaterial.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
        ((api.androidx.appcompat.widget.SwitchCompat) self).$init(arg1, arg2, arg3);
        o0 = ((api.android.view.View) self).getContext();
        arg1 = api.com.google.android.material.elevation.ElevationOverlayProvider.$allocate();
        ((api.com.google.android.material.elevation.ElevationOverlayProvider) arg1).$init(o0);
        ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).elevationOverlayProvider = arg1;
        o2 = api.com.google.android.material.R$styleable.SwitchMaterial;
        iA1 = 0;
        arg1 = null;
        o5 = new int[iA1];
        o1 = arg2;
        i3 = arg3;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        arg3 = api.com.google.android.material.R$styleable.SwitchMaterial_useMaterialThemeColors;
        iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, iA1);
        ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).useMaterialThemeColors = iA1;
        ((api.android.content.res.TypedArray) arg2).recycle();
        return;
    }

    /** getMaterialThemeColorsThumbTintList()Landroid/content/res/ColorStateList; */
    public static Object getMaterialThemeColorsThumbTintList(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).materialThemeColorsThumbTintList;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$attr.colorSurface;
                    i0 = api.com.google.android.material.color.MaterialColors.getColor(self, i0);
                    i1 = api.com.google.android.material.R$attr.colorControlActivated;
                    i1 = api.com.google.android.material.color.MaterialColors.getColor(self, i1);
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$dimen.mtrl_switch_thumb_elevation;
                    i2 = Float.floatToRawIntBits(((api.android.content.res.Resources) o2).getDimension(i3));
                    o3 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).elevationOverlayProvider;
                    i3 = ((api.com.google.android.material.elevation.ElevationOverlayProvider) o3).isThemeElevationOverlayEnabled();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i3 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.getParentAbsoluteElevation(self));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                case 3:
                    o3 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).elevationOverlayProvider;
                    i2 = ((api.com.google.android.material.elevation.ElevationOverlayProvider) o3).compositeOverlayIfNeeded(i0, Float.intBitsToFloat(i2));
                    o3 = api.com.google.android.material.switchmaterial.SwitchMaterial.ENABLED_CHECKED_STATES;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    o4 = new int[i4];
                    i5 = 0x3f800000;
                    i5 = api.com.google.android.material.color.MaterialColors.layer(i0, i1, Float.intBitsToFloat(i5));
                    i6 = 0;
                    o6 = null;
                    ((int[]) o4)[i6] = i5;
                    i5 = 1;
                    ((int[]) o4)[i5] = i2;
                    i5 = 0x3ec28f5c;
                    i0 = api.com.google.android.material.color.MaterialColors.layer(i0, i1, Float.intBitsToFloat(i5));
                    i1 = 2;
                    ((int[]) o4)[i1] = i0;
                    i0 = 3;
                    ((int[]) o4)[i0] = i2;
                    o0 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) o0).$init(o3, o4);
                    ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).materialThemeColorsThumbTintList = o0;
                case 4:
                    o0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).materialThemeColorsThumbTintList;
                    return o0;
            }
        }
    }

    /** getMaterialThemeColorsTrackTintList()Landroid/content/res/ColorStateList; */
    public static Object getMaterialThemeColorsTrackTintList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).materialThemeColorsTrackTintList;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.switchmaterial.SwitchMaterial.ENABLED_CHECKED_STATES;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new int[i1];
                    i2 = api.com.google.android.material.R$attr.colorSurface;
                    i2 = api.com.google.android.material.color.MaterialColors.getColor(self, i2);
                    i3 = api.com.google.android.material.R$attr.colorControlActivated;
                    i3 = api.com.google.android.material.color.MaterialColors.getColor(self, i3);
                    i4 = api.com.google.android.material.R$attr.colorOnSurface;
                    i4 = api.com.google.android.material.color.MaterialColors.getColor(self, i4);
                    i5 = 0x3f0a3d71;
                    i5 = api.com.google.android.material.color.MaterialColors.layer(i2, i3, Float.intBitsToFloat(i5));
                    i6 = 0;
                    o6 = null;
                    ((int[]) o1)[i6] = i5;
                    i5 = 0x3ea3d70a;
                    i5 = api.com.google.android.material.color.MaterialColors.layer(i2, i4, Float.intBitsToFloat(i5));
                    i6 = 1;
                    ((int[]) o1)[i6] = i5;
                    i5 = 2;
                    i6 = 0x3df5c28f;
                    i3 = api.com.google.android.material.color.MaterialColors.layer(i2, i3, Float.intBitsToFloat(i6));
                    ((int[]) o1)[i5] = i3;
                    i3 = 3;
                    i2 = api.com.google.android.material.color.MaterialColors.layer(i2, i4, Float.intBitsToFloat(i6));
                    ((int[]) o1)[i3] = i2;
                    o2 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) o2).$init(o0, o1);
                    ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).materialThemeColorsTrackTintList = o2;
                case 2:
                    o0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).materialThemeColorsTrackTintList;
                    return o0;
            }
        }
    }

    /** isUseMaterialThemeColors()Z */
    public static int isUseMaterialThemeColors(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).useMaterialThemeColors;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    i0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).useMaterialThemeColors;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getThumbTintList();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).getMaterialThemeColorsThumbTintList();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setThumbTintList(o0);
                case 3:
                    i0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).useMaterialThemeColors;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getTrackTintList();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).getMaterialThemeColorsTrackTintList();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTrackTintList(o0);
                case 6:
                    return;
            }
        }
    }

    /** setUseMaterialThemeColors(Z)V */
    public static void setUseMaterialThemeColors(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).useMaterialThemeColors = arg1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).getMaterialThemeColorsThumbTintList();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setThumbTintList(oA1);
                    oA1 = ((api.com.google.android.material.switchmaterial.SwitchMaterial) self).getMaterialThemeColorsTrackTintList();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTrackTintList(oA1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setThumbTintList(oA1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTrackTintList(oA1);
                case 3:
                    return;
            }
        }
    }
}
