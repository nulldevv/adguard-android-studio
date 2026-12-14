package c4;

/** RealTimeLiveData.kt */
public final class h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.lifecycle.Observer e;

    public h$a(androidx.lifecycle.Observer observer) {
        super(1);
        this.e = observer;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        m6.E item = m6.E.a;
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
