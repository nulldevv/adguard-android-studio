package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.ExpandedMenuView */
public final class ExpandedMenuView {
    /** [I */
    public static int[] TINT_ATTRS;
    public int mAnimations;
    /** Landroidx/appcompat/view/menu/MenuBuilder; */
    public Object mMenu;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0x10100d4;
        i1 = 0x1010129;
        o0 = new int[] {i0, i1};
        api.androidx.appcompat.view.menu.ExpandedMenuView.TINT_ATTRS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 0x1010074;
        ((api.androidx.appcompat.view.menu.ExpandedMenuView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.ListView) self).$init(arg1, arg2);
                    ((api.android.widget.AdapterView) self).setOnItemClickListener(self);
                    o0 = api.androidx.appcompat.view.menu.ExpandedMenuView.TINT_ATTRS;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o0, arg3, i1);
                    iA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i1);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(i1);
                    ((api.android.view.View) self).setBackgroundDrawable(arg2);
                case 2:
                    iA2 = 1;
                    arg3 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(iA2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(iA2);
                    ((api.android.widget.ListView) self).setDivider(arg2);
                case 4:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** getWindowAnimations()I */
    public static int getWindowAnimations(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.menu.ExpandedMenuView) self).mAnimations;
        return i0;
    }

    /** initialize(Landroidx/appcompat/view/menu/MenuBuilder;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.ExpandedMenuView) self).mMenu = arg1;
        return;
    }

    /** invokeItem(Landroidx/appcompat/view/menu/MenuItemImpl;)Z */
    public static int invokeItem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.androidx.appcompat.view.menu.ExpandedMenuView) self).mMenu;
        i1 = 0;
        o1 = null;
        iA1 = ((api.androidx.appcompat.view.menu.MenuBuilder) o0).performItemAction(arg1, i1);
        return iA1;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.widget.ListView) self).$parent$onDetachedFromWindow();
        i0 = 0;
        o0 = null;
        ((api.android.view.ViewGroup) self).setChildrenDrawingCacheEnabled(i0);
        return;
    }

    /** onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V */
    public static void onItemClick(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        arg1 = ((api.android.widget.ListView) self).getAdapter();
        arg1 = ((api.android.widget.Adapter) arg1).getItem(arg3);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.view.menu.MenuItemImpl.class);
        ((api.androidx.appcompat.view.menu.ExpandedMenuView) self).invokeItem(arg1);
        return;
    }
}
