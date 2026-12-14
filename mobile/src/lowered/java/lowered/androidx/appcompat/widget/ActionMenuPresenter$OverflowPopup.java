package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup */
public final class ActionMenuPresenter$OverflowPopup {
    /** Landroidx/appcompat/widget/ActionMenuPresenter; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActionMenuPresenter;Landroid/content/Context;Landroidx/appcompat/view/menu/MenuBuilder;Landroid/view/View;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0, i5 = 0, iA2 = 0;
        ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup) self).this$0 = arg1;
        i5 = api.androidx.appcompat.R$attr.actionOverflowMenuStyle;
        o0 = self;
        o1 = arg2;
        o2 = arg3;
        o3 = arg4;
        i4 = arg5;
        ((api.androidx.appcompat.view.menu.MenuPopupHelper) o0).$init(o1, o2, o3, i4, i5);
        iA2 = 0x800005;
        ((api.androidx.appcompat.view.menu.MenuPopupHelper) self).setGravity(iA2);
        arg1 = ((api.androidx.appcompat.widget.ActionMenuPresenter) arg1).mPopupPresenterCallback;
        ((api.androidx.appcompat.view.menu.MenuPopupHelper) self).setPresenterCallback(arg1);
        return;
    }

    /** onDismiss()V */
    public static void onDismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup) self).this$0;
                    o0 = api.androidx.appcompat.widget.ActionMenuPresenter.access$000(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup) self).this$0;
                    o0 = api.androidx.appcompat.widget.ActionMenuPresenter.access$100(o0);
                    ((api.androidx.appcompat.view.menu.MenuBuilder) o0).close();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup) self).this$0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.ActionMenuPresenter) o0).mOverflowPopup = o1;
                    ((api.androidx.appcompat.view.menu.MenuPopupHelper) self).$parent$onDismiss();
                    return;
            }
        }
    }
}
