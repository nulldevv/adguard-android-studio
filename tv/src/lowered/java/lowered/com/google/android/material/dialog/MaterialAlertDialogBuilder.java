package lowered.com.google.android.material.dialog;

/** com.google.android.material.dialog.MaterialAlertDialogBuilder */
public final class MaterialAlertDialogBuilder {
    public static int DEF_STYLE_ATTR;
    public static int DEF_STYLE_RES;
    public static int MATERIAL_ALERT_DIALOG_THEME_OVERLAY;
    /** Landroid/graphics/drawable/Drawable; */
    public Object background;
    /** Landroid/graphics/Rect; */
    public Object backgroundInsets;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.alertDialogStyle;
        api.com.google.android.material.dialog.MaterialAlertDialogBuilder.DEF_STYLE_ATTR = i0;
        i0 = api.com.google.android.material.R$style.MaterialAlertDialog_MaterialComponents;
        api.com.google.android.material.dialog.MaterialAlertDialogBuilder.DEF_STYLE_RES = i0;
        i0 = api.com.google.android.material.R$attr.materialAlertDialogTheme;
        api.com.google.android.material.dialog.MaterialAlertDialogBuilder.MATERIAL_ALERT_DIALOG_THEME_OVERLAY = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.createMaterialAlertDialogThemedContext(arg1);
                    iA1 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.getOverridingThemeResId(arg1, arg2);
                    ((api.androidx.appcompat.app.AlertDialog$Builder) self).$init(o0, iA1);
                    arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).getContext();
                    oA2 = ((api.android.content.Context) arg1).getTheme();
                    i0 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.DEF_STYLE_ATTR;
                    i1 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.DEF_STYLE_RES;
                    o2 = api.com.google.android.material.dialog.MaterialDialogs.getDialogBackgroundInsets(arg1, i0, i1);
                    ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets = o2;
                    i2 = api.com.google.android.material.R$attr.colorSurface;
                    o3 = ((api.java.lang.Object) self).$getClass();
                    o3 = ((api.java.lang.Class) o3).getCanonicalName();
                    i2 = api.com.google.android.material.color.MaterialColors.getColor(arg1, i2, o3);
                    o3 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o3).$init(arg1, o4, i0, i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o3).initializeElevationOverlay(arg1);
                    arg1 = api.android.content.res.ColorStateList.valueOf(i2);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o3).setFillColor(arg1);
                    arg1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) arg1).$init();
                    i0 = 0x1010571;
                    i1 = 1;
                    ((api.android.content.res.Resources$Theme) oA2).resolveAttribute(i0, arg1, i1);
                    oA2 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).getContext();
                    oA2 = ((api.android.content.Context) oA2).getResources();
                    oA2 = ((api.android.content.res.Resources) oA2).getDisplayMetrics();
                    arg2 = Float.floatToRawIntBits(((api.android.util.TypedValue) arg1).getDimension(oA2));
                    iA1 = ((api.android.util.TypedValue) arg1).type;
                    i0 = 5;
                    if (iA1 != i0) { block = 3; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(iA1));
                    if (iA1 < 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o3).setCornerSize(Float.intBitsToFloat(arg2));
                case 3:
                    ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).background = o3;
                    return;
            }
        }
    }

    /** createMaterialAlertDialogThemedContext(Landroid/content/Context;)Landroid/content/Context; */
    public static Object createMaterialAlertDialogThemedContext(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.getMaterialAlertDialogThemeOverlay(arg1);
                    i1 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.DEF_STYLE_ATTR;
                    i2 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.DEF_STYLE_RES;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, o3, i1, i2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o1).$init(arg1, i0);
                    return o1;
            }
        }
    }

    /** getMaterialAlertDialogThemeOverlay(Landroid/content/Context;)I */
    public static int getMaterialAlertDialogThemeOverlay(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.MATERIAL_ALERT_DIALOG_THEME_OVERLAY;
                    arg1 = api.com.google.android.material.resources.MaterialAttributes.resolve(arg1, i0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    iA0 = ((api.android.util.TypedValue) arg1).data;
                    return iA0;
            }
        }
    }

    /** getOverridingThemeResId(Landroid/content/Context;I)I */
    public static int getOverridingThemeResId(Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.google.android.material.dialog.MaterialAlertDialogBuilder.getMaterialAlertDialogThemeOverlay(arg1);
                case 2:
                    return arg2;
            }
        }
    }

    /** create()Landroidx/appcompat/app/AlertDialog; */
    public static Object create(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$create();
                    o1 = ((api.android.app.Dialog) o0).getWindow();
                    o2 = ((api.android.view.Window) o1).getDecorView();
                    o3 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).background;
                    i4 = (o3 instanceof api.com.google.android.material.shape.MaterialShapeDrawable ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.shape.MaterialShapeDrawable.class);
                    i4 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o2));
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o3).setElevation(Float.intBitsToFloat(i4));
                case 2:
                    o3 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).background;
                    o4 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
                    o3 = api.com.google.android.material.dialog.MaterialDialogs.insetDrawable(o3, o4);
                    ((api.android.view.Window) o1).setBackgroundDrawable(o3);
                    o1 = api.com.google.android.material.dialog.InsetDialogOnTouchListener.$allocate();
                    o3 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
                    ((api.com.google.android.material.dialog.InsetDialogOnTouchListener) o1).$init(o0, o3);
                    ((api.android.view.View) o2).setOnTouchListener(o1);
                    return o0;
            }
        }
    }

    /** getBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).background;
        return o0;
    }

    /** setAdapter(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setAdapter(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setAdapter(arg1, arg2);
        return arg1;
    }

    /** setAdapter(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setAdapter$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setAdapter(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setBackground(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setBackground(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).background = arg1;
        return self;
    }

    /** setBackgroundInsetBottom(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setBackgroundInsetBottom(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
        ((api.android.graphics.Rect) o0).bottom = arg1;
        return self;
    }

    /** setBackgroundInsetEnd(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setBackgroundInsetEnd(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) o0).getLayoutDirection();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
                    ((api.android.graphics.Rect) o0).left = arg1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
                    ((api.android.graphics.Rect) o0).right = arg1;
                case 3:
                    return self;
            }
        }
    }

    /** setBackgroundInsetStart(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setBackgroundInsetStart(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i0 = ((api.android.content.res.Configuration) o0).getLayoutDirection();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
                    ((api.android.graphics.Rect) o0).right = arg1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
                    ((api.android.graphics.Rect) o0).left = arg1;
                case 3:
                    return self;
            }
        }
    }

    /** setBackgroundInsetTop(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setBackgroundInsetTop(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).backgroundInsets;
        ((api.android.graphics.Rect) o0).top = arg1;
        return self;
    }

    /** setCancelable(Z)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setCancelable(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setCancelable(arg1);
        return oA1;
    }

    /** setCancelable(Z)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setCancelable$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setCancelable(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setCursor(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setCursor(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setCursor(arg1, arg2, arg3);
        return arg1;
    }

    /** setCursor(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setCursor$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setCursor(arg1, arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setCustomTitle(Landroid/view/View;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setCustomTitle(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setCustomTitle(arg1);
        return arg1;
    }

    /** setCustomTitle(Landroid/view/View;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setCustomTitle$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setCustomTitle(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setIcon(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setIcon(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setIcon(arg1);
        return oA1;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setIcon$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setIcon(arg1);
        return arg1;
    }

    /** setIcon(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setIcon$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setIcon(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setIcon$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setIcon(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setIconAttribute(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setIconAttribute(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setIconAttribute(arg1);
        return oA1;
    }

    /** setIconAttribute(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setIconAttribute$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setIconAttribute(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setItems(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setItems(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setItems(arg1, arg2);
        return oA1;
    }

    /** setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setItems$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setItems(arg1, arg2);
        return arg1;
    }

    /** setItems(ILandroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setItems$3(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setItems(arg1, arg2);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setItems$4(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setItems(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setMessage(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMessage(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setMessage(arg1);
        return oA1;
    }

    /** setMessage(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMessage$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setMessage(arg1);
        return arg1;
    }

    /** setMessage(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setMessage$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setMessage(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setMessage(Ljava/lang/CharSequence;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setMessage$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setMessage(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setMultiChoiceItems(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMultiChoiceItems(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setMultiChoiceItems(arg1, arg2, arg3);
        return oA1;
    }

    /** setMultiChoiceItems(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMultiChoiceItems$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setMultiChoiceItems(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** setMultiChoiceItems([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMultiChoiceItems$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setMultiChoiceItems(arg1, arg2, arg3);
        return arg1;
    }

    /** setMultiChoiceItems(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setMultiChoiceItems$4(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setMultiChoiceItems(arg1, arg2, arg3);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setMultiChoiceItems(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setMultiChoiceItems$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setMultiChoiceItems(arg1, arg2, arg3, arg4);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setMultiChoiceItems([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setMultiChoiceItems$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setMultiChoiceItems(arg1, arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNegativeButton(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setNegativeButton(arg1, arg2);
        return oA1;
    }

    /** setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNegativeButton$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setNegativeButton(arg1, arg2);
        return arg1;
    }

    /** setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setNegativeButton$3(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setNegativeButton(arg1, arg2);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setNegativeButton$4(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setNegativeButton(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setNegativeButtonIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNegativeButtonIcon(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setNegativeButtonIcon(arg1);
        return arg1;
    }

    /** setNegativeButtonIcon(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setNegativeButtonIcon$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setNegativeButtonIcon(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNeutralButton(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setNeutralButton(arg1, arg2);
        return oA1;
    }

    /** setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNeutralButton$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setNeutralButton(arg1, arg2);
        return arg1;
    }

    /** setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setNeutralButton$3(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setNeutralButton(arg1, arg2);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setNeutralButton$4(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setNeutralButton(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setNeutralButtonIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNeutralButtonIcon(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setNeutralButtonIcon(arg1);
        return arg1;
    }

    /** setNeutralButtonIcon(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setNeutralButtonIcon$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setNeutralButtonIcon(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnCancelListener(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setOnCancelListener(arg1);
        return arg1;
    }

    /** setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setOnCancelListener$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setOnCancelListener(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnDismissListener(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setOnDismissListener(arg1);
        return arg1;
    }

    /** setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setOnDismissListener$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setOnDismissListener(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnItemSelectedListener(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setOnItemSelectedListener(arg1);
        return arg1;
    }

    /** setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setOnItemSelectedListener$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setOnItemSelectedListener(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnKeyListener(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setOnKeyListener(arg1);
        return arg1;
    }

    /** setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setOnKeyListener$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setOnKeyListener(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setPositiveButton(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setPositiveButton(arg1, arg2);
        return oA1;
    }

    /** setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setPositiveButton$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setPositiveButton(arg1, arg2);
        return arg1;
    }

    /** setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setPositiveButton$3(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setPositiveButton(arg1, arg2);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setPositiveButton$4(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setPositiveButton(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setPositiveButtonIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setPositiveButtonIcon(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setPositiveButtonIcon(arg1);
        return arg1;
    }

    /** setPositiveButtonIcon(Landroid/graphics/drawable/Drawable;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setPositiveButtonIcon$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setPositiveButtonIcon(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setSingleChoiceItems(IILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setSingleChoiceItems(arg1, arg2, arg3);
        return oA1;
    }

    /** setSingleChoiceItems(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems$2(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setSingleChoiceItems(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** setSingleChoiceItems(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setSingleChoiceItems(arg1, arg2, arg3);
        return arg1;
    }

    /** setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems$4(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setSingleChoiceItems$2(arg1, arg2, arg3);
        return arg1;
    }

    /** setSingleChoiceItems(IILandroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setSingleChoiceItems$5(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setSingleChoiceItems(arg1, arg2, arg3);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setSingleChoiceItems(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setSingleChoiceItems$6(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setSingleChoiceItems(arg1, arg2, arg3, arg4);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setSingleChoiceItems(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setSingleChoiceItems$7(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setSingleChoiceItems(arg1, arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setSingleChoiceItems$8(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setSingleChoiceItems$2(arg1, arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setTitle(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setTitle(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setTitle(arg1);
        return oA1;
    }

    /** setTitle(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setTitle$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setTitle(arg1);
        return arg1;
    }

    /** setTitle(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setTitle$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setTitle(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setTitle(Ljava/lang/CharSequence;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setTitle$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setTitle(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }

    /** setView(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setView(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setView(arg1);
        return oA1;
    }

    /** setView(Landroid/view/View;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setView$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.dialog.MaterialAlertDialogBuilder) self).setView(arg1);
        return arg1;
    }

    /** setView(I)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setView$3(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setView(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return oA1;
    }

    /** setView(Landroid/view/View;)Lcom/google/android/material/dialog/MaterialAlertDialogBuilder; */
    public static Object setView$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).$parent$setView(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.dialog.MaterialAlertDialogBuilder.class);
        return arg1;
    }
}
