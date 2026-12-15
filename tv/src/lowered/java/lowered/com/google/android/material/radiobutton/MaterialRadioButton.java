package lowered.com.google.android.material.radiobutton;

/** MaterialRadioButton.java (com.google.android.material.radiobutton.MaterialRadioButton) */
public final class MaterialRadioButton {
    public static int DEF_STYLE_RES;
    /** [[I */
    public static int[][] ENABLED_CHECKED_STATES;
    /** Landroid/content/res/ColorStateList; */
    public Object materialThemeColorsTintList;
    public boolean useMaterialThemeColors;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_CompoundButton_RadioButton;
        api.com.google.android.material.radiobutton.MaterialRadioButton.DEF_STYLE_RES = i0;
        i0 = 0x101009e;
        i1 = 0x10100a0;
        o2 = new int[] {i0, i1};
        i3 = -16842912;
        o0 = new int[] {i0, i3};
        i4 = -16842910;
        o1 = new int[] {i4, i1};
        o3 = new int[] {i4, i3};
        o0 = new int[][] {(int[]) o2, (int[]) o0, (int[]) o1, (int[]) o3};
        api.com.google.android.material.radiobutton.MaterialRadioButton.ENABLED_CHECKED_STATES = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.radioButtonStyle;
        ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = api.com.google.android.material.radiobutton.MaterialRadioButton.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
                    ((api.androidx.appcompat.widget.AppCompatRadioButton) self).$init(arg1, arg2, arg3);
                    arg1 = ((api.android.view.View) self).getContext();
                    o2 = api.com.google.android.material.R$styleable.MaterialRadioButton;
                    i6 = 0;
                    o6 = null;
                    o5 = new int[i6];
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.MaterialRadioButton_buttonTint;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.MaterialRadioButton_buttonTint;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
                    api.androidx.core.widget.CompoundButtonCompat.setButtonTintList(self, arg1);
                case 2:
                    iA1 = api.com.google.android.material.R$styleable.MaterialRadioButton_useMaterialThemeColors;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(iA1, i6);
                    ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).useMaterialThemeColors = iA1;
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** getMaterialThemeColorsTintList()Landroid/content/res/ColorStateList; */
    public static Object getMaterialThemeColorsTintList(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).materialThemeColorsTintList;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$attr.colorControlActivated;
                    i0 = api.com.google.android.material.color.MaterialColors.getColor(self, i0);
                    i1 = api.com.google.android.material.R$attr.colorOnSurface;
                    i1 = api.com.google.android.material.color.MaterialColors.getColor(self, i1);
                    i2 = api.com.google.android.material.R$attr.colorSurface;
                    i2 = api.com.google.android.material.color.MaterialColors.getColor(self, i2);
                    o3 = api.com.google.android.material.radiobutton.MaterialRadioButton.ENABLED_CHECKED_STATES;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    o4 = new int[i4];
                    i5 = 0x3f800000;
                    i0 = api.com.google.android.material.color.MaterialColors.layer(i2, i0, Float.intBitsToFloat(i5));
                    i5 = 0;
                    o5 = null;
                    ((int[]) o4)[i5] = i0;
                    i0 = 0x3f0a3d71;
                    i0 = api.com.google.android.material.color.MaterialColors.layer(i2, i1, Float.intBitsToFloat(i0));
                    i5 = 1;
                    ((int[]) o4)[i5] = i0;
                    i0 = 2;
                    i5 = 0x3ec28f5c;
                    i6 = api.com.google.android.material.color.MaterialColors.layer(i2, i1, Float.intBitsToFloat(i5));
                    ((int[]) o4)[i0] = i6;
                    i0 = 3;
                    i1 = api.com.google.android.material.color.MaterialColors.layer(i2, i1, Float.intBitsToFloat(i5));
                    ((int[]) o4)[i0] = i1;
                    o0 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) o0).$init(o3, o4);
                    ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).materialThemeColorsTintList = o0;
                case 2:
                    o0 = ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).materialThemeColorsTintList;
                    return o0;
            }
        }
    }

    /** isUseMaterialThemeColors()Z */
    public static int isUseMaterialThemeColors(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).useMaterialThemeColors;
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
                    i0 = ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).useMaterialThemeColors;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.core.widget.CompoundButtonCompat.getButtonTintList(self);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).setUseMaterialThemeColors(i0);
                case 3:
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
                    ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).useMaterialThemeColors = arg1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.radiobutton.MaterialRadioButton) self).getMaterialThemeColorsTintList();
                    api.androidx.core.widget.CompoundButtonCompat.setButtonTintList(self, oA1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    api.androidx.core.widget.CompoundButtonCompat.setButtonTintList(self, oA1);
                case 3:
                    return;
            }
        }
    }
}
