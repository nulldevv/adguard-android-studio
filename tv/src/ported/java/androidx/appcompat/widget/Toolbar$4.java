package androidx.appcompat.widget;

/** Toolbar.java */
class Toolbar$4 implements android.view.View.OnClickListener {
    final androidx.appcompat.widget.Toolbar this$0;

    public Toolbar$4(androidx.appcompat.widget.Toolbar toolbar) {
        this.this$0 = toolbar;
    }

    public void onClick(android.view.View view) {
        androidx.appcompat.widget.Toolbar toolbar = this.this$0;
        toolbar.collapseActionView();
    }
}
