package lowered.com.google.android.material.button;

/** MaterialButton.java (com.google.android.material.button.MaterialButton) */
public final class MaterialButton {
    /** [I */
    public static int[] CHECKABLE_STATE_SET;
    /** [I */
    public static int[] CHECKED_STATE_SET;
    public static final int DEF_STYLE_RES = 0;
    public static final int ICON_GRAVITY_END = 3;
    public static final int ICON_GRAVITY_START = 1;
    public static final int ICON_GRAVITY_TEXT_END = 4;
    public static final int ICON_GRAVITY_TEXT_START = 2;
    public static final int ICON_GRAVITY_TEXT_TOP = 32;
    public static final int ICON_GRAVITY_TOP = 16;
    public static final String LOG_TAG = "MaterialButton";
    public String accessibilityClassName;
    public boolean broadcasting;
    public boolean checked;
    /** Landroid/graphics/drawable/Drawable; */
    public Object icon;
    public int iconGravity;
    public int iconLeft;
    public int iconPadding;
    public int iconSize;
    /** Landroid/content/res/ColorStateList; */
    public Object iconTint;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object iconTintMode;
    public int iconTop;
    /** Lcom/google/android/material/button/MaterialButtonHelper; */
    public Object materialButtonHelper;
    /** Ljava/util/LinkedHashSet; */
    public Object onCheckedChangeListeners;
    /** Lcom/google/android/material/button/MaterialButton$OnPressedChangeListener; */
    public Object onPressedChangeListenerInternal;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x101009f;
        o0 = new int[] {i0};
        api.com.google.android.material.button.MaterialButton.CHECKABLE_STATE_SET = o0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.com.google.android.material.button.MaterialButton.CHECKED_STATE_SET = o0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Button;
        api.com.google.android.material.button.MaterialButton.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.button.MaterialButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialButtonStyle;
        ((api.com.google.android.material.button.MaterialButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = api.com.google.android.material.button.MaterialButton.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i6);
                    ((api.androidx.appcompat.widget.AppCompatButton) self).$init(arg1, arg2, arg3);
                    arg1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) arg1).$init();
                    ((api.com.google.android.material.button.MaterialButton) self).onCheckedChangeListeners = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.button.MaterialButton) self).checked = iA1;
                    ((api.com.google.android.material.button.MaterialButton) self).broadcasting = iA1;
                    o7 = ((api.android.view.View) self).getContext();
                    o2 = api.com.google.android.material.R$styleable.MaterialButton;
                    o5 = new int[iA1];
                    o0 = o7;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = i6;
                    o0 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    i1 = api.com.google.android.material.R$styleable.MaterialButton_iconPadding;
                    i1 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i1, iA1);
                    ((api.com.google.android.material.button.MaterialButton) self).iconPadding = i1;
                    i1 = api.com.google.android.material.R$styleable.MaterialButton_iconTintMode;
                    i2 = -1;
                    i1 = ((api.android.content.res.TypedArray) o0).getInt(i1, i2);
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    o1 = api.com.google.android.material.internal.ViewUtils.parseTintMode(i1, o2);
                    ((api.com.google.android.material.button.MaterialButton) self).iconTintMode = o1;
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = api.com.google.android.material.R$styleable.MaterialButton_iconTint;
                    o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o1, o0, i2);
                    ((api.com.google.android.material.button.MaterialButton) self).iconTint = o1;
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = api.com.google.android.material.R$styleable.MaterialButton_icon;
                    o1 = api.com.google.android.material.resources.MaterialResources.getDrawable(o1, o0, i2);
                    ((api.com.google.android.material.button.MaterialButton) self).icon = o1;
                    i1 = api.com.google.android.material.R$styleable.MaterialButton_iconGravity;
                    i2 = 1;
                    i1 = ((api.android.content.res.TypedArray) o0).getInteger(i1, i2);
                    ((api.com.google.android.material.button.MaterialButton) self).iconGravity = i1;
                    i1 = api.com.google.android.material.R$styleable.MaterialButton_iconSize;
                    i1 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i1, iA1);
                    ((api.com.google.android.material.button.MaterialButton) self).iconSize = i1;
                    arg2 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o7, arg2, arg3, i6);
                    arg2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg2).build();
                    oA3 = api.com.google.android.material.button.MaterialButtonHelper.$allocate();
                    ((api.com.google.android.material.button.MaterialButtonHelper) oA3).$init(self, arg2);
                    ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper = oA3;
                    ((api.com.google.android.material.button.MaterialButtonHelper) oA3).loadFromAttributes(o0);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    iA2 = ((api.com.google.android.material.button.MaterialButton) self).iconPadding;
                    ((api.android.widget.TextView) self).setCompoundDrawablePadding(iA2);
                    arg2 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = i2;
                case 2:
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(iA1);
                    return;
            }
        }
    }

    /** getActualTextAlignment()Landroid/text/Layout$Alignment; */
    public static Object getActualTextAlignment(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getTextAlignment();
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 6;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    o0 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                    return o0;
                case 5:
                    o0 = api.android.text.Layout$Alignment.ALIGN_CENTER;
                    return o0;
                case 6:
                    o0 = api.android.text.Layout$Alignment.ALIGN_OPPOSITE;
                    return o0;
                case 7:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).getGravityTextAlignment();
                    return o0;
            }
        }
    }

    /** getGravityTextAlignment()Landroid/text/Layout$Alignment; */
    public static Object getGravityTextAlignment(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.TextView) self).getGravity();
                    i1 = 0x800007;
                    i0 = i0 & i1;
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 5;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i1 = 0x800005;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                    return o0;
                case 4:
                    o0 = api.android.text.Layout$Alignment.ALIGN_OPPOSITE;
                    return o0;
                case 5:
                    o0 = api.android.text.Layout$Alignment.ALIGN_CENTER;
                    return o0;
            }
        }
    }

    /** getTextHeight()I */
    public static int getTextHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.TextView) self).getLineCount();
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) self).getLayout();
                    i0 = ((api.android.text.Layout) o0).getHeight();
                    return i0;
                case 2:
                    o0 = ((api.android.widget.TextView) self).getPaint();
                    o1 = ((api.android.widget.TextView) self).getText();
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                    o2 = ((api.android.widget.TextView) self).getTransformationMethod();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.widget.TextView) self).getTransformationMethod();
                    o1 = ((api.android.text.method.TransformationMethod) o2).getTransformation(o1, self);
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                case 4:
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init();
                    i3 = ((api.java.lang.String) o1).length();
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.Paint) o0).getTextBounds(o1, i4, i3, o2);
                    i0 = ((api.android.graphics.Rect) o2).height();
                    o1 = ((api.android.widget.TextView) self).getLayout();
                    i1 = ((api.android.text.Layout) o1).getHeight();
                    i0 = api.java.lang.Math.min(i0, i1);
                    return i0;
            }
        }
    }

    /** getTextLayoutWidth()I */
    public static int getTextLayoutWidth(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.TextView) self).getLineCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.android.widget.TextView) self).getLayout();
                    i3 = Float.floatToRawIntBits(((api.android.text.Layout) o3).getLineWidth(i2));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3)));
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
                    i0 = (int) Double.longBitsToDouble(l0);
                    return i0;
            }
        }
    }

    /** isIconEnd()Z */
    public static int isIconEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 4;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isIconStart()Z */
    public static int isIconStart(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** isIconTop()Z */
    public static int isIconTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
                    i1 = 16;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 32;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isLayoutRTL()Z */
    public static int isLayoutRTL(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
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

    /** isUsingOriginalBackground()Z */
    public static int isUsingOriginalBackground(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).isBackgroundOverwritten();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** resetIconDrawable()V */
    public static void resetIconDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isIconStart();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(self, o0, o1, o1, o1);
                    block = 6; continue;
                case 2:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isIconEnd();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(self, o1, o1, o0, o1);
                    block = 6; continue;
                case 4:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isIconTop();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(self, o1, o0, o1, o1);
                case 6:
                    return;
            }
        }
    }

    /** updateIcon(Z)V */
    public static void updateIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    i1 = 1;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    ((api.com.google.android.material.button.MaterialButton) self).icon = o0;
                    o2 = ((api.com.google.android.material.button.MaterialButton) self).iconTint;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o2);
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).iconTintMode;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o2, o0);
                case 3:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconSize;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                case 6:
                    i2 = ((api.com.google.android.material.button.MaterialButton) self).iconSize;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    i2 = ((api.android.graphics.drawable.Drawable) o2).getIntrinsicHeight();
                case 9:
                    o3 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    i4 = ((api.com.google.android.material.button.MaterialButton) self).iconLeft;
                    i5 = ((api.com.google.android.material.button.MaterialButton) self).iconTop;
                    i0 = i0 + i4;
                    i2 = i2 + i5;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(i4, i5, i0, i2);
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    ((api.android.graphics.drawable.Drawable) o0).setVisible(i1, arg1);
                case 10:
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.button.MaterialButton) self).resetIconDrawable();
                    return;
                case 12:
                    oA1 = api.androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative(self);
                    i0 = 0;
                    o0 = null;
                    o0 = ((Object[]) oA1)[i0];
                    o1 = ((Object[]) oA1)[i1];
                    i2 = 2;
                    oA1 = ((Object[]) oA1)[i2];
                    i2 = ((api.com.google.android.material.button.MaterialButton) self).isIconStart();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    if (o0 != o2) { block = 18; continue; }
                case 14:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isIconEnd();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    if (oA1 != o0) { block = 18; continue; }
                case 16:
                    arg1 = ((api.com.google.android.material.button.MaterialButton) self).isIconTop();
                    if (arg1 == 0) { block = 19; continue; }
                case 17:
                    oA1 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    if (o1 == oA1) { block = 19; continue; }
                case 18:
                    ((api.com.google.android.material.button.MaterialButton) self).resetIconDrawable();
                case 19:
                    return;
            }
        }
    }

    /** updateIconPosition(II)V */
    public static void updateIconPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    if (o0 == null) { block = 33; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) self).getLayout();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 33; continue;
                case 3:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isIconStart();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 13; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isIconEnd();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.button.MaterialButton) self).isIconTop();
                    if (arg1 == 0) { block = 31; continue; }
                case 7:
                    ((api.com.google.android.material.button.MaterialButton) self).iconLeft = i2;
                    arg1 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
                    i0 = 16;
                    if (arg1 != i0) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.button.MaterialButton) self).iconTop = i2;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(i2);
                    return;
                case 9:
                    arg1 = ((api.com.google.android.material.button.MaterialButton) self).iconSize;
                    if (arg1 != 0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    arg1 = ((api.android.graphics.drawable.Drawable) oA1).getIntrinsicHeight();
                case 11:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).getTextHeight();
                    arg2 = arg2 - i0;
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    arg2 = arg2 - i0;
                    arg2 = arg2 - arg1;
                    arg1 = ((api.com.google.android.material.button.MaterialButton) self).iconPadding;
                    arg2 = arg2 - arg1;
                    arg1 = ((api.android.view.View) self).getPaddingBottom();
                    arg2 = arg2 - arg1;
                    arg2 = arg2 / i1;
                    arg1 = api.java.lang.Math.max(i2, arg2);
                    arg2 = ((api.com.google.android.material.button.MaterialButton) self).iconTop;
                    if (arg2 == arg1) { block = 31; continue; }
                case 12:
                    ((api.com.google.android.material.button.MaterialButton) self).iconTop = arg1;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(i2);
                    block = 31; continue;
                case 13:
                    ((api.com.google.android.material.button.MaterialButton) self).iconTop = i2;
                    oA2 = ((api.com.google.android.material.button.MaterialButton) self).getActualTextAlignment();
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
                    i3 = 1;
                    if (i0 == i3) { block = 32; continue; }
                case 14:
                    i4 = 3;
                    if (i0 == i4) { block = 32; continue; }
                case 15:
                    if (i0 != i1) { block = 17; continue; }
                case 16:
                    o1 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                    if (oA2 == o1) { block = 32; continue; }
                case 17:
                    i1 = 4;
                    if (i0 != i1) { block = 20; continue; }
                case 18:
                    o0 = api.android.text.Layout$Alignment.ALIGN_OPPOSITE;
                    if (oA2 != o0) { block = 20; continue; }
                case 19:
                    block = 32; continue;
                case 20:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconSize;
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                case 22:
                    i4 = ((api.com.google.android.material.button.MaterialButton) self).getTextLayoutWidth();
                    arg1 = arg1 - i4;
                    i4 = api.androidx.core.view.ViewCompat.getPaddingEnd(self);
                    arg1 = arg1 - i4;
                    arg1 = arg1 - i0;
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconPadding;
                    arg1 = arg1 - i0;
                    i0 = api.androidx.core.view.ViewCompat.getPaddingStart(self);
                    arg1 = arg1 - i0;
                    o0 = api.android.text.Layout$Alignment.ALIGN_CENTER;
                    if (oA2 != o0) { block = 24; continue; }
                case 23:
                    arg1 = arg1 / 2;
                case 24:
                    arg2 = ((api.com.google.android.material.button.MaterialButton) self).isLayoutRTL();
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
                    if (i0 != i1) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i3 = i2;
                case 27:
                    if (arg2 == i3) { block = 29; continue; }
                case 28:
                    arg1 = -arg1;
                case 29:
                    arg2 = ((api.com.google.android.material.button.MaterialButton) self).iconLeft;
                    if (arg2 == arg1) { block = 31; continue; }
                case 30:
                    ((api.com.google.android.material.button.MaterialButton) self).iconLeft = arg1;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(i2);
                case 31:
                    return;
                case 32:
                    ((api.com.google.android.material.button.MaterialButton) self).iconLeft = i2;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(i2);
                case 33:
                    return;
            }
        }
    }

    /** addOnCheckedChangeListener(Lcom/google/android/material/button/MaterialButton$OnCheckedChangeListener;)V */
    public static void addOnCheckedChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).onCheckedChangeListeners;
        ((api.java.util.AbstractCollection) o0).add(arg1);
        return;
    }

    /** clearOnCheckedChangeListeners()V */
    public static void clearOnCheckedChangeListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).onCheckedChangeListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** getA11yClassName()Ljava/lang/String; */
    public static Object getA11yClassName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).accessibilityClassName;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).accessibilityClassName;
                    return o0;
                case 2:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isCheckable();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.android.widget.CompoundButton.class;
                    block = 5; continue;
                case 4:
                    o0 = api.android.widget.Button.class;
                case 5:
                    o0 = ((api.java.lang.Class) o0).getName();
                    return o0;
            }
        }
    }

    /** getBackgroundTintList()Landroid/content/res/ColorStateList; */
    public static Object getBackgroundTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).getSupportBackgroundTintList();
        return o0;
    }

    /** getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getBackgroundTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).getSupportBackgroundTintMode();
        return o0;
    }

    /** getCornerRadius()I */
    public static int getCornerRadius(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getCornerRadius();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
        return o0;
    }

    /** getIconGravity()I */
    public static int getIconGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
        return i0;
    }

    /** getIconPadding()I */
    public static int getIconPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.button.MaterialButton) self).iconPadding;
        return i0;
    }

    /** getIconSize()I */
    public static int getIconSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.button.MaterialButton) self).iconSize;
        return i0;
    }

    /** getIconTint()Landroid/content/res/ColorStateList; */
    public static Object getIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).iconTint;
        return o0;
    }

    /** getIconTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getIconTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).iconTintMode;
        return o0;
    }

    /** getInsetBottom()I */
    public static int getInsetBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
        i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getInsetBottom();
        return i0;
    }

    /** getInsetTop()I */
    public static int getInsetTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
        i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getInsetTop();
        return i0;
    }

    /** getRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getRippleColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    o0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getRippleColor();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    o0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getShapeAppearanceModel();
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getStrokeColor()Landroid/content/res/ColorStateList; */
    public static Object getStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    o0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getStrokeColor();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getStrokeWidth()I */
    public static int getStrokeWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getStrokeWidth();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getSupportBackgroundTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportBackgroundTintList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    o0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getSupportBackgroundTintList();
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$getSupportBackgroundTintList();
                    return o0;
            }
        }
    }

    /** getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportBackgroundTintMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    o0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getSupportBackgroundTintMode();
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$getSupportBackgroundTintMode();
                    return o0;
            }
        }
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).isCheckable();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.button.MaterialButton) self).checked;
        return i0;
    }

    /** isToggleCheckedStateOnClick()Z */
    public static int isToggleCheckedStateOnClick(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
        i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).isToggleCheckedStateOnClick();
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
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    o0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getMaterialShapeDrawable();
                    api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self, o0);
                case 2:
                    return;
            }
        }
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + 2;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isCheckable();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.button.MaterialButton.CHECKABLE_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 2:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isChecked();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.button.MaterialButton.CHECKED_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 4:
                    return oA1;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$onInitializeAccessibilityEvent(arg1);
        o0 = ((api.com.google.android.material.button.MaterialButton) self).getA11yClassName();
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setClassName(o0);
        i0 = ((api.com.google.android.material.button.MaterialButton) self).isChecked();
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setChecked(i0);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        o0 = ((api.com.google.android.material.button.MaterialButton) self).getA11yClassName();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
        i0 = ((api.com.google.android.material.button.MaterialButton) self).isCheckable();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setCheckable(i0);
        i0 = ((api.com.google.android.material.button.MaterialButton) self).isChecked();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setChecked(i0);
        i0 = ((api.android.view.View) self).isClickable();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClickable(i0);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
        arg1 = ((api.android.view.View) self).getMeasuredWidth();
        arg2 = ((api.android.view.View) self).getMeasuredHeight();
        ((api.com.google.android.material.button.MaterialButton) self).updateIconPosition(arg1, arg2);
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.button.MaterialButton$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.button.MaterialButton$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    iA1 = ((api.com.google.android.material.button.MaterialButton$SavedState) arg1).checked;
                    ((api.com.google.android.material.button.MaterialButton) self).setChecked(iA1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.button.MaterialButton$SavedState.$allocate();
        ((api.com.google.android.material.button.MaterialButton$SavedState) o1).$init(o0);
        i0 = ((api.com.google.android.material.button.MaterialButton) self).checked;
        ((api.com.google.android.material.button.MaterialButton$SavedState) o1).checked = i0;
        return o1;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$onTextChanged(arg1, arg2, arg3, arg4);
        iA1 = ((api.android.view.View) self).getMeasuredWidth();
        arg2 = ((api.android.view.View) self).getMeasuredHeight();
        ((api.com.google.android.material.button.MaterialButton) self).updateIconPosition(iA1, arg2);
        return;
    }

    /** performClick()Z */
    public static int performClick(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    i0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).isToggleCheckedStateOnClick();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButton) self).toggle();
                case 2:
                    i0 = ((api.android.view.View) self).$parent$performClick();
                    return i0;
            }
        }
    }

    /** refreshDrawableState()V */
    public static void refreshDrawableState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$refreshDrawableState();
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getDrawableState();
                    o1 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    i0 = ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).invalidate();
                case 3:
                    return;
            }
        }
    }

    /** removeOnCheckedChangeListener(Lcom/google/android/material/button/MaterialButton$OnCheckedChangeListener;)V */
    public static void removeOnCheckedChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).onCheckedChangeListeners;
        ((api.java.util.AbstractCollection) o0).remove(arg1);
        return;
    }

    /** setA11yClassName(Ljava/lang/String;)V */
    public static void setA11yClassName(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButton) self).accessibilityClassName = arg1;
        return;
    }

    /** setBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackground(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButton) self).setBackgroundDrawable(arg1);
        return;
    }

    /** setBackgroundColor(I)V */
    public static void setBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setBackgroundColor(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) self).$parent$setBackgroundColor(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getBackground();
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    o0 = "MaterialButton";
                    o1 = "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setBackgroundOverwritten();
                    ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$setBackgroundDrawable(arg1);
                    block = 5; continue;
                case 3:
                    o0 = ((api.android.view.View) self).getBackground();
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).getState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    block = 5; continue;
                case 4:
                    ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$setBackgroundDrawable(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setBackgroundResource(I)V */
    public static void setBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.com.google.android.material.button.MaterialButton) self).setBackgroundDrawable(oA1);
                    return;
            }
        }
    }

    /** setBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButton) self).setSupportBackgroundTintList(arg1);
        return;
    }

    /** setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setBackgroundTintMode(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButton) self).setSupportBackgroundTintMode(arg1);
        return;
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setCheckable(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isCheckable();
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).isEnabled();
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).checked;
                    if (i0 == arg1) { block = 11; continue; }
                case 3:
                    ((api.com.google.android.material.button.MaterialButton) self).checked = arg1;
                    ((api.com.google.android.material.button.MaterialButton) self).refreshDrawableState();
                    oA1 = ((api.android.view.View) self).getParent();
                    arg1 = (oA1 instanceof api.com.google.android.material.button.MaterialButtonToggleGroup ? 1 : 0);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.android.view.View) self).getParent();
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.button.MaterialButtonToggleGroup.class);
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).checked;
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) oA1).onButtonCheckedStateChanged(self, i0);
                case 5:
                    arg1 = ((api.com.google.android.material.button.MaterialButton) self).broadcasting;
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    arg1 = 1;
                    ((api.com.google.android.material.button.MaterialButton) self).broadcasting = arg1;
                    oA1 = ((api.com.google.android.material.button.MaterialButton) self).onCheckedChangeListeners;
                    oA1 = ((api.java.util.AbstractCollection) oA1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.button.MaterialButton$OnCheckedChangeListener.class);
                    i1 = ((api.com.google.android.material.button.MaterialButton) self).checked;
                    ((api.com.google.android.material.button.MaterialButton$OnCheckedChangeListener) o0).onCheckedChanged(self, i1);
                    block = 8; continue;
                case 10:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.button.MaterialButton) self).broadcasting = arg1;
                case 11:
                    return;
            }
        }
    }

    /** setCornerRadius(I)V */
    public static void setCornerRadius(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setCornerRadius(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCornerRadiusResource(I)V */
    public static void setCornerRadiusResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getResources();
                    arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
                    ((api.com.google.android.material.button.MaterialButton) self).setCornerRadius(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    o0 = ((api.com.google.android.material.button.MaterialButtonHelper) o0).getMaterialShapeDrawable();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).icon;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButton) self).icon = arg1;
                    iA1 = 1;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(iA1);
                    iA1 = ((api.android.view.View) self).getMeasuredWidth();
                    i0 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.com.google.android.material.button.MaterialButton) self).updateIconPosition(iA1, i0);
                case 2:
                    return;
            }
        }
    }

    /** setIconGravity(I)V */
    public static void setIconGravity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconGravity;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButton) self).iconGravity = arg1;
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    i0 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.com.google.android.material.button.MaterialButton) self).updateIconPosition(arg1, i0);
                case 2:
                    return;
            }
        }
    }

    /** setIconPadding(I)V */
    public static void setIconPadding(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconPadding;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButton) self).iconPadding = arg1;
                    ((api.android.widget.TextView) self).setCompoundDrawablePadding(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setIconResource(I)V */
    public static void setIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.com.google.android.material.button.MaterialButton) self).setIcon(oA1);
                    return;
            }
        }
    }

    /** setIconSize(I)V */
    public static void setIconSize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).iconSize;
                    if (i0 == arg1) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.button.MaterialButton) self).iconSize = arg1;
                    arg1 = 1;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(arg1);
                case 3:
                    return;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "iconSize cannot be less than 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).iconTint;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButton) self).iconTint = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).iconTintMode;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButton) self).iconTintMode = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.button.MaterialButton) self).updateIcon(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setIconTintResource(I)V */
    public static void setIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.button.MaterialButton) self).setIconTint(oA1);
        return;
    }

    /** setInsetBottom(I)V */
    public static void setInsetBottom(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
        ((api.com.google.android.material.button.MaterialButtonHelper) o0).setInsetBottom(arg1);
        return;
    }

    /** setInsetTop(I)V */
    public static void setInsetTop(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
        ((api.com.google.android.material.button.MaterialButtonHelper) o0).setInsetTop(arg1);
        return;
    }

    /** setInternalBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setInternalBackground(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$setBackgroundDrawable(arg1);
        return;
    }

    /** setOnPressedChangeListenerInternal(Lcom/google/android/material/button/MaterialButton$OnPressedChangeListener;)V */
    public static void setOnPressedChangeListenerInternal(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButton) self).onPressedChangeListenerInternal = arg1;
        return;
    }

    /** setPressed(Z)V */
    public static void setPressed(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).onPressedChangeListenerInternal;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButton$OnPressedChangeListener) o0).onPressedChanged(self, arg1);
                case 2:
                    ((api.android.view.View) self).$parent$setPressed(arg1);
                    return;
            }
        }
    }

    /** setRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setRippleColor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setRippleColorResource(I)V */
    public static void setRippleColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
                    ((api.com.google.android.material.button.MaterialButton) self).setRippleColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setShapeAppearanceModel(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setShouldDrawSurfaceColorStroke(Z)V */
    public static void setShouldDrawSurfaceColorStroke(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setShouldDrawSurfaceColorStroke(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setStrokeColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setStrokeColor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStrokeColorResource(I)V */
    public static void setStrokeColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
                    ((api.com.google.android.material.button.MaterialButton) self).setStrokeColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setStrokeWidth(I)V */
    public static void setStrokeWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setStrokeWidth(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStrokeWidthResource(I)V */
    public static void setStrokeWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getResources();
                    arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
                    ((api.com.google.android.material.button.MaterialButton) self).setStrokeWidth(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setSupportBackgroundTintList(arg1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$setSupportBackgroundTintList(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButton) self).isUsingOriginalBackground();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
                    ((api.com.google.android.material.button.MaterialButtonHelper) o0).setSupportBackgroundTintMode(arg1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatButton) self).$parent$setSupportBackgroundTintMode(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setTextAlignment(I)V */
    public static void setTextAlignment(Object self, int arg1) throws Throwable {
        int i0 = 0;
        ((api.android.view.View) self).$parent$setTextAlignment(arg1);
        arg1 = ((api.android.view.View) self).getMeasuredWidth();
        i0 = ((api.android.view.View) self).getMeasuredHeight();
        ((api.com.google.android.material.button.MaterialButton) self).updateIconPosition(arg1, i0);
        return;
    }

    /** setToggleCheckedStateOnClick(Z)V */
    public static void setToggleCheckedStateOnClick(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButton) self).materialButtonHelper;
        ((api.com.google.android.material.button.MaterialButtonHelper) o0).setToggleCheckedStateOnClick(arg1);
        return;
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.button.MaterialButton) self).checked;
        i0 = i0 ^ 1;
        ((api.com.google.android.material.button.MaterialButton) self).setChecked(i0);
        return;
    }
}
