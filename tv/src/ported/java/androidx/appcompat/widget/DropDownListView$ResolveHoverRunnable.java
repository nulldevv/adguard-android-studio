package androidx.appcompat.widget;

/** DropDownListView.java */
class DropDownListView$ResolveHoverRunnable implements Runnable {
    final androidx.appcompat.widget.DropDownListView this$0;

    public DropDownListView$ResolveHoverRunnable(androidx.appcompat.widget.DropDownListView dropDownListView) {
        this.this$0 = dropDownListView;
    }

    public void cancel() {
        androidx.appcompat.widget.DropDownListView dropDownListView = this.this$0;
        dropDownListView.mResolveHoverRunnable = null;
        ((android.view.View) dropDownListView).removeCallbacks((Runnable) this);
    }

    public void post() {
        androidx.appcompat.widget.DropDownListView dropDownListView = this.this$0;
        ((android.view.View) dropDownListView).post((Runnable) this);
    }

    public void run() {
        androidx.appcompat.widget.DropDownListView dropDownListView = this.this$0;
        dropDownListView.mResolveHoverRunnable = null;
        dropDownListView.drawableStateChanged();
    }
}
