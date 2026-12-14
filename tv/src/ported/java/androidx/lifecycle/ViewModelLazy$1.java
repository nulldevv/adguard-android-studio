package androidx.lifecycle;

/** ViewModelLazy.kt */
final class ViewModelLazy$1 extends kotlin.jvm.internal.r implements B6.a {
    public static final androidx.lifecycle.ViewModelLazy$1 INSTANCE;

    static {
        androidx.lifecycle.ViewModelLazy$1 item = new androidx.lifecycle.ViewModelLazy$1();
        INSTANCE = item;
    }

    public ViewModelLazy$1() {
        super(0);
    }

    public final androidx.lifecycle.viewmodel.CreationExtras$Empty invokeTyped() {
        return androidx.lifecycle.viewmodel.CreationExtras$Empty.INSTANCE;
    }

    public Object invoke() {
        androidx.lifecycle.viewmodel.CreationExtras$Empty empty = this.invokeTyped();
        return empty;
    }
}
