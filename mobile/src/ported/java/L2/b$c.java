package L2;

/** DnsCustomServerDetailsViewModel.kt */
public final class b$c extends kotlin.jvm.internal.r implements t7.a {
    public final L2.b e;
    public final I3.b i;

    public b$c(L2.b item, I3.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        L2.b item = this.e;
        y.c item2 = L2.b.b(item);
        I3.b item3 = this.i;
        I3.b item4 = item2.r8(item3);
        L2.b item5 = this.e;
        C5.b item6 = L2.b.a(item5);
        if (item4 == null) {
            I3.b item7 = this.i;
            L2.b$b$c item8 = new L2.b$b$c(item7);
            item6.e((Object) item8);
            L2.b item9 = this.e;
            g5.l item10 = item9.e();
            L2.b item11 = this.e;
            C5.b item12 = L2.b.a(item11);
            ((androidx.lifecycle.MutableLiveData) item10).postValue((Object) item12);
            return;
        }
        L2.b$b$d item13 = new L2.b$b$d(item4);
        item6.e((Object) item13);
        L2.b item14 = this.e;
        g5.l item15 = item14.e();
        L2.b item16 = this.e;
        C5.b item17 = L2.b.a(item16);
        ((androidx.lifecycle.MutableLiveData) item15).postValue((Object) item17);
    }
}
