package b2;

/** TvDialogAllowlistRemoveItemViewModel.kt */
public final class k$b extends kotlin.jvm.internal.r implements B6.a {
    public final b2.k e;

    public k$b(b2.k item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.k item = this.e;
        y4.b item2 = b2.k.b(item);
        b2.k item3 = this.e;
        java.util.List list = b2.k.a(item3);
        b2.k$a item4 = new b2.k$a(list);
        item2.d((Object) item4);
        b2.k item5 = this.e;
        c4.h item6 = item5.f();
        b2.k item7 = this.e;
        y4.b item8 = b2.k.b(item7);
        ((androidx.lifecycle.MutableLiveData) item6).postValue((Object) item8);
    }
}
