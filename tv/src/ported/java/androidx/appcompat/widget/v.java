package androidx.appcompat.widget;

/** R8$$SyntheticClass */
public final class v implements Runnable {
    public final androidx.appcompat.widget.Toolbar e;

    public v(androidx.appcompat.widget.Toolbar toolbar) {
        this.e = toolbar;
    }

    public final void run() {
        androidx.appcompat.widget.Toolbar toolbar = this.e;
        toolbar.collapseActionView();
    }
}
