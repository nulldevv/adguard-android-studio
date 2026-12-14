package androidx.drawerlayout.widget;

/** DrawerLayout.java */
class DrawerLayout$ViewDragCallback$1 implements Runnable {
    final androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback this$1;

    public DrawerLayout$ViewDragCallback$1(androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback viewDragCallback) {
        this.this$1 = viewDragCallback;
    }

    public void run() {
        androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback viewDragCallback = this.this$1;
        viewDragCallback.peekDrawer();
    }
}
