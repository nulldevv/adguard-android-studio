package g5;

/** RealTimeLiveData.kt */
public final class l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.lifecycle.Observer e;

    public l$a(androidx.lifecycle.Observer observer) {
        super(1);
        this.e = observer;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object object) {
        if (object != null) {
            androidx.lifecycle.Observer observer = this.e;
            observer.onChanged(object);
            return;
        }
    }
}
