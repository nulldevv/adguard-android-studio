package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Bitmap.Config;
import android.graphics.PorterDuff.Mode;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R.attr;
import androidx.appcompat.R.color;
import androidx.appcompat.R.dimen;
import androidx.appcompat.R.drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks;
import androidx.core.graphics.ColorUtils;

/** AppCompatDrawableManager.java */
class AppCompatDrawableManager$1 implements ResourceManagerInternal$ResourceManagerHooks {
    private final int[] COLORFILTER_COLOR_BACKGROUND_MULTIPLY;
    private final int[] COLORFILTER_COLOR_CONTROL_ACTIVATED;
    private final int[] COLORFILTER_TINT_COLOR_CONTROL_NORMAL = new int[]{
        drawable.abc_textfield_search_default_mtrl_alpha, drawable.abc_textfield_default_mtrl_alpha, drawable.abc_ab_share_pack_mtrl_alpha
    };
    private final int[] TINT_CHECKABLE_BUTTON_LIST;
    private final int[] TINT_COLOR_CONTROL_NORMAL = new int[]{
        drawable.abc_ic_commit_search_api_mtrl_alpha,
        drawable.abc_seekbar_tick_mark_material,
        drawable.abc_ic_menu_share_mtrl_alpha,
        drawable.abc_ic_menu_copy_mtrl_am_alpha,
        drawable.abc_ic_menu_cut_mtrl_alpha,
        drawable.abc_ic_menu_selectall_mtrl_alpha,
        drawable.abc_ic_menu_paste_mtrl_am_alpha
    };
    private final int[] TINT_COLOR_CONTROL_STATE_LIST;

    public AppCompatDrawableManager$1() {
        this.COLORFILTER_COLOR_CONTROL_ACTIVATED = new int[]{
            drawable.abc_textfield_activated_mtrl_alpha,
            drawable.abc_textfield_search_activated_mtrl_alpha,
            drawable.abc_cab_background_top_mtrl_alpha,
            drawable.abc_text_cursor_material,
            drawable.abc_text_select_handle_left_mtrl,
            drawable.abc_text_select_handle_middle_mtrl,
            drawable.abc_text_select_handle_right_mtrl
        };
        this.COLORFILTER_COLOR_BACKGROUND_MULTIPLY = new int[]{
            drawable.abc_popup_background_mtrl_mult, drawable.abc_cab_background_internal_bg, drawable.abc_menu_hardkey_panel_mtrl_mult
        };
        this.TINT_COLOR_CONTROL_STATE_LIST = new int[]{drawable.abc_tab_indicator_material, drawable.abc_textfield_search_material};
        this.TINT_CHECKABLE_BUTTON_LIST = new int[]{
            drawable.abc_btn_check_material, drawable.abc_btn_radio_material, drawable.abc_btn_check_material_anim, drawable.abc_btn_radio_material_anim
        };
    }

    private boolean arrayContains(int[] indices, int number) {
        int number2 = indices.length;

        for (int index = 0; index < number2; index++) {
            if (indices[index] == number) {
                return true;
            }
        }

        return false;
    }

    private ColorStateList createBorderlessButtonColorStateList(Context context) {
        return this.createButtonColorStateList(context, 0);
    }

    private ColorStateList createButtonColorStateList(Context context, int number) {
        int themeAttrColor = ThemeUtils.getThemeAttrColor(context, attr.colorControlHighlight);
        int disabledThemeAttrColor = ThemeUtils.getDisabledThemeAttrColor(context, attr.colorButtonNormal);
        int[] indices = ThemeUtils.DISABLED_STATE_SET;
        int[] indices2 = ThemeUtils.PRESSED_STATE_SET;
        int number2 = ColorUtils.compositeColors(themeAttrColor, number);
        int[] indices3 = ThemeUtils.FOCUSED_STATE_SET;
        themeAttrColor = ColorUtils.compositeColors(themeAttrColor, number);
        return new ColorStateList(new int[][]{indices, indices2, indices3, ThemeUtils.EMPTY_STATE_SET}, new int[]{disabledThemeAttrColor, number2, themeAttrColor, number});
    }

    private ColorStateList createColoredButtonColorStateList(Context context) {
        return this.createButtonColorStateList(context, ThemeUtils.getThemeAttrColor(context, attr.colorAccent));
    }

    private ColorStateList createDefaultButtonColorStateList(Context context) {
        return this.createButtonColorStateList(context, ThemeUtils.getThemeAttrColor(context, attr.colorButtonNormal));
    }

    private ColorStateList createSwitchThumbColorStateList(Context context) {
        int[][] values = new int[3][];
        int[] indices = new int[3];
        ColorStateList themeAttrColorStateList = ThemeUtils.getThemeAttrColorStateList(context, attr.colorSwitchThumbNormal);
        if (themeAttrColorStateList != null && themeAttrColorStateList.isStateful()) {
            int[] indices2 = ThemeUtils.DISABLED_STATE_SET;
            values[0] = indices2;
            indices[0] = themeAttrColorStateList.getColorForState(indices2, 0);
            values[1] = ThemeUtils.CHECKED_STATE_SET;
            indices[1] = ThemeUtils.getThemeAttrColor(context, attr.colorControlActivated);
            values[2] = ThemeUtils.EMPTY_STATE_SET;
            indices[2] = themeAttrColorStateList.getDefaultColor();
        } else {
            values[0] = ThemeUtils.DISABLED_STATE_SET;
            indices[0] = ThemeUtils.getDisabledThemeAttrColor(context, attr.colorSwitchThumbNormal);
            values[1] = ThemeUtils.CHECKED_STATE_SET;
            indices[1] = ThemeUtils.getThemeAttrColor(context, attr.colorControlActivated);
            values[2] = ThemeUtils.EMPTY_STATE_SET;
            indices[2] = ThemeUtils.getThemeAttrColor(context, attr.colorSwitchThumbNormal);
        }

        return new ColorStateList(values, indices);
    }

    private LayerDrawable getRatingBarLayerDrawable(ResourceManagerInternal resourceManagerInternal, Context context, int resources) {
        resources = context.getResources().getDimensionPixelSize(resources);
        Drawable drawable2 = resourceManagerInternal.getDrawable(context, drawable.abc_star_black_48dp);
        Drawable drawable3 = resourceManagerInternal.getDrawable(context, drawable.abc_star_half_black_48dp);
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        if (drawable2 instanceof BitmapDrawable && drawable2.getIntrinsicWidth() == resources && drawable2.getIntrinsicHeight() == resources) {
            bitmapDrawable = (BitmapDrawable)drawable2;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmap = Bitmap.createBitmap(resources, resources, Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            drawable2.setBounds(0, 0, resources, resources);
            drawable2.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmap);
        }

        bitmapDrawable2.setTileModeX(TileMode.REPEAT);
        BitmapDrawable bitmapDrawable3;
        if (drawable3 instanceof BitmapDrawable && drawable3.getIntrinsicWidth() == resources && drawable3.getIntrinsicHeight() == resources) {
            bitmapDrawable3 = (BitmapDrawable)drawable3;
        } else {
            Bitmap bitmap2 = Bitmap.createBitmap(resources, resources, Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmap2);
            drawable3.setBounds(0, 0, resources, resources);
            drawable3.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmap2);
        }

        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    private void setPorterDuffColorFilter(Drawable drawable, int number, Mode mode) {
        Drawable drawable2 = drawable.mutate();
        Mode mode2 = mode;
        if (mode == null) {
            mode2 = AppCompatDrawableManager.access$000();
        }

        drawable2.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(number, mode2));
    }

    public Drawable createDrawableFor(ResourceManagerInternal resourceManagerInternal, Context context, int number) {
        if (number == drawable.abc_cab_background_top_material) {
            return new LayerDrawable(
                new Drawable[]{
                    resourceManagerInternal.getDrawable(context, drawable.abc_cab_background_internal_bg), resourceManagerInternal.getDrawable(context, drawable.abc_cab_background_top_mtrl_alpha)
                }
            );
        } else if (number == drawable.abc_ratingbar_material) {
            return this.getRatingBarLayerDrawable(resourceManagerInternal, context, dimen.abc_star_big);
        } else if (number == drawable.abc_ratingbar_indicator_material) {
            return this.getRatingBarLayerDrawable(resourceManagerInternal, context, dimen.abc_star_medium);
        } else {
            return number == drawable.abc_ratingbar_small_material ? this.getRatingBarLayerDrawable(resourceManagerInternal, context, dimen.abc_star_small) : null;
        }
    }

    public ColorStateList getTintListForDrawableRes(Context context, int number) {
        if (number == drawable.abc_edit_text_material) {
            return AppCompatResources.getColorStateList(context, color.abc_tint_edittext);
        } else if (number == drawable.abc_switch_track_mtrl_alpha) {
            return AppCompatResources.getColorStateList(context, color.abc_tint_switch_track);
        } else if (number == drawable.abc_switch_thumb_material) {
            return this.createSwitchThumbColorStateList(context);
        } else if (number == drawable.abc_btn_default_mtrl_shape) {
            return this.createDefaultButtonColorStateList(context);
        } else if (number == drawable.abc_btn_borderless_material) {
            return this.createBorderlessButtonColorStateList(context);
        } else if (number == drawable.abc_btn_colored_material) {
            return this.createColoredButtonColorStateList(context);
        } else if (number == drawable.abc_spinner_mtrl_am_alpha || number == drawable.abc_spinner_textfield_background_material) {
            return AppCompatResources.getColorStateList(context, color.abc_tint_spinner);
        } else if (this.arrayContains(this.TINT_COLOR_CONTROL_NORMAL, number)) {
            return ThemeUtils.getThemeAttrColorStateList(context, attr.colorControlNormal);
        } else if (this.arrayContains(this.TINT_COLOR_CONTROL_STATE_LIST, number)) {
            return AppCompatResources.getColorStateList(context, color.abc_tint_default);
        } else if (this.arrayContains(this.TINT_CHECKABLE_BUTTON_LIST, number)) {
            return AppCompatResources.getColorStateList(context, color.abc_tint_btn_checkable);
        } else {
            return number == drawable.abc_seekbar_thumb_material ? AppCompatResources.getColorStateList(context, color.abc_tint_seek_thumb) : null;
        }
    }

    public Mode getTintModeForDrawableRes(int number) {
        Mode mode;
        if (number == drawable.abc_switch_thumb_material) {
            mode = Mode.MULTIPLY;
        } else {
            mode = null;
        }

        return mode;
    }

    public boolean tintDrawable(Context context, int number, Drawable drawable2) {
        if (number == drawable.abc_seekbar_track_material) {
            LayerDrawable layerDrawable = (LayerDrawable)drawable2;
            this.setPorterDuffColorFilter(
                layerDrawable.findDrawableByLayerId(16908288), ThemeUtils.getThemeAttrColor(context, attr.colorControlNormal), AppCompatDrawableManager.access$000()
            );
            this.setPorterDuffColorFilter(
                layerDrawable.findDrawableByLayerId(16908303), ThemeUtils.getThemeAttrColor(context, attr.colorControlNormal), AppCompatDrawableManager.access$000()
            );
            this.setPorterDuffColorFilter(
                layerDrawable.findDrawableByLayerId(16908301), ThemeUtils.getThemeAttrColor(context, attr.colorControlActivated), AppCompatDrawableManager.access$000()
            );
            return true;
        } else if (number != drawable.abc_ratingbar_material
            && number != drawable.abc_ratingbar_indicator_material
            && number != drawable.abc_ratingbar_small_material) {
            return false;
        } else {
            LayerDrawable layerDrawable2 = (LayerDrawable)drawable2;
            this.setPorterDuffColorFilter(
                layerDrawable2.findDrawableByLayerId(16908288),
                ThemeUtils.getDisabledThemeAttrColor(context, attr.colorControlNormal),
                AppCompatDrawableManager.access$000()
            );
            this.setPorterDuffColorFilter(
                layerDrawable2.findDrawableByLayerId(16908303), ThemeUtils.getThemeAttrColor(context, attr.colorControlActivated), AppCompatDrawableManager.access$000()
            );
            this.setPorterDuffColorFilter(
                layerDrawable2.findDrawableByLayerId(16908301), ThemeUtils.getThemeAttrColor(context, attr.colorControlActivated), AppCompatDrawableManager.access$000()
            );
            return true;
        }
    }

    public boolean tintDrawableUsingColorFilter(Context context, int number, Drawable drawable2) {
        int number2;
        boolean flag;
        Mode mode;
        label38: {
            Mode mode2;
            label37: {
                mode2 = AppCompatDrawableManager.access$000();
                mode = mode2;
                if (this.arrayContains(this.COLORFILTER_TINT_COLOR_CONTROL_NORMAL, number)) {
                    number2 = attr.colorControlNormal;
                } else {
                    if (!this.arrayContains(this.COLORFILTER_COLOR_CONTROL_ACTIVATED, number)) {
                        if (this.arrayContains(this.COLORFILTER_COLOR_BACKGROUND_MULTIPLY, number)) {
                            mode = Mode.MULTIPLY;
                        } else {
                            if (number == drawable.abc_list_divider_mtrl_alpha) {
                                number = Math.round(40.8F);
                                flag = true;
                                number2 = 16842800;
                                break label38;
                            }

                            if (number != drawable.abc_dialog_material_background) {
                                number2 = 0;
                                flag = false;
                                break label37;
                            }
                        }

                        number = -1;
                        number2 = 16842801;
                        flag = true;
                        break label38;
                    }

                    number2 = attr.colorControlActivated;
                }

                flag = true;
            }

            mode = mode2;
            number = -1;
        }

        if (flag) {
            drawable2 = drawable2.mutate();
            drawable2.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(ThemeUtils.getThemeAttrColor(context, number2), mode));
            if (number != -1) {
                drawable2.setAlpha(number);
            }

            return true;
        } else {
            return false;
        }
    }
}
