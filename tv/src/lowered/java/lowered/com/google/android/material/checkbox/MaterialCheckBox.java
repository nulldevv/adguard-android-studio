package lowered.com.google.android.material.checkbox;

/** MaterialCheckBox.java (com.google.android.material.checkbox.MaterialCheckBox) */
public final class MaterialCheckBox {
    /** [[I */
    public static int[][] CHECKBOX_STATES;
    public static final int DEF_STYLE_RES = 0;
    /** [I */
    public static int[] ERROR_STATE_SET;
    public static final int FRAMEWORK_BUTTON_DRAWABLE_RES_ID = 0;
    /** [I */
    public static int[] INDETERMINATE_STATE_SET;
    public static final int STATE_CHECKED = 1;
    public static final int STATE_INDETERMINATE = 2;
    public static int STATE_UNCHECKED;
    public boolean broadcasting;
    /** Landroid/graphics/drawable/Drawable; */
    public Object buttonDrawable;
    /** Landroid/graphics/drawable/Drawable; */
    public Object buttonIconDrawable;
    /** Landroid/content/res/ColorStateList; */
    public Object buttonIconTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object buttonIconTintMode;
    /** Landroid/content/res/ColorStateList; */
    public Object buttonTintList;
    public boolean centerIfNoTextEnabled;
    public int checkedState;
    /** [I */
    public int[] currentStateChecked;
    /** Ljava/lang/CharSequence; */
    public Object customStateDescription;
    /** Ljava/lang/CharSequence; */
    public Object errorAccessibilityLabel;
    public boolean errorShown;
    /** Landroid/content/res/ColorStateList; */
    public Object materialThemeColorsTintList;
    /** Landroid/widget/CompoundButton$OnCheckedChangeListener; */
    public Object onCheckedChangeListener;
    /** Ljava/util/LinkedHashSet; */
    public Object onCheckedStateChangedListeners;
    /** Ljava/util/LinkedHashSet; */
    public Object onErrorChangedListeners;
    /** Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat; */
    public Object transitionToUnchecked;
    /** Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback; */
    public Object transitionToUncheckedCallback;
    public boolean useMaterialThemeColors;
    public boolean usingMaterialButtonDrawable;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_CompoundButton_CheckBox;
        api.com.google.android.material.checkbox.MaterialCheckBox.DEF_STYLE_RES = i0;
        i0 = api.com.google.android.material.R$attr.state_indeterminate;
        o0 = new int[] {i0};
        api.com.google.android.material.checkbox.MaterialCheckBox.INDETERMINATE_STATE_SET = o0;
        i0 = api.com.google.android.material.R$attr.state_error;
        o1 = new int[] {i0};
        api.com.google.android.material.checkbox.MaterialCheckBox.ERROR_STATE_SET = o1;
        i1 = 0x101009e;
        o0 = new int[] {i1, i0};
        i2 = 0x10100a0;
        o3 = new int[] {i1, i2};
        i4 = -16842912;
        o1 = new int[] {i1, i4};
        i5 = -16842910;
        o2 = new int[] {i5, i2};
        o4 = new int[] {i5, i4};
        o0 = new int[][] {(int[]) o0, (int[]) o3, (int[]) o1, (int[]) o2, (int[]) o4};
        api.com.google.android.material.checkbox.MaterialCheckBox.CHECKBOX_STATES = o0;
        o0 = api.android.content.res.Resources.getSystem();
        o1 = "drawable";
        o2 = "android";
        o3 = "btn_check_material_anim";
        i0 = ((api.android.content.res.Resources) o0).getIdentifier(o3, o1, o2);
        api.com.google.android.material.checkbox.MaterialCheckBox.FRAMEWORK_BUTTON_DRAWABLE_RES_ID = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.checkboxStyle;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, oA3 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = api.com.google.android.material.checkbox.MaterialCheckBox.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
                    ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$init(arg1, arg2, arg3);
                    arg1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) arg1).$init();
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onErrorChangedListeners = arg1;
                    arg1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) arg1).$init();
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onCheckedStateChangedListeners = arg1;
                    arg1 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.R$drawable.mtrl_checkbox_button_checked_unchecked;
                    arg1 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.create(arg1, i0);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUnchecked = arg1;
                    arg1 = api.com.google.android.material.checkbox.MaterialCheckBox$1.$allocate();
                    ((api.com.google.android.material.checkbox.MaterialCheckBox$1) arg1).$init(self);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUncheckedCallback = arg1;
                    arg1 = ((api.android.view.View) self).getContext();
                    o0 = api.androidx.core.widget.CompoundButtonCompat.getButtonDrawable(self);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable = o0;
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).getSuperButtonTintList();
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList = o0;
                    i6 = 0;
                    o6 = null;
                    ((api.androidx.core.widget.TintableCompoundButton) self).setSupportButtonTintList(o6);
                    o2 = api.com.google.android.material.R$styleable.MaterialCheckBox;
                    i7 = 0;
                    o7 = null;
                    o5 = new int[i7];
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.MaterialCheckBox_buttonIcon;
                    oA3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDrawable(arg3);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable = oA3;
                    oA3 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable;
                    i0 = 1;
                    if (oA3 == null) { block = 5; continue; }
                case 1:
                    arg3 = api.com.google.android.material.internal.ThemeEnforcement.isMaterial3Theme(arg1);
                    if (arg3 == 0) { block = 5; continue; }
                case 2:
                    arg3 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).isButtonDrawableLegacy(arg2);
                    if (arg3 == 0) { block = 5; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$parent$setButtonDrawable(o6);
                    arg3 = api.com.google.android.material.R$drawable.mtrl_checkbox_button;
                    oA3 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, arg3);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable = oA3;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).usingMaterialButtonDrawable = i0;
                    oA3 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable;
                    if (oA3 != null) { block = 5; continue; }
                case 4:
                    arg3 = api.com.google.android.material.R$drawable.mtrl_checkbox_button_icon;
                    oA3 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, arg3);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable = oA3;
                case 5:
                    arg3 = api.com.google.android.material.R$styleable.MaterialCheckBox_buttonIconTint;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(arg1, arg2, arg3);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintList = arg1;
                    iA1 = api.com.google.android.material.R$styleable.MaterialCheckBox_buttonIconTintMode;
                    arg3 = -1;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(iA1, arg3);
                    oA3 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    arg1 = api.com.google.android.material.internal.ViewUtils.parseTintMode(iA1, oA3);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintMode = arg1;
                    iA1 = api.com.google.android.material.R$styleable.MaterialCheckBox_useMaterialThemeColors;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(iA1, i7);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).useMaterialThemeColors = iA1;
                    iA1 = api.com.google.android.material.R$styleable.MaterialCheckBox_centerIfNoTextEnabled;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(iA1, i0);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).centerIfNoTextEnabled = iA1;
                    iA1 = api.com.google.android.material.R$styleable.MaterialCheckBox_errorShown;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getBoolean(iA1, i7);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorShown = iA1;
                    iA1 = api.com.google.android.material.R$styleable.MaterialCheckBox_errorAccessibilityLabel;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getText(iA1);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorAccessibilityLabel = arg1;
                    iA1 = api.com.google.android.material.R$styleable.MaterialCheckBox_checkedState;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = api.com.google.android.material.R$styleable.MaterialCheckBox_checkedState;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(iA1, i7);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setCheckedState(iA1);
                case 7:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg2).recycle();
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).refreshButtonDrawable();
                    return;
            }
        }
    }

    /** access$000(Lcom/google/android/material/checkbox/MaterialCheckBox;)[I */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) arg1).currentStateChecked;
        return arg1;
    }

    /** getButtonStateDescription()Ljava/lang/String; */
    public static Object getButtonStateDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).checkedState;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$string.mtrl_checkbox_state_description_checked;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    return o0;
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$string.mtrl_checkbox_state_description_unchecked;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    return o0;
                case 4:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$string.mtrl_checkbox_state_description_indeterminate;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    return o0;
            }
        }
    }

    /** getMaterialThemeColorsTintList()Landroid/content/res/ColorStateList; */
    public static Object getMaterialThemeColorsTintList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).materialThemeColorsTintList;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.checkbox.MaterialCheckBox.CHECKBOX_STATES;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new int[i1];
                    i2 = api.com.google.android.material.R$attr.colorControlActivated;
                    i2 = api.com.google.android.material.color.MaterialColors.getColor(self, i2);
                    i3 = api.com.google.android.material.R$attr.colorError;
                    i3 = api.com.google.android.material.color.MaterialColors.getColor(self, i3);
                    i4 = api.com.google.android.material.R$attr.colorSurface;
                    i4 = api.com.google.android.material.color.MaterialColors.getColor(self, i4);
                    i5 = api.com.google.android.material.R$attr.colorOnSurface;
                    i5 = api.com.google.android.material.color.MaterialColors.getColor(self, i5);
                    i6 = 0;
                    o6 = null;
                    i7 = 0x3f800000;
                    i3 = api.com.google.android.material.color.MaterialColors.layer(i4, i3, Float.intBitsToFloat(i7));
                    ((int[]) o1)[i6] = i3;
                    i3 = 1;
                    i2 = api.com.google.android.material.color.MaterialColors.layer(i4, i2, Float.intBitsToFloat(i7));
                    ((int[]) o1)[i3] = i2;
                    i2 = 0x3f0a3d71;
                    i2 = api.com.google.android.material.color.MaterialColors.layer(i4, i5, Float.intBitsToFloat(i2));
                    i3 = 2;
                    ((int[]) o1)[i3] = i2;
                    i2 = 3;
                    i3 = 0x3ec28f5c;
                    i6 = api.com.google.android.material.color.MaterialColors.layer(i4, i5, Float.intBitsToFloat(i3));
                    ((int[]) o1)[i2] = i6;
                    i2 = 4;
                    i3 = api.com.google.android.material.color.MaterialColors.layer(i4, i5, Float.intBitsToFloat(i3));
                    ((int[]) o1)[i2] = i3;
                    o2 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) o2).$init(o0, o1);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).materialThemeColorsTintList = o2;
                case 2:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).materialThemeColorsTintList;
                    return o0;
            }
        }
    }

    /** getSuperButtonTintList()Landroid/content/res/ColorStateList; */
    public static Object getSuperButtonTintList(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.android.widget.CompoundButton) self).$parent$getButtonTintList();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.widget.CompoundButton) self).$parent$getButtonTintList();
                    return o0;
                case 4:
                    o0 = ((api.androidx.core.widget.TintableCompoundButton) self).getSupportButtonTintList();
                    return o0;
            }
        }
    }

    /** isButtonDrawableLegacy(Landroidx/appcompat/widget/TintTypedArray;)Z */
    public static int isButtonDrawableLegacy(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$styleable.MaterialCheckBox_android_button;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i0, i1);
                    i2 = api.com.google.android.material.R$styleable.MaterialCheckBox_buttonCompat;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i2, i1);
                    i2 = api.com.google.android.material.checkbox.MaterialCheckBox.FRAMEWORK_BUTTON_DRAWABLE_RES_ID;
                    if (i0 != i2) { block = 3; continue; }
                case 1:
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** lambda$new$0()V */
    public static void lambda$new$0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable;
        ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
        return;
    }

    /** refreshButtonDrawable()V */
    public static void refreshButtonDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable;
        o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList;
        o2 = api.androidx.core.widget.CompoundButtonCompat.getButtonTintMode(self);
        o0 = api.com.google.android.material.drawable.DrawableUtils.createTintableMutatedDrawableIfNeeded(o0, o1, o2);
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable = o0;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable;
        o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintList;
        o2 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintMode;
        o0 = api.com.google.android.material.drawable.DrawableUtils.createTintableMutatedDrawableIfNeeded(o0, o1, o2);
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable = o0;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setUpDefaultButtonDrawableAnimationIfNeeded();
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).updateButtonTints();
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable;
        o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable;
        o0 = api.com.google.android.material.drawable.DrawableUtils.compositeTwoLayeredDrawable(o0, o1);
        ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$parent$setButtonDrawable(o0);
        ((api.android.view.View) self).refreshDrawableState();
        return;
    }

    /** setDefaultStateDescription()V */
    public static void setDefaultStateDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).customStateDescription;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).getButtonStateDescription();
                    ((api.android.widget.CheckBox) self).$parent$setStateDescription(o0);
                case 3:
                    return;
            }
        }
    }

    /** setUpDefaultButtonDrawableAnimationIfNeeded()V */
    public static void setUpDefaultButtonDrawableAnimationIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).usingMaterialButtonDrawable;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUnchecked;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUncheckedCallback;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).unregisterAnimationCallback(o1);
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUnchecked;
                    o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUncheckedCallback;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).registerAnimationCallback(o1);
                case 4:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable;
                    i1 = (o0 instanceof api.android.graphics.drawable.AnimatedStateListDrawable ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUnchecked;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedStateListDrawable.class);
                    i2 = api.com.google.android.material.R$id.checked;
                    i3 = api.com.google.android.material.R$id.unchecked;
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.drawable.AnimatedStateListDrawable) o0).addTransition(i2, i3, o1, i4);
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable;
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedStateListDrawable.class);
                    i1 = api.com.google.android.material.R$id.indeterminate;
                    i2 = api.com.google.android.material.R$id.unchecked;
                    o3 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).transitionToUnchecked;
                    ((api.android.graphics.drawable.AnimatedStateListDrawable) o0).addTransition(i1, i2, o3, i4);
                case 7:
                    return;
            }
        }
    }

    /** updateButtonTints()V */
    public static void updateButtonTints(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 3:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintList;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 6:
                    return;
            }
        }
    }

    /** updateIconTintIfNeeded()V */
    public static void updateIconTintIfNeeded(Object self) throws Throwable {
        return;
    }

    /** addOnCheckedStateChangedListener(Lcom/google/android/material/checkbox/MaterialCheckBox$OnCheckedStateChangedListener;)V */
    public static void addOnCheckedStateChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onCheckedStateChangedListeners;
        ((api.java.util.AbstractCollection) o0).add(arg1);
        return;
    }

    /** addOnErrorChangedListener(Lcom/google/android/material/checkbox/MaterialCheckBox$OnErrorChangedListener;)V */
    public static void addOnErrorChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onErrorChangedListeners;
        ((api.java.util.AbstractCollection) o0).add(arg1);
        return;
    }

    /** clearOnCheckedStateChangedListeners()V */
    public static void clearOnCheckedStateChangedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onCheckedStateChangedListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** clearOnErrorChangedListeners()V */
    public static void clearOnErrorChangedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onErrorChangedListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** getButtonDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getButtonDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable;
        return o0;
    }

    /** getButtonIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getButtonIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable;
        return o0;
    }

    /** getButtonIconTintList()Landroid/content/res/ColorStateList; */
    public static Object getButtonIconTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintList;
        return o0;
    }

    /** getButtonIconTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getButtonIconTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintMode;
        return o0;
    }

    /** getButtonTintList()Landroid/content/res/ColorStateList; */
    public static Object getButtonTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList;
        return o0;
    }

    /** getCheckedState()I */
    public static int getCheckedState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).checkedState;
        return i0;
    }

    /** getErrorAccessibilityLabel()Ljava/lang/CharSequence; */
    public static Object getErrorAccessibilityLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorAccessibilityLabel;
        return o0;
    }

    /** isCenterIfNoTextEnabled()Z */
    public static int isCenterIfNoTextEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).centerIfNoTextEnabled;
        return i0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).checkedState;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isErrorShown()Z */
    public static int isErrorShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorShown;
        return i0;
    }

    /** isUseMaterialThemeColors()Z */
    public static int isUseMaterialThemeColors(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).useMaterialThemeColors;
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
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).useMaterialThemeColors;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintList;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setUseMaterialThemeColors(i0);
                case 4:
                    return;
            }
        }
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    arg1 = arg1 + i0;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    i1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).getCheckedState();
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.checkbox.MaterialCheckBox.INDETERMINATE_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 2:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).isErrorShown();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.checkbox.MaterialCheckBox.ERROR_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 4:
                    o0 = api.com.google.android.material.drawable.DrawableUtils.getCheckedState(oA1);
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).currentStateChecked = o0;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).updateIconTintIfNeeded();
                    return oA1;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).centerIfNoTextEnabled;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) self).getText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = api.androidx.core.widget.CompoundButtonCompat.getButtonDrawable(self);
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    i1 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = -1;
                    block = 6; continue;
                case 5:
                    i1 = 1;
                case 6:
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    i2 = i2 - i3;
                    i2 = i2 / 2;
                    i2 = i2 * i1;
                    i1 = ((api.android.graphics.Canvas) arg1).save();
                    i3 = Float.floatToRawIntBits((float) i2);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i1);
                    arg1 = ((api.android.view.View) self).getBackground();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).getBounds();
                    o0 = ((api.android.view.View) self).getBackground();
                    i1 = ((api.android.graphics.Rect) arg1).left;
                    i1 = i1 + i2;
                    i3 = ((api.android.graphics.Rect) arg1).top;
                    i4 = ((api.android.graphics.Rect) arg1).right;
                    i4 = i4 + i2;
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(o0, i1, i3, i4, iA1);
                case 8:
                    return;
                case 9:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).isErrorShown();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).getText();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorAccessibilityLabel;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setText(o0);
                case 4:
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.checkbox.MaterialCheckBox$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.checkbox.MaterialCheckBox$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    iA1 = ((api.com.google.android.material.checkbox.MaterialCheckBox$SavedState) arg1).checkedState;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setCheckedState(iA1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.checkbox.MaterialCheckBox$SavedState.$allocate();
        ((api.com.google.android.material.checkbox.MaterialCheckBox$SavedState) o1).$init(o0);
        i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).getCheckedState();
        ((api.com.google.android.material.checkbox.MaterialCheckBox$SavedState) o1).checkedState = i0;
        return o1;
    }

    /** removeOnCheckedStateChangedListener(Lcom/google/android/material/checkbox/MaterialCheckBox$OnCheckedStateChangedListener;)V */
    public static void removeOnCheckedStateChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onCheckedStateChangedListeners;
        ((api.java.util.AbstractCollection) o0).remove(arg1);
        return;
    }

    /** removeOnErrorChangedListener(Lcom/google/android/material/checkbox/MaterialCheckBox$OnErrorChangedListener;)V */
    public static void removeOnErrorChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onErrorChangedListeners;
        ((api.java.util.AbstractCollection) o0).remove(arg1);
        return;
    }

    /** setButtonDrawable(I)V */
    public static void setButtonDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setButtonDrawable(oA1);
        return;
    }

    /** setButtonDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setButtonDrawable$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonDrawable = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).usingMaterialButtonDrawable = iA1;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).refreshButtonDrawable();
        return;
    }

    /** setButtonIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setButtonIconDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconDrawable = arg1;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).refreshButtonDrawable();
        return;
    }

    /** setButtonIconDrawableResource(I)V */
    public static void setButtonIconDrawableResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setButtonIconDrawable(oA1);
        return;
    }

    /** setButtonIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setButtonIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintList;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintList = arg1;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).refreshButtonDrawable();
                    return;
            }
        }
    }

    /** setButtonIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setButtonIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintMode;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonIconTintMode = arg1;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).refreshButtonDrawable();
                    return;
            }
        }
    }

    /** setButtonTintList(Landroid/content/res/ColorStateList;)V */
    public static void setButtonTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).buttonTintList = arg1;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).refreshButtonDrawable();
                    return;
            }
        }
    }

    /** setButtonTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setButtonTintMode(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.widget.TintableCompoundButton) self).setSupportButtonTintMode(arg1);
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).refreshButtonDrawable();
        return;
    }

    /** setCenterIfNoTextEnabled(Z)V */
    public static void setCenterIfNoTextEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).centerIfNoTextEnabled = arg1;
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setCheckedState(arg1);
        return;
    }

    /** setCheckedState(I)V */
    public static void setCheckedState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).checkedState;
                    if (i0 == arg1) { block = 16; continue; }
                case 1:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).checkedState = arg1;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    arg1 = i1;
                    block = 4; continue;
                case 3:
                    arg1 = i0;
                case 4:
                    ((api.android.widget.CompoundButton) self).$parent$setChecked(arg1);
                    ((api.android.view.View) self).refreshDrawableState();
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setDefaultStateDescription();
                    arg1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).broadcasting;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).broadcasting = i1;
                    oA1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onCheckedStateChangedListeners;
                    if (oA1 == null) { block = 10; continue; }
                case 7:
                    oA1 = ((api.java.util.AbstractCollection) oA1).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) oA1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.checkbox.MaterialCheckBox$OnCheckedStateChangedListener.class);
                    i2 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).checkedState;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox$OnCheckedStateChangedListener) o1).onCheckedStateChangedListener(self, i2);
                    block = 8; continue;
                case 10:
                    arg1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).checkedState;
                    i1 = 2;
                    if (arg1 == i1) { block = 13; continue; }
                case 11:
                    oA1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onCheckedChangeListener;
                    if (oA1 == null) { block = 13; continue; }
                case 12:
                    i1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).isChecked();
                    ((api.android.widget.CompoundButton$OnCheckedChangeListener) oA1).onCheckedChanged(self, i1);
                case 13:
                    oA1 = ((api.android.view.View) self).getContext();
                    o1 = api.android.view.autofill.AutofillManager.class;
                    oA1 = ((api.android.content.Context) oA1).getSystemService$2(o1);
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.autofill.AutofillManager.class);
                    if (oA1 == null) { block = 15; continue; }
                case 14:
                    ((api.android.view.autofill.AutofillManager) oA1).notifyValueChanged(self);
                case 15:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).broadcasting = i0;
                case 16:
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        ((api.android.view.View) self).$parent$setEnabled(arg1);
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).updateIconTintIfNeeded();
        return;
    }

    /** setErrorAccessibilityLabel(Ljava/lang/CharSequence;)V */
    public static void setErrorAccessibilityLabel(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorAccessibilityLabel = arg1;
        return;
    }

    /** setErrorAccessibilityLabelResource(I)V */
    public static void setErrorAccessibilityLabelResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getResources();
                    oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setErrorAccessibilityLabel(oA1);
                    return;
            }
        }
    }

    /** setErrorShown(Z)V */
    public static void setErrorShown(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorShown;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorShown = arg1;
                    ((api.android.view.View) self).refreshDrawableState();
                    oA1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onErrorChangedListeners;
                    oA1 = ((api.java.util.AbstractCollection) oA1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.checkbox.MaterialCheckBox$OnErrorChangedListener.class);
                    i1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).errorShown;
                    ((api.com.google.android.material.checkbox.MaterialCheckBox$OnErrorChangedListener) o0).onErrorChanged(self, i1);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V */
    public static void setOnCheckedChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).onCheckedChangeListener = arg1;
        return;
    }

    /** setStateDescription(Ljava/lang/CharSequence;)V */
    public static void setStateDescription(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).customStateDescription = arg1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setDefaultStateDescription();
                    block = 3; continue;
                case 2:
                    ((api.android.widget.CheckBox) self).$parent$setStateDescription(arg1);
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
                    ((api.com.google.android.material.checkbox.MaterialCheckBox) self).useMaterialThemeColors = arg1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).getMaterialThemeColorsTintList();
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

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.checkbox.MaterialCheckBox) self).isChecked();
        i0 = i0 ^ 1;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) self).setChecked(i0);
        return;
    }
}
