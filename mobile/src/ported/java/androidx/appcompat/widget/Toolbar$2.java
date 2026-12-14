package androidx.appcompat.widget;

/** Toolbar.java */
class Toolbar$2 implements Runnable {
    final androidx.appcompat.widget.Toolbar this$0;

    public Toolbar$2(androidx.appcompat.widget.Toolbar toolbar) {
        this.this$0 = toolbar;
    }

    public void run() {
        androidx.appcompat.widget.Toolbar toolbar = this.this$0;
        toolbar.showOverflowMenu();
    }
}
