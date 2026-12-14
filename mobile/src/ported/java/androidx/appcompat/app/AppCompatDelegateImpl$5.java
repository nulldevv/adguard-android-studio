package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$5 implements androidx.appcompat.widget.ContentFrameLayout$OnAttachListener {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$5(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public void onAttachedFromWindow() {

    }

    public void onDetachedFromWindow() {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        appCompatDelegateImpl.dismissPopups();
    }
}
