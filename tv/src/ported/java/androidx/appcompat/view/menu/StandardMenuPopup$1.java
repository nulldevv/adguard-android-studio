package androidx.appcompat.view.menu;

/** StandardMenuPopup.java */
class StandardMenuPopup$1 implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    final androidx.appcompat.view.menu.StandardMenuPopup this$0;

    public StandardMenuPopup$1(androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup) {
        this.this$0 = standardMenuPopup;
    }

    public void onGlobalLayout() {
        androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup = this.this$0;
        boolean flag = standardMenuPopup.isShowing();
        if (!flag) {
            return;
        }
        androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup2 = this.this$0;
        androidx.appcompat.widget.MenuPopupWindow menuPopupWindow = standardMenuPopup2.mPopup;
        boolean flag2 = ((androidx.appcompat.widget.ListPopupWindow) menuPopupWindow).isModal();
        if (flag2) {
            return;
        }
        androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup3 = this.this$0;
        android.view.View view = standardMenuPopup3.mShownAnchorView;
        if (view == null) {
            androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup4 = this.this$0;
            standardMenuPopup4.dismiss();
            return;
        }
        boolean flag3 = view.isShown();
        if (flag3) {
            androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup5 = this.this$0;
            androidx.appcompat.widget.MenuPopupWindow menuPopupWindow2 = standardMenuPopup5.mPopup;
            ((androidx.appcompat.widget.ListPopupWindow) menuPopupWindow2).show();
            return;
        }
        androidx.appcompat.view.menu.StandardMenuPopup standardMenuPopup6 = this.this$0;
        standardMenuPopup6.dismiss();
    }
}
