package lowered.com.google.android.material.internal;

/** ToolbarUtils.java (com.google.android.material.internal.ToolbarUtils) */
public final class ToolbarUtils {
    /** Ljava/util/Comparator; */
    public static Object VIEW_TOP_COMPARATOR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.ToolbarUtils$1.$allocate();
        ((api.com.google.android.material.internal.ToolbarUtils$1) o0).$init();
        api.com.google.android.material.internal.ToolbarUtils.VIEW_TOP_COMPARATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getActionMenuItemView(Landroidx/appcompat/widget/Toolbar;I)Landroidx/appcompat/view/menu/ActionMenuItemView; */
    public static Object getActionMenuItemView(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuView(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 >= i1) { block = 7; continue; }
                case 3:
                    o1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    i2 = (o1 instanceof api.androidx.appcompat.view.menu.ActionMenuItemView ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.ActionMenuItemView.class);
                    o2 = ((api.androidx.appcompat.view.menu.ActionMenuItemView) o1).getItemData();
                    i2 = ((api.androidx.appcompat.view.menu.MenuItemImpl) o2).getItemId();
                    if (i2 != arg2) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getActionMenuView(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView; */
    public static Object getActionMenuView(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    i2 = (o1 instanceof api.androidx.appcompat.widget.ActionMenuView ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.ActionMenuView.class);
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getImageView(Landroidx/appcompat/widget/Toolbar;Landroid/graphics/drawable/Drawable;)Landroid/widget/ImageView; */
    public static Object getImageView(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i1 >= i2) { block = 10; continue; }
                case 4:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    i3 = (o2 instanceof api.android.widget.ImageView ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    o3 = ((api.android.widget.ImageView) o2).getDrawable();
                    if (o3 == null) { block = 9; continue; }
                case 6:
                    o4 = ((api.android.graphics.drawable.Drawable) o3).getConstantState();
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    o3 = ((api.android.graphics.drawable.Drawable) o3).getConstantState();
                    o4 = ((api.android.graphics.drawable.Drawable) arg2).getConstantState();
                    i3 = ((api.java.lang.Object) o3).$equals(o4);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** getLogoImageView(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageView; */
    public static Object getLogoImageView(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).getLogo();
        arg1 = api.com.google.android.material.internal.ToolbarUtils.getImageView(arg1, o0);
        return arg1;
    }

    /** getNavigationIconButton(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton; */
    public static Object getNavigationIconButton(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).getNavigationIcon();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i2 >= i3) { block = 8; continue; }
                case 4:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    i4 = (o3 instanceof api.android.widget.ImageButton ? 1 : 0);
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ImageButton.class);
                    o4 = ((api.android.widget.ImageView) o3).getDrawable();
                    if (o4 != o0) { block = 7; continue; }
                case 6:
                    return o3;
                case 7:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** getSecondaryActionMenuItemView(Landroidx/appcompat/widget/Toolbar;)Landroid/view/View; */
    public static Object getSecondaryActionMenuItemView(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuView(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 1;
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    return arg1;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getSubtitleTextView(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/TextView; */
    public static Object getSubtitleTextView(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).getSubtitle();
                    arg1 = api.com.google.android.material.internal.ToolbarUtils.getTextViewsWithText(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.internal.ToolbarUtils.VIEW_TOP_COMPARATOR;
                    arg1 = api.java.util.Collections.max(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                case 3:
                    return arg1;
            }
        }
    }

    /** getTextViewsWithText(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;)Ljava/util/List; */
    public static Object getTextViewsWithText(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    i3 = (o2 instanceof api.android.widget.TextView ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    o3 = ((api.android.widget.TextView) o2).getText();
                    i3 = api.android.text.TextUtils.$equals(o3, arg2);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.List) o0).add(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** getTitleTextView(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/TextView; */
    public static Object getTitleTextView(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.Toolbar) arg1).getTitle();
                    arg1 = api.com.google.android.material.internal.ToolbarUtils.getTextViewsWithText(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.internal.ToolbarUtils.VIEW_TOP_COMPARATOR;
                    arg1 = api.java.util.Collections.min(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                case 3:
                    return arg1;
            }
        }
    }
}
