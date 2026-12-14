package androidx.appcompat.app;

/** AlertController.java */
class AlertController$5 implements Runnable {
    final androidx.appcompat.app.AlertController this$0;
    final android.view.View val$bottom;
    final android.view.View val$top;

    public AlertController$5(androidx.appcompat.app.AlertController alertController, android.view.View view, android.view.View view2) {
        this.this$0 = alertController;
        this.val$top = view;
        this.val$bottom = view2;
    }

    public void run() {
        androidx.appcompat.app.AlertController alertController = this.this$0;
        android.widget.ListView listView = alertController.mListView;
        android.view.View view = this.val$top;
        android.view.View view2 = this.val$bottom;
        androidx.appcompat.app.AlertController.manageScrollIndicators((android.view.View) listView, view, view2);
    }
}
