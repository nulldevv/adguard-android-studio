package androidx.appcompat.app;

/** AlertController.java */
class AlertController$4 implements android.widget.AbsListView.OnScrollListener {
    final androidx.appcompat.app.AlertController this$0;
    final android.view.View val$bottom;
    final android.view.View val$top;

    public AlertController$4(androidx.appcompat.app.AlertController alertController, android.view.View view, android.view.View view2) {
        this.this$0 = alertController;
        this.val$top = view;
        this.val$bottom = view2;
    }

    public void onScroll(android.widget.AbsListView absListView, int value, int value2, int value3) {
        android.view.View view = this.val$top;
        android.view.View view2 = this.val$bottom;
        androidx.appcompat.app.AlertController.manageScrollIndicators((android.view.View) absListView, view, view2);
    }

    public void onScrollStateChanged(android.widget.AbsListView absListView, int value) {

    }
}
