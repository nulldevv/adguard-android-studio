package androidx.appcompat.widget;

/** ActionBarContextView.java */
class ActionBarContextView$1 implements android.view.View.OnClickListener {
    final androidx.appcompat.widget.ActionBarContextView this$0;
    final androidx.appcompat.view.ActionMode val$mode;

    public ActionBarContextView$1(androidx.appcompat.widget.ActionBarContextView actionBarContextView, androidx.appcompat.view.ActionMode actionMode) {
        this.this$0 = actionBarContextView;
        this.val$mode = actionMode;
    }

    public void onClick(android.view.View view) {
        androidx.appcompat.view.ActionMode actionMode = this.val$mode;
        actionMode.finish();
    }
}
