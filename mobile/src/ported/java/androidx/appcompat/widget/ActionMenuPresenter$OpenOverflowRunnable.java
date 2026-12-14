package androidx.appcompat.widget;

/** ActionMenuPresenter.java */
class ActionMenuPresenter$OpenOverflowRunnable implements Runnable {
    private androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup mPopup;
    final androidx.appcompat.widget.ActionMenuPresenter this$0;

    public ActionMenuPresenter$OpenOverflowRunnable(androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter, androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup overflowPopup) {
        this.this$0 = actionMenuPresenter;
        this.mPopup = overflowPopup;
    }

    public void run() {
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = androidx.appcompat.widget.ActionMenuPresenter.access$400(actionMenuPresenter);
        if (menuBuilder == null) {
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter2 = this.this$0;
            androidx.appcompat.view.menu.MenuView menuView = androidx.appcompat.widget.ActionMenuPresenter.access$600(actionMenuPresenter2);
            android.view.View view = (android.view.View) menuView;
            if (view == null) {
                androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter3 = this.this$0;
                actionMenuPresenter3.mPostedOpenRunnable = null;
                return;
            }
            android.os.IBinder iBinder = view.getWindowToken();
            if (iBinder == null) {
                androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter4 = this.this$0;
                actionMenuPresenter4.mPostedOpenRunnable = null;
                return;
            }
            androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup overflowPopup = this.mPopup;
            boolean flag = ((androidx.appcompat.view.menu.MenuPopupHelper) overflowPopup).tryShow();
            if (!flag) {
                androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter5 = this.this$0;
                actionMenuPresenter5.mPostedOpenRunnable = null;
                return;
            }
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter6 = this.this$0;
            androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup overflowPopup2 = this.mPopup;
            actionMenuPresenter6.mOverflowPopup = overflowPopup2;
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter7 = this.this$0;
            actionMenuPresenter7.mPostedOpenRunnable = null;
            return;
        }
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter8 = this.this$0;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = androidx.appcompat.widget.ActionMenuPresenter.access$500(actionMenuPresenter8);
        menuBuilder2.changeMenuMode();
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter9 = this.this$0;
        androidx.appcompat.view.menu.MenuView menuView2 = androidx.appcompat.widget.ActionMenuPresenter.access$600(actionMenuPresenter9);
        android.view.View view2 = (android.view.View) menuView2;
        if (view2 == null) {
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter10 = this.this$0;
            actionMenuPresenter10.mPostedOpenRunnable = null;
            return;
        }
        android.os.IBinder iBinder2 = view2.getWindowToken();
        if (iBinder2 == null) {
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter11 = this.this$0;
            actionMenuPresenter11.mPostedOpenRunnable = null;
            return;
        }
        androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup overflowPopup3 = this.mPopup;
        boolean flag2 = ((androidx.appcompat.view.menu.MenuPopupHelper) overflowPopup3).tryShow();
        if (!flag2) {
            androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter12 = this.this$0;
            actionMenuPresenter12.mPostedOpenRunnable = null;
            return;
        }
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter13 = this.this$0;
        androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup overflowPopup4 = this.mPopup;
        actionMenuPresenter13.mOverflowPopup = overflowPopup4;
        androidx.appcompat.widget.ActionMenuPresenter actionMenuPresenter14 = this.this$0;
        actionMenuPresenter14.mPostedOpenRunnable = null;
    }
}
