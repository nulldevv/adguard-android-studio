package T2;

/** RequestDetailsViewModel.kt */
public final class g$f extends kotlin.jvm.internal.r implements t7.a {
    public final T2.g e;
    public final int i;

    public g$f(T2.g item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        T2.g item = this.e;
        g5.l item2 = item.t();
        int value = this.i;
        Integer integer = Integer.valueOf(value);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) integer);
    }
}
