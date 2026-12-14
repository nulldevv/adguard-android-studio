package Q2;

/** PlusStateProviderImpl.kt */
public final class a$a extends kotlin.jvm.internal.r implements t7.a {
    public final Q2.a e;

    public a$a(Q2.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        Q2.a item = this.e;
        g5.l item2 = item.b();
        Q2.a item3 = this.e;
        K0.a item4 = Q2.a.a(item3);
        N0.k item5 = K0.a$b.a(item4, (K0.a$a) null, (K0.a$e) null, 3, (Object) null);
        boolean flag = M0.a.a(item5);
        Boolean item6 = Boolean.valueOf(flag);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item6);
    }
}
