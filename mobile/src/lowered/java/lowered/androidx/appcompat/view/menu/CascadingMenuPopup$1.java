package lowered.androidx.appcompat.view.menu;

/** androidx.appcompat.view.menu.CascadingMenuPopup$1 */
public final class CascadingMenuPopup$1 {
    /** Landroidx/appcompat/view/menu/CascadingMenuPopup; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/view/menu/CascadingMenuPopup;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onGlobalLayout()V */
    public static void onGlobalLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) self).this$0;
                    i0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).isShowing();
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mShowingMenus;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= 0) { block = 10; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mShowingMenus;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o0).window;
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).isModal();
                    if (i0 != 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mShownAnchorView;
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    i0 = ((api.android.view.View) o0).isShown();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) self).this$0;
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).mShowingMenus;
                    o0 = ((api.java.util.List) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.class);
                    o1 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) o1).window;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o1).show();
                    block = 7; continue;
                case 9:
                    o0 = ((api.androidx.appcompat.view.menu.CascadingMenuPopup$1) self).this$0;
                    ((api.androidx.appcompat.view.menu.CascadingMenuPopup) o0).dismiss();
                case 10:
                    return;
            }
        }
    }
}
