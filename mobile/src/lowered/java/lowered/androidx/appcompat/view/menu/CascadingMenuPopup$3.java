package lowered.androidx.appcompat.view.menu;

/** CascadingMenuPopup.java (androidx.appcompat.view.menu.CascadingMenuPopup$3) */
public final class CascadingMenuPopup$3 {
    /** Landroidx/appcompat/view/menu/CascadingMenuPopup; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/view/menu/CascadingMenuPopup;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onItemHoverEnter(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/MenuItem;)V */
    public static void onItemHoverEnter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mSubMenuHoverHandler;
                    i1 = 0;
                    o1 = null;
                    ((api.android.os.Handler) o0).removeCallbacksAndMessages(o1);
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = -1;
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0;
                    o4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o4).mShowingMenus;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o4 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o4).menu;
                    if (arg1 != o4) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i2 = i3;
                case 6:
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    i2 = i2 + 1;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    if (i2 >= i0) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mShowingMenus;
                    o0 = ((api.java.util.List) o0).get(i2);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                case 10:
                    o0 = api.androidx.appcompat.view.menu.CascadingMenuPopup$3$1.$allocate();
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3$1) o0).$init(self, o1, arg2, arg1);
                    l1 = api.android.os.SystemClock.uptimeMillis();
                    l3 = 200L;
                    l1 = l1 + l3;
                    arg2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0;
                    arg2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) arg2).mSubMenuHoverHandler;
                    ((api.android.os.Handler) arg2).postAtTime(o0, arg1, l1);
                    return;
            }
        }
    }

    /** onItemHoverExit(Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/MenuItem;)V */
    public static void onItemHoverExit(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$3) self).this$0;
        arg2 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) arg2).mSubMenuHoverHandler;
        ((api.android.os.Handler) arg2).removeCallbacksAndMessages(arg1);
        return;
    }
}
