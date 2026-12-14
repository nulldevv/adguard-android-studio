package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatDrawableManager$1 */
public final class AppCompatDrawableManager$1 {
    /** [I */
    public int[] COLORFILTER_COLOR_BACKGROUND_MULTIPLY;
    /** [I */
    public int[] COLORFILTER_COLOR_CONTROL_ACTIVATED;
    /** [I */
    public int[] COLORFILTER_TINT_COLOR_CONTROL_NORMAL;
    /** [I */
    public int[] TINT_CHECKABLE_BUTTON_LIST;
    /** [I */
    public int[] TINT_COLOR_CONTROL_NORMAL;
    /** [I */
    public int[] TINT_COLOR_CONTROL_STATE_LIST;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = api.androidx.appcompat.R$drawable.abc_textfield_search_default_mtrl_alpha;
        i1 = api.androidx.appcompat.R$drawable.abc_textfield_default_mtrl_alpha;
        i2 = api.androidx.appcompat.R$drawable.abc_ab_share_pack_mtrl_alpha;
        o0 = new int[] {i0, i1, i2};
        ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).COLORFILTER_TINT_COLOR_CONTROL_NORMAL = o0;
        i1 = api.androidx.appcompat.R$drawable.abc_ic_commit_search_api_mtrl_alpha;
        i2 = api.androidx.appcompat.R$drawable.abc_seekbar_tick_mark_material;
        i3 = api.androidx.appcompat.R$drawable.abc_ic_menu_share_mtrl_alpha;
        i4 = api.androidx.appcompat.R$drawable.abc_ic_menu_copy_mtrl_am_alpha;
        i5 = api.androidx.appcompat.R$drawable.abc_ic_menu_cut_mtrl_alpha;
        i6 = api.androidx.appcompat.R$drawable.abc_ic_menu_selectall_mtrl_alpha;
        i7 = api.androidx.appcompat.R$drawable.abc_ic_menu_paste_mtrl_am_alpha;
        o0 = new int[] {i1, i2, i3, i4, i5, i6, i7};
        ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).TINT_COLOR_CONTROL_NORMAL = o0;
        i1 = api.androidx.appcompat.R$drawable.abc_textfield_activated_mtrl_alpha;
        i2 = api.androidx.appcompat.R$drawable.abc_textfield_search_activated_mtrl_alpha;
        i3 = api.androidx.appcompat.R$drawable.abc_cab_background_top_mtrl_alpha;
        i4 = api.androidx.appcompat.R$drawable.abc_text_cursor_material;
        i5 = api.androidx.appcompat.R$drawable.abc_text_select_handle_left_mtrl;
        i6 = api.androidx.appcompat.R$drawable.abc_text_select_handle_middle_mtrl;
        i7 = api.androidx.appcompat.R$drawable.abc_text_select_handle_right_mtrl;
        o0 = new int[] {i1, i2, i3, i4, i5, i6, i7};
        ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).COLORFILTER_COLOR_CONTROL_ACTIVATED = o0;
        i0 = api.androidx.appcompat.R$drawable.abc_popup_background_mtrl_mult;
        i1 = api.androidx.appcompat.R$drawable.abc_cab_background_internal_bg;
        i2 = api.androidx.appcompat.R$drawable.abc_menu_hardkey_panel_mtrl_mult;
        o0 = new int[] {i0, i1, i2};
        ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).COLORFILTER_COLOR_BACKGROUND_MULTIPLY = o0;
        i0 = api.androidx.appcompat.R$drawable.abc_tab_indicator_material;
        i1 = api.androidx.appcompat.R$drawable.abc_textfield_search_material;
        o0 = new int[] {i0, i1};
        ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).TINT_COLOR_CONTROL_STATE_LIST = o0;
        i0 = api.androidx.appcompat.R$drawable.abc_btn_check_material;
        i1 = api.androidx.appcompat.R$drawable.abc_btn_radio_material;
        i2 = api.androidx.appcompat.R$drawable.abc_btn_check_material_anim;
        i3 = api.androidx.appcompat.R$drawable.abc_btn_radio_material_anim;
        o0 = new int[] {i0, i1, i2, i3};
        ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).TINT_CHECKABLE_BUTTON_LIST = o0;
        return;
    }

    /** arrayContains([II)Z */
    public static int arrayContains(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((int[]) arg1)[i2];
                    if (i3 != arg2) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** createBorderlessButtonColorStateList(Landroid/content/Context;)Landroid/content/res/ColorStateList; */
    public static Object createBorderlessButtonColorStateList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).createButtonColorStateList(arg1, i0);
        return arg1;
    }

    /** createButtonColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object createButtonColorStateList(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        i0 = 4;
        o1 = new int[i0][];
        o0 = new int[i0];
        i2 = api.androidx.appcompat.R$attr.colorControlHighlight;
        i2 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i2);
        i3 = api.androidx.appcompat.R$attr.colorButtonNormal;
        iA1 = api.androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor(arg1, i3);
        o3 = api.androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET;
        i4 = 0;
        o4 = null;
        ((Object[]) o1)[i4] = o3;
        ((int[]) o0)[i4] = iA1;
        arg1 = api.androidx.appcompat.widget.ThemeUtils.PRESSED_STATE_SET;
        i3 = 1;
        ((Object[]) o1)[i3] = arg1;
        iA1 = api.androidx.core.graphics.ColorUtils.compositeColors(i2, arg2);
        ((int[]) o0)[i3] = iA1;
        arg1 = api.androidx.appcompat.widget.ThemeUtils.FOCUSED_STATE_SET;
        i3 = 2;
        ((Object[]) o1)[i3] = arg1;
        iA1 = api.androidx.core.graphics.ColorUtils.compositeColors(i2, arg2);
        ((int[]) o0)[i3] = iA1;
        arg1 = api.androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET;
        i2 = 3;
        ((Object[]) o1)[i2] = arg1;
        ((int[]) o0)[i2] = arg2;
        arg1 = api.android.content.res.ColorStateList.$allocate();
        ((api.android.content.res.ColorStateList) arg1).$init(o1, o0);
        return arg1;
    }

    /** createColoredButtonColorStateList(Landroid/content/Context;)Landroid/content/res/ColorStateList; */
    public static Object createColoredButtonColorStateList(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.colorAccent;
        i0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i0);
        arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).createButtonColorStateList(arg1, i0);
        return arg1;
    }

    /** createDefaultButtonColorStateList(Landroid/content/Context;)Landroid/content/res/ColorStateList; */
    public static Object createDefaultButtonColorStateList(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.colorButtonNormal;
        i0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i0);
        arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).createButtonColorStateList(arg1, i0);
        return arg1;
    }

    /** createSwitchThumbColorStateList(Landroid/content/Context;)Landroid/content/res/ColorStateList; */
    public static Object createSwitchThumbColorStateList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = new int[i0][];
                    o0 = new int[i0];
                    i2 = api.androidx.appcompat.R$attr.colorSwitchThumbNormal;
                    o2 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList(arg1, i2);
                    i3 = 2;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    i6 = ((api.android.content.res.ColorStateList) o2).isStateful();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = api.androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET;
                    ((Object[]) o1)[i5] = o6;
                    i6 = ((api.android.content.res.ColorStateList) o2).getColorForState(o6, i5);
                    ((int[]) o0)[i5] = i6;
                    o5 = api.androidx.appcompat.widget.ThemeUtils.CHECKED_STATE_SET;
                    ((Object[]) o1)[i4] = o5;
                    i5 = api.androidx.appcompat.R$attr.colorControlActivated;
                    iA1 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i5);
                    ((int[]) o0)[i4] = iA1;
                    arg1 = api.androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET;
                    ((Object[]) o1)[i3] = arg1;
                    iA1 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                    ((int[]) o0)[i3] = iA1;
                    block = 4; continue;
                case 3:
                    o2 = api.androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET;
                    ((Object[]) o1)[i5] = o2;
                    i2 = api.androidx.appcompat.R$attr.colorSwitchThumbNormal;
                    i2 = api.androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor(arg1, i2);
                    ((int[]) o0)[i5] = i2;
                    o2 = api.androidx.appcompat.widget.ThemeUtils.CHECKED_STATE_SET;
                    ((Object[]) o1)[i4] = o2;
                    i2 = api.androidx.appcompat.R$attr.colorControlActivated;
                    i2 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i2);
                    ((int[]) o0)[i4] = i2;
                    o2 = api.androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET;
                    ((Object[]) o1)[i3] = o2;
                    i2 = api.androidx.appcompat.R$attr.colorSwitchThumbNormal;
                    iA1 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i2);
                    ((int[]) o0)[i3] = iA1;
                case 4:
                    arg1 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) arg1).$init(o1, o0);
                    return arg1;
            }
        }
    }

    /** getRatingBarLayerDrawable(Landroidx/appcompat/widget/ResourceManagerInternal;Landroid/content/Context;I)Landroid/graphics/drawable/LayerDrawable; */
    public static Object getRatingBarLayerDrawable(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    o2 = ((api.android.content.Context) arg2).getResources();
                    arg3 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(arg3);
                    i2 = api.androidx.appcompat.R$drawable.abc_star_black_48dp;
                    o2 = ((api.androidx.appcompat.widget.ResourceManagerInternal) arg1).getDrawable(arg2, i2);
                    i3 = api.androidx.appcompat.R$drawable.abc_star_half_black_48dp;
                    arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) arg1).getDrawable(arg2, i3);
                    iA2 = (o2 instanceof api.android.graphics.drawable.BitmapDrawable ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (iA2 == 0) { block = 4; continue; }
                case 1:
                    iA2 = ((api.android.graphics.drawable.Drawable) o2).getIntrinsicWidth();
                    if (iA2 != arg3) { block = 4; continue; }
                case 2:
                    iA2 = ((api.android.graphics.drawable.Drawable) o2).getIntrinsicHeight();
                    if (iA2 != arg3) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.drawable.BitmapDrawable.class);
                    arg2 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    o4 = ((api.android.graphics.drawable.BitmapDrawable) o2).getBitmap();
                    ((api.android.graphics.drawable.BitmapDrawable) arg2).$init(o4);
                    block = 5; continue;
                case 4:
                    arg2 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    arg2 = api.android.graphics.Bitmap.createBitmap(arg3, arg3, arg2);
                    o4 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o4).$init(arg2);
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i3, i3, arg3, arg3);
                    ((api.android.graphics.drawable.Drawable) o2).draw(o4);
                    o2 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    ((api.android.graphics.drawable.BitmapDrawable) o2).$init(arg2);
                    o4 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    ((api.android.graphics.drawable.BitmapDrawable) o4).$init(arg2);
                    arg2 = o4;
                case 5:
                    o4 = api.android.graphics.Shader$TileMode.REPEAT;
                    ((api.android.graphics.drawable.BitmapDrawable) arg2).setTileModeX(o4);
                    i4 = (arg1 instanceof api.android.graphics.drawable.BitmapDrawable ? 1 : 0);
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    i4 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    if (i4 != arg3) { block = 9; continue; }
                case 7:
                    i4 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    if (i4 != arg3) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.BitmapDrawable.class);
                    block = 10; continue;
                case 9:
                    o4 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o4 = api.android.graphics.Bitmap.createBitmap(arg3, arg3, o4);
                    o5 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o5).$init(o4);
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i3, i3, arg3, arg3);
                    ((api.android.graphics.drawable.Drawable) arg1).draw(o5);
                    arg1 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    ((api.android.graphics.drawable.BitmapDrawable) arg1).$init(o4);
                case 10:
                    oA3 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    i4 = 3;
                    o4 = new api.android.graphics.drawable.Drawable[i4];
                    ((Object[]) o4)[i3] = o2;
                    ((Object[]) o4)[i1] = arg1;
                    ((Object[]) o4)[i0] = arg2;
                    ((api.android.graphics.drawable.LayerDrawable) oA3).$init(o4);
                    iA1 = 0x1020000;
                    ((api.android.graphics.drawable.LayerDrawable) oA3).setId(i3, iA1);
                    iA1 = 0x102000f;
                    ((api.android.graphics.drawable.LayerDrawable) oA3).setId(i1, iA1);
                    iA1 = 0x102000d;
                    ((api.android.graphics.drawable.LayerDrawable) oA3).setId(i0, iA1);
                    return oA3;
            }
        }
    }

    /** setPorterDuffColorFilter(Landroid/graphics/drawable/Drawable;ILandroid/graphics/PorterDuff$Mode;)V */
    public static void setPorterDuffColorFilter(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                case 2:
                    oA2 = api.androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(arg2, arg3);
                    ((api.android.graphics.drawable.Drawable) arg1).setColorFilter(oA2);
                    return;
            }
        }
    }

    /** createDrawableFor(Landroidx/appcompat/widget/ResourceManagerInternal;Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object createDrawableFor(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.R$drawable.abc_cab_background_top_material;
                    if (arg3 != i0) { block = 2; continue; }
                case 1:
                    oA3 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    i0 = api.androidx.appcompat.R$drawable.abc_cab_background_internal_bg;
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) arg1).getDrawable(arg2, i0);
                    i1 = api.androidx.appcompat.R$drawable.abc_cab_background_top_mtrl_alpha;
                    arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) arg1).getDrawable(arg2, i1);
                    arg1 = new api.android.graphics.drawable.Drawable[] {(api.android.graphics.drawable.Drawable) o0, (api.android.graphics.drawable.Drawable) arg1};
                    ((api.android.graphics.drawable.LayerDrawable) oA3).$init(arg1);
                    return oA3;
                case 2:
                    i0 = api.androidx.appcompat.R$drawable.abc_ratingbar_material;
                    if (arg3 != i0) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.appcompat.R$dimen.abc_star_big;
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).getRatingBarLayerDrawable(arg1, arg2, arg3);
                    return arg1;
                case 4:
                    i0 = api.androidx.appcompat.R$drawable.abc_ratingbar_indicator_material;
                    if (arg3 != i0) { block = 6; continue; }
                case 5:
                    arg3 = api.androidx.appcompat.R$dimen.abc_star_medium;
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).getRatingBarLayerDrawable(arg1, arg2, arg3);
                    return arg1;
                case 6:
                    i0 = api.androidx.appcompat.R$drawable.abc_ratingbar_small_material;
                    if (arg3 != i0) { block = 8; continue; }
                case 7:
                    arg3 = api.androidx.appcompat.R$dimen.abc_star_small;
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).getRatingBarLayerDrawable(arg1, arg2, arg3);
                    return arg1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getTintListForDrawableRes(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object getTintListForDrawableRes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.R$drawable.abc_edit_text_material;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.appcompat.R$color.abc_tint_edittext;
                    arg1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg2);
                    return arg1;
                case 2:
                    i0 = api.androidx.appcompat.R$drawable.abc_switch_track_mtrl_alpha;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    arg2 = api.androidx.appcompat.R$color.abc_tint_switch_track;
                    arg1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg2);
                    return arg1;
                case 4:
                    i0 = api.androidx.appcompat.R$drawable.abc_switch_thumb_material;
                    if (arg2 != i0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).createSwitchThumbColorStateList(arg1);
                    return arg1;
                case 6:
                    i0 = api.androidx.appcompat.R$drawable.abc_btn_default_mtrl_shape;
                    if (arg2 != i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).createDefaultButtonColorStateList(arg1);
                    return arg1;
                case 8:
                    i0 = api.androidx.appcompat.R$drawable.abc_btn_borderless_material;
                    if (arg2 != i0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).createBorderlessButtonColorStateList(arg1);
                    return arg1;
                case 10:
                    i0 = api.androidx.appcompat.R$drawable.abc_btn_colored_material;
                    if (arg2 != i0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).createColoredButtonColorStateList(arg1);
                    return arg1;
                case 12:
                    i0 = api.androidx.appcompat.R$drawable.abc_spinner_mtrl_am_alpha;
                    if (arg2 == i0) { block = 24; continue; }
                case 13:
                    i0 = api.androidx.appcompat.R$drawable.abc_spinner_textfield_background_material;
                    if (arg2 != i0) { block = 15; continue; }
                case 14:
                    block = 24; continue;
                case 15:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).TINT_COLOR_CONTROL_NORMAL;
                    i0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).arrayContains(o0, arg2);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    arg2 = api.androidx.appcompat.R$attr.colorControlNormal;
                    arg1 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList(arg1, arg2);
                    return arg1;
                case 17:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).TINT_COLOR_CONTROL_STATE_LIST;
                    i0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).arrayContains(o0, arg2);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    arg2 = api.androidx.appcompat.R$color.abc_tint_default;
                    arg1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg2);
                    return arg1;
                case 19:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).TINT_CHECKABLE_BUTTON_LIST;
                    i0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).arrayContains(o0, arg2);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg2 = api.androidx.appcompat.R$color.abc_tint_btn_checkable;
                    arg1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg2);
                    return arg1;
                case 21:
                    i0 = api.androidx.appcompat.R$drawable.abc_seekbar_thumb_material;
                    if (arg2 != i0) { block = 23; continue; }
                case 22:
                    arg2 = api.androidx.appcompat.R$color.abc_tint_seek_thumb;
                    arg1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg2);
                    return arg1;
                case 23:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 24:
                    arg2 = api.androidx.appcompat.R$color.abc_tint_spinner;
                    arg1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getTintModeForDrawableRes(I)Landroid/graphics/PorterDuff$Mode; */
    public static Object getTintModeForDrawableRes(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.R$drawable.abc_switch_thumb_material;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = api.android.graphics.PorterDuff$Mode.MULTIPLY;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** tintDrawable(Landroid/content/Context;ILandroid/graphics/drawable/Drawable;)Z */
    public static int tintDrawable(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.R$drawable.abc_seekbar_track_material;
                    i1 = 1;
                    i2 = 0x102000d;
                    i3 = 0x102000f;
                    i4 = 0x1020000;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.android.graphics.drawable.LayerDrawable.class);
                    oA2 = ((api.android.graphics.drawable.LayerDrawable) arg3).findDrawableByLayerId(i4);
                    i0 = api.androidx.appcompat.R$attr.colorControlNormal;
                    i0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i0);
                    o4 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                    ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).setPorterDuffColorFilter(oA2, i0, o4);
                    oA2 = ((api.android.graphics.drawable.LayerDrawable) arg3).findDrawableByLayerId(i3);
                    i0 = api.androidx.appcompat.R$attr.colorControlNormal;
                    i0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i0);
                    o3 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                    ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).setPorterDuffColorFilter(oA2, i0, o3);
                    oA2 = ((api.android.graphics.drawable.LayerDrawable) arg3).findDrawableByLayerId(i2);
                    iA3 = api.androidx.appcompat.R$attr.colorControlActivated;
                    iA1 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, iA3);
                    arg3 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                    ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).setPorterDuffColorFilter(oA2, iA1, arg3);
                    return i1;
                case 2:
                    i0 = api.androidx.appcompat.R$drawable.abc_ratingbar_material;
                    if (arg2 == i0) { block = 7; continue; }
                case 3:
                    i0 = api.androidx.appcompat.R$drawable.abc_ratingbar_indicator_material;
                    if (arg2 == i0) { block = 7; continue; }
                case 4:
                    i0 = api.androidx.appcompat.R$drawable.abc_ratingbar_small_material;
                    if (arg2 != i0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.android.graphics.drawable.LayerDrawable.class);
                    oA2 = ((api.android.graphics.drawable.LayerDrawable) arg3).findDrawableByLayerId(i4);
                    i0 = api.androidx.appcompat.R$attr.colorControlNormal;
                    i0 = api.androidx.appcompat.widget.ThemeUtils.getDisabledThemeAttrColor(arg1, i0);
                    o4 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                    ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).setPorterDuffColorFilter(oA2, i0, o4);
                    oA2 = ((api.android.graphics.drawable.LayerDrawable) arg3).findDrawableByLayerId(i3);
                    i0 = api.androidx.appcompat.R$attr.colorControlActivated;
                    i0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, i0);
                    o3 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                    ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).setPorterDuffColorFilter(oA2, i0, o3);
                    oA2 = ((api.android.graphics.drawable.LayerDrawable) arg3).findDrawableByLayerId(i2);
                    iA3 = api.androidx.appcompat.R$attr.colorControlActivated;
                    iA1 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, iA3);
                    arg3 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                    ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).setPorterDuffColorFilter(oA2, iA1, arg3);
                    return i1;
            }
        }
    }

    /** tintDrawableUsingColorFilter(Landroid/content/Context;ILandroid/graphics/drawable/Drawable;)Z */
    public static int tintDrawableUsingColorFilter(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.AppCompatDrawableManager.access$000();
                    o1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).COLORFILTER_TINT_COLOR_CONTROL_NORMAL;
                    i1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).arrayContains(o1, arg2);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    arg2 = api.androidx.appcompat.R$attr.colorControlNormal;
                case 2:
                    o1 = o0;
                    i5 = i2;
                case 3:
                    i0 = i4;
                    block = 14; continue;
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).COLORFILTER_COLOR_CONTROL_ACTIVATED;
                    i1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).arrayContains(o1, arg2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = api.androidx.appcompat.R$attr.colorControlActivated;
                    block = 2; continue;
                case 6:
                    o1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).COLORFILTER_COLOR_BACKGROUND_MULTIPLY;
                    i1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) self).arrayContains(o1, arg2);
                    i5 = 0x1010031;
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o0 = api.android.graphics.PorterDuff$Mode.MULTIPLY;
                case 8:
                    o1 = o0;
                    i0 = i4;
                    arg2 = i5;
                    i5 = i2;
                    block = 14; continue;
                case 9:
                    i1 = api.androidx.appcompat.R$drawable.abc_list_divider_mtrl_alpha;
                    if (arg2 != i1) { block = 11; continue; }
                case 10:
                    arg2 = 0x42233333;
                    arg2 = api.java.lang.Math.round(Float.intBitsToFloat(arg2));
                    i1 = 0x1010030;
                    i5 = i2;
                    o6 = o0;
                    i0 = arg2;
                    arg2 = i1;
                    o1 = o6;
                    block = 14; continue;
                case 11:
                    i1 = api.androidx.appcompat.R$drawable.abc_dialog_material_background;
                    if (arg2 != i1) { block = 13; continue; }
                case 12:
                    block = 8; continue;
                case 13:
                    o1 = o0;
                    arg2 = i3;
                    i5 = arg2;
                    block = 3; continue;
                case 14:
                    if (i5 == 0) { block = 18; continue; }
                case 15:
                    arg3 = ((api.android.graphics.drawable.Drawable) arg3).mutate();
                    iA1 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, arg2);
                    arg1 = api.androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(iA1, o1);
                    ((api.android.graphics.drawable.Drawable) arg3).setColorFilter(arg1);
                    if (i0 == i4) { block = 17; continue; }
                case 16:
                    ((api.android.graphics.drawable.Drawable) arg3).setAlpha(i0);
                case 17:
                    return i2;
                case 18:
                    return i3;
            }
        }
    }
}
