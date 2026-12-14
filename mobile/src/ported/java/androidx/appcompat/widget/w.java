package androidx.appcompat.widget;

/** R8$$SyntheticClass */
public final class w implements Runnable {
    public final androidx.appcompat.widget.Toolbar e;

    public w(androidx.appcompat.widget.Toolbar toolbar) {
        this.e = toolbar;
    }

    public final void run() {
        androidx.appcompat.widget.Toolbar toolbar = this.e;
        toolbar.invalidateMenu();
    }
}
