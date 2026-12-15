package lowered.com.google.android.material.materialswitch;

/** MaterialSwitch.java (com.google.android.material.materialswitch.MaterialSwitch) */
public final class MaterialSwitch {
    public static int DEF_STYLE_RES;
    /** [I */
    public static int[] STATE_SET_WITH_ICON;
    /** [I */
    public int[] currentStateChecked;
    /** [I */
    public int[] currentStateUnchecked;
    /** Landroid/graphics/drawable/Drawable; */
    public Object thumbDrawable;
    /** Landroid/graphics/drawable/Drawable; */
    public Object thumbIconDrawable;
    /** Landroid/content/res/ColorStateList; */
    public Object thumbIconTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object thumbIconTintMode;
    /** Landroid/content/res/ColorStateList; */
    public Object thumbTintList;
    /** Landroid/graphics/drawable/Drawable; */
    public Object trackDecorationDrawable;
    /** Landroid/content/res/ColorStateList; */
    public Object trackDecorationTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object trackDecorationTintMode;
    /** Landroid/graphics/drawable/Drawable; */
    public Object trackDrawable;
    /** Landroid/content/res/ColorStateList; */
    public Object trackTintList;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Material3_CompoundButton_MaterialSwitch;
        api.com.google.android.material.materialswitch.MaterialSwitch.DEF_STYLE_RES = i0;
        i0 = api.com.google.android.material.R$attr.state_with_icon;
        o0 = new int[] {i0};
        api.com.google.android.material.materialswitch.MaterialSwitch.STATE_SET_WITH_ICON = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialSwitchStyle;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA3 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        i4 = api.com.google.android.material.materialswitch.MaterialSwitch.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
        ((api.androidx.appcompat.widget.SwitchCompat) self).$init(arg1, arg2, arg3);
        o0 = ((api.android.view.View) self).getContext();
        arg1 = ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$getThumbDrawable();
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbDrawable = arg1;
        arg1 = ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$getThumbTintList();
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbTintList = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$setThumbTintList(arg1);
        o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$getTrackDrawable();
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable = o1;
        o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$getTrackTintList();
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackTintList = o1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$setTrackTintList(arg1);
        o2 = api.com.google.android.material.R$styleable.MaterialSwitch;
        iA1 = 0;
        arg1 = null;
        o5 = new int[iA1];
        o1 = arg2;
        i3 = arg3;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(o0, o1, o2, i3, i4, o5);
        arg3 = api.com.google.android.material.R$styleable.MaterialSwitch_thumbIcon;
        oA3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDrawable(arg3);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable = oA3;
        arg3 = api.com.google.android.material.R$styleable.MaterialSwitch_thumbIconTint;
        oA3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getColorStateList(arg3);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintList = oA3;
        arg3 = api.com.google.android.material.R$styleable.MaterialSwitch_thumbIconTintMode;
        i0 = -1;
        arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(arg3, i0);
        o1 = api.android.graphics.PorterDuff$Mode.SRC_IN;
        oA3 = api.com.google.android.material.internal.ViewUtils.parseTintMode(arg3, o1);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintMode = oA3;
        arg3 = api.com.google.android.material.R$styleable.MaterialSwitch_trackDecoration;
        oA3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getDrawable(arg3);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable = oA3;
        arg3 = api.com.google.android.material.R$styleable.MaterialSwitch_trackDecorationTint;
        oA3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getColorStateList(arg3);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintList = oA3;
        arg3 = api.com.google.android.material.R$styleable.MaterialSwitch_trackDecorationTintMode;
        arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(arg3, i0);
        oA3 = api.com.google.android.material.internal.ViewUtils.parseTintMode(arg3, o1);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintMode = oA3;
        ((api.androidx.appcompat.widget.TintTypedArray) arg2).recycle();
        ((api.androidx.appcompat.widget.SwitchCompat) self).setEnforceSwitchWidth(iA1);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshThumbDrawable();
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshTrackDrawable();
        return;
    }

    /** refreshThumbDrawable()V */
    public static void refreshThumbDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbDrawable;
        o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbTintList;
        o2 = ((api.androidx.appcompat.widget.SwitchCompat) self).getThumbTintMode();
        o0 = api.com.google.android.material.drawable.DrawableUtils.createTintableDrawableIfNeeded(o0, o1, o2);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbDrawable = o0;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable;
        o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintList;
        o2 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintMode;
        o0 = api.com.google.android.material.drawable.DrawableUtils.createTintableDrawableIfNeeded(o0, o1, o2);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable = o0;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).updateDrawableTints();
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbDrawable;
        o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable;
        o0 = api.com.google.android.material.drawable.DrawableUtils.compositeTwoLayeredDrawable(o0, o1);
        ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$setThumbDrawable(o0);
        ((api.android.view.View) self).refreshDrawableState();
        return;
    }

    /** refreshTrackDrawable()V */
    public static void refreshTrackDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable;
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackTintList;
                    o2 = ((api.androidx.appcompat.widget.SwitchCompat) self).getTrackTintMode();
                    o0 = api.com.google.android.material.drawable.DrawableUtils.createTintableDrawableIfNeeded(o0, o1, o2);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable = o0;
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable;
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintList;
                    o2 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintMode;
                    o0 = api.com.google.android.material.drawable.DrawableUtils.createTintableDrawableIfNeeded(o0, o1, o2);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable = o0;
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) self).updateDrawableTints();
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable;
                    o2 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable;
                    o1 = new api.android.graphics.drawable.Drawable[] {(api.android.graphics.drawable.Drawable) o1, (api.android.graphics.drawable.Drawable) o2};
                    ((api.android.graphics.drawable.LayerDrawable) o0).$init(o1);
                    block = 6; continue;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setSwitchMinWidth(i1);
                case 8:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$setTrackDrawable(o0);
                    return;
            }
        }
    }

    /** setInterpolatedDrawableTintIfPossible(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;[I[IF)V */
    public static void setInterpolatedDrawableTintIfPossible(Object arg1, Object arg2, Object arg3, Object arg4, float arg5) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg5);
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA2 = ((api.android.content.res.ColorStateList) arg2).getColorForState(arg3, i0);
                    iA1 = ((api.android.content.res.ColorStateList) arg2).getColorForState(arg4, i0);
                    iA1 = api.androidx.core.graphics.ColorUtils.blendARGB(iA2, iA1, Float.intBitsToFloat(bits4));
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(arg1, iA1);
                case 4:
                    return;
            }
        }
    }

    /** updateDrawableTints()V */
    public static void updateDrawableTints(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbTintList;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintList;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackTintList;
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintList;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).getThumbPosition());
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbTintList;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbDrawable;
                    o3 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateUnchecked;
                    o4 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateChecked;
                    api.com.google.android.material.materialswitch.MaterialSwitch.setInterpolatedDrawableTintIfPossible(o2, o1, o3, o4, Float.intBitsToFloat(i0));
                case 7:
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintList;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable;
                    o3 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateUnchecked;
                    o4 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateChecked;
                    api.com.google.android.material.materialswitch.MaterialSwitch.setInterpolatedDrawableTintIfPossible(o2, o1, o3, o4, Float.intBitsToFloat(i0));
                case 9:
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackTintList;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o2 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable;
                    o3 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateUnchecked;
                    o4 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateChecked;
                    api.com.google.android.material.materialswitch.MaterialSwitch.setInterpolatedDrawableTintIfPossible(o2, o1, o3, o4, Float.intBitsToFloat(i0));
                case 11:
                    o1 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintList;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o2 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable;
                    o3 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateUnchecked;
                    o4 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateChecked;
                    api.com.google.android.material.materialswitch.MaterialSwitch.setInterpolatedDrawableTintIfPossible(o2, o1, o3, o4, Float.intBitsToFloat(i0));
                case 13:
                    return;
            }
        }
    }

    /** getThumbDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getThumbDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbDrawable;
        return o0;
    }

    /** getThumbIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getThumbIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable;
        return o0;
    }

    /** getThumbIconTintList()Landroid/content/res/ColorStateList; */
    public static Object getThumbIconTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintList;
        return o0;
    }

    /** getThumbIconTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getThumbIconTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintMode;
        return o0;
    }

    /** getThumbTintList()Landroid/content/res/ColorStateList; */
    public static Object getThumbTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbTintList;
        return o0;
    }

    /** getTrackDecorationDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getTrackDecorationDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable;
        return o0;
    }

    /** getTrackDecorationTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackDecorationTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintList;
        return o0;
    }

    /** getTrackDecorationTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getTrackDecorationTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintMode;
        return o0;
    }

    /** getTrackDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getTrackDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable;
        return o0;
    }

    /** getTrackTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackTintList;
        return o0;
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).updateDrawableTints();
        ((api.android.view.View) self).$parent$invalidate();
        return;
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + 1;
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$onCreateDrawableState(arg1);
                    o0 = ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.materialswitch.MaterialSwitch.STATE_SET_WITH_ICON;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 2:
                    o0 = api.com.google.android.material.drawable.DrawableUtils.getUncheckedState(oA1);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateUnchecked = o0;
                    o0 = api.com.google.android.material.drawable.DrawableUtils.getCheckedState(oA1);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) self).currentStateChecked = o0;
                    return oA1;
            }
        }
    }

    /** setThumbDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setThumbDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbDrawable = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshThumbDrawable();
        return;
    }

    /** setThumbIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setThumbIconDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconDrawable = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshThumbDrawable();
        return;
    }

    /** setThumbIconResource(I)V */
    public static void setThumbIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).setThumbIconDrawable(oA1);
        return;
    }

    /** setThumbIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setThumbIconTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintList = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshThumbDrawable();
        return;
    }

    /** setThumbIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setThumbIconTintMode(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbIconTintMode = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshThumbDrawable();
        return;
    }

    /** setThumbTintList(Landroid/content/res/ColorStateList;)V */
    public static void setThumbTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).thumbTintList = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshThumbDrawable();
        return;
    }

    /** setThumbTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setThumbTintMode(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$setThumbTintMode(arg1);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshThumbDrawable();
        return;
    }

    /** setTrackDecorationDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setTrackDecorationDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationDrawable = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshTrackDrawable();
        return;
    }

    /** setTrackDecorationResource(I)V */
    public static void setTrackDecorationResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).setTrackDecorationDrawable(oA1);
        return;
    }

    /** setTrackDecorationTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackDecorationTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintList = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshTrackDrawable();
        return;
    }

    /** setTrackDecorationTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTrackDecorationTintMode(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDecorationTintMode = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshTrackDrawable();
        return;
    }

    /** setTrackDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setTrackDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackDrawable = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshTrackDrawable();
        return;
    }

    /** setTrackTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).trackTintList = arg1;
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshTrackDrawable();
        return;
    }

    /** setTrackTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTrackTintMode(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SwitchCompat) self).$parent$setTrackTintMode(arg1);
        ((api.com.google.android.material.materialswitch.MaterialSwitch) self).refreshTrackDrawable();
        return;
    }
}
