package b2;

/** TvDialogAdvancedViewModel.kt */
public final class i$b extends kotlin.jvm.internal.r implements B6.a {
    public final b2.i e;

    public i$b(b2.i item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.i item = this.e;
        c4.h item2 = item.b();
        b2.i item3 = this.e;
        f1.a item4 = b2.i.a(item3);
        boolean flag = item4.n();
        b2.i$a item5 = new b2.i$a(flag);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item5);
    }
}
