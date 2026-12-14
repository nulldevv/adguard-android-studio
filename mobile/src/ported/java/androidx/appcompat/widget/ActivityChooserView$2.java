package androidx.appcompat.widget;

/** ActivityChooserView.java */
class ActivityChooserView$2 implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    final androidx.appcompat.widget.ActivityChooserView this$0;

    public ActivityChooserView$2(androidx.appcompat.widget.ActivityChooserView activityChooserView) {
        this.this$0 = activityChooserView;
    }

    public void onGlobalLayout() {
        androidx.appcompat.widget.ActivityChooserView activityChooserView = this.this$0;
        boolean flag = activityChooserView.isShowingPopup();
        if (!flag) {
            return;
        }
        androidx.appcompat.widget.ActivityChooserView activityChooserView2 = this.this$0;
        boolean flag2 = ((android.view.View) activityChooserView2).isShown();
        if (flag2) {
            androidx.appcompat.widget.ActivityChooserView activityChooserView3 = this.this$0;
            androidx.appcompat.widget.ListPopupWindow listPopupWindow = activityChooserView3.getListPopupWindow();
            listPopupWindow.show();
            androidx.appcompat.widget.ActivityChooserView activityChooserView4 = this.this$0;
            androidx.core.view.ActionProvider actionProvider = activityChooserView4.mProvider;
            if (actionProvider == null) {
                return;
            }
            actionProvider.subUiVisibilityChanged(true);
            return;
        }
        androidx.appcompat.widget.ActivityChooserView activityChooserView5 = this.this$0;
        androidx.appcompat.widget.ListPopupWindow listPopupWindow2 = activityChooserView5.getListPopupWindow();
        listPopupWindow2.dismiss();
    }
}
