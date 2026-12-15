package com.google.android.material.dialog;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import android.widget.AdapterView.OnItemSelectedListener;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AlertDialog$Builder;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.attr;
import com.google.android.material.R.style;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialAlertDialogBuilder extends AlertDialog$Builder {
    private static final int DEF_STYLE_ATTR = attr.alertDialogStyle;
    private static final int DEF_STYLE_RES = style.MaterialAlertDialog_MaterialComponents;
    private static final int MATERIAL_ALERT_DIALOG_THEME_OVERLAY = attr.materialAlertDialogTheme;
    private Drawable background;
    private final Rect backgroundInsets;

    public MaterialAlertDialogBuilder(Context context) {
        this(context, 0);
    }

    public MaterialAlertDialogBuilder(Context context, int number) {
        super(createMaterialAlertDialogThemedContext(context), getOverridingThemeResId(context, number));
        Context context2 = this.getContext();
        Theme theme = context2.getTheme();
        number = DEF_STYLE_ATTR;
        int number2 = DEF_STYLE_RES;
        this.backgroundInsets = MaterialDialogs.getDialogBackgroundInsets(context2, number, number2);
        int color = MaterialColors.getColor(context2, attr.colorSurface, this.getClass().getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context2, null, number, number2);
        materialShapeDrawable.initializeElevationOverlay(context2);
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(color));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(16844145, typedValue, true);
        float dimension = typedValue.getDimension(this.getContext().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= 0.0F) {
            materialShapeDrawable.setCornerSize(dimension);
        }

        this.background = materialShapeDrawable;
    }

    private static Context createMaterialAlertDialogThemedContext(Context context) {
        int number = getMaterialAlertDialogThemeOverlay(context);
        context = MaterialThemeOverlay.wrap(context, null, DEF_STYLE_ATTR, DEF_STYLE_RES);
        return (Context)(number == 0 ? context : new ContextThemeWrapper(context, number));
    }

    private static int getMaterialAlertDialogThemeOverlay(Context context) {
        TypedValue typedValue = MaterialAttributes.resolve(context, MATERIAL_ALERT_DIALOG_THEME_OVERLAY);
        return typedValue == null ? 0 : typedValue.data;
    }

    private static int getOverridingThemeResId(Context context, int number) {
        int number2 = number;
        if (number == 0) {
            number2 = getMaterialAlertDialogThemeOverlay(context);
        }

        return number2;
    }

    public AlertDialog create() {
        AlertDialog alertDialog = super.create();
        Window window = alertDialog.getWindow();
        View decorView = window.getDecorView();
        Drawable background = this.background;
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable)background).setElevation(ViewCompat.getElevation(decorView));
        }

        window.setBackgroundDrawable(MaterialDialogs.insetDrawable(this.background, this.backgroundInsets));
        decorView.setOnTouchListener(new InsetDialogOnTouchListener(alertDialog, this.backgroundInsets));
        return alertDialog;
    }

    public Drawable getBackground() {
        return this.background;
    }

    public MaterialAlertDialogBuilder setAdapter(ListAdapter listAdapter, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setAdapter(listAdapter, onClickListener);
    }

    public MaterialAlertDialogBuilder setBackground(Drawable background) {
        this.background = background;
        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetBottom(int number) {
        this.backgroundInsets.bottom = number;
        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetEnd(int number) {
        if (this.getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.backgroundInsets.left = number;
        } else {
            this.backgroundInsets.right = number;
        }

        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetStart(int number) {
        if (this.getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.backgroundInsets.right = number;
        } else {
            this.backgroundInsets.left = number;
        }

        return this;
    }

    public MaterialAlertDialogBuilder setBackgroundInsetTop(int number) {
        this.backgroundInsets.top = number;
        return this;
    }

    public MaterialAlertDialogBuilder setCancelable(boolean flag) {
        return (MaterialAlertDialogBuilder)super.setCancelable(flag);
    }

    public MaterialAlertDialogBuilder setCursor(Cursor cursor, OnClickListener onClickListener, String text) {
        return (MaterialAlertDialogBuilder)super.setCursor(cursor, onClickListener, text);
    }

    public MaterialAlertDialogBuilder setCustomTitle(View view) {
        return (MaterialAlertDialogBuilder)super.setCustomTitle(view);
    }

    public MaterialAlertDialogBuilder setIcon(int number) {
        return (MaterialAlertDialogBuilder)super.setIcon(number);
    }

    public MaterialAlertDialogBuilder setIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder)super.setIcon(drawable);
    }

    public MaterialAlertDialogBuilder setIconAttribute(int number) {
        return (MaterialAlertDialogBuilder)super.setIconAttribute(number);
    }

    public MaterialAlertDialogBuilder setItems(int number, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setItems(number, onClickListener);
    }

    public MaterialAlertDialogBuilder setItems(CharSequence[] values, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setItems(values, onClickListener);
    }

    public MaterialAlertDialogBuilder setMessage(int number) {
        return (MaterialAlertDialogBuilder)super.setMessage(number);
    }

    public MaterialAlertDialogBuilder setMessage(CharSequence charSequence) {
        return (MaterialAlertDialogBuilder)super.setMessage(charSequence);
    }

    public MaterialAlertDialogBuilder setMultiChoiceItems(int number, boolean[] values, OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (MaterialAlertDialogBuilder)super.setMultiChoiceItems(number, values, onMultiChoiceClickListener);
    }

    public MaterialAlertDialogBuilder setMultiChoiceItems(Cursor cursor, String text, String text2, OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (MaterialAlertDialogBuilder)super.setMultiChoiceItems(cursor, text, text2, onMultiChoiceClickListener);
    }

    public MaterialAlertDialogBuilder setMultiChoiceItems(CharSequence[] values, boolean[] values2, OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (MaterialAlertDialogBuilder)super.setMultiChoiceItems(values, values2, onMultiChoiceClickListener);
    }

    public MaterialAlertDialogBuilder setNegativeButton(int number, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setNegativeButton(number, onClickListener);
    }

    public MaterialAlertDialogBuilder setNegativeButton(CharSequence charSequence, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setNegativeButton(charSequence, onClickListener);
    }

    public MaterialAlertDialogBuilder setNegativeButtonIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder)super.setNegativeButtonIcon(drawable);
    }

    public MaterialAlertDialogBuilder setNeutralButton(int number, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setNeutralButton(number, onClickListener);
    }

    public MaterialAlertDialogBuilder setNeutralButton(CharSequence charSequence, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setNeutralButton(charSequence, onClickListener);
    }

    public MaterialAlertDialogBuilder setNeutralButtonIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder)super.setNeutralButtonIcon(drawable);
    }

    public MaterialAlertDialogBuilder setOnCancelListener(OnCancelListener onCancelListener) {
        return (MaterialAlertDialogBuilder)super.setOnCancelListener(onCancelListener);
    }

    public MaterialAlertDialogBuilder setOnDismissListener(OnDismissListener onDismissListener) {
        return (MaterialAlertDialogBuilder)super.setOnDismissListener(onDismissListener);
    }

    public MaterialAlertDialogBuilder setOnItemSelectedListener(OnItemSelectedListener onItemSelectedListener) {
        return (MaterialAlertDialogBuilder)super.setOnItemSelectedListener(onItemSelectedListener);
    }

    public MaterialAlertDialogBuilder setOnKeyListener(OnKeyListener onKeyListener) {
        return (MaterialAlertDialogBuilder)super.setOnKeyListener(onKeyListener);
    }

    public MaterialAlertDialogBuilder setPositiveButton(int number, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setPositiveButton(number, onClickListener);
    }

    public MaterialAlertDialogBuilder setPositiveButton(CharSequence charSequence, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setPositiveButton(charSequence, onClickListener);
    }

    public MaterialAlertDialogBuilder setPositiveButtonIcon(Drawable drawable) {
        return (MaterialAlertDialogBuilder)super.setPositiveButtonIcon(drawable);
    }

    public MaterialAlertDialogBuilder setSingleChoiceItems(int number, int number2, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(number, number2, onClickListener);
    }

    public MaterialAlertDialogBuilder setSingleChoiceItems(Cursor cursor, int number, String text, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(cursor, number, text, onClickListener);
    }

    public MaterialAlertDialogBuilder setSingleChoiceItems(ListAdapter listAdapter, int number, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(listAdapter, number, onClickListener);
    }

    public MaterialAlertDialogBuilder setSingleChoiceItems(CharSequence[] values, int number, OnClickListener onClickListener) {
        return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(values, number, onClickListener);
    }

    public MaterialAlertDialogBuilder setTitle(int number) {
        return (MaterialAlertDialogBuilder)super.setTitle(number);
    }

    public MaterialAlertDialogBuilder setTitle(CharSequence charSequence) {
        return (MaterialAlertDialogBuilder)super.setTitle(charSequence);
    }

    public MaterialAlertDialogBuilder setView(int number) {
        return (MaterialAlertDialogBuilder)super.setView(number);
    }

    public MaterialAlertDialogBuilder setView(View view) {
        return (MaterialAlertDialogBuilder)super.setView(view);
    }
}
