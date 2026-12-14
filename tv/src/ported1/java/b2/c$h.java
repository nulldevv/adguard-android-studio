package b2;

/** TvAdGuardVpnViewModel.kt */
public final class c$h extends kotlin.jvm.internal.r implements B6.a {
    public final b2.c e;

    public c$h(b2.c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        i0.b$c item = i0.b.a;
        b2.c item2 = this.e;
        i0.c item3 = b2.c.a(item2);
        j2.d item4 = item3.D0();
        i0.b item5 = item.a(item4);
        b2.c item6 = this.e;
        b2.c.e(item6, item5);
        b2.c item7 = this.e;
        c4.h item8 = item7.h();
        b2.c item9 = this.e;
        b2.c$c item10 = b2.c.g(item9, item5);
        ((androidx.lifecycle.MutableLiveData) item8).postValue((Object) item10);
        b2.c item11 = this.e;
        boolean flag = b2.c.c(item11);
        if (!flag) {
            b2.c item12 = this.e;
            b2.c.f(item12, true);
            i0.b$a item13 = i0.b$a.b;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item5, (Object) item13);
            if (!flag2) {
                i0.b$f item14 = i0.b$f.b;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item5, (Object) item14);
                if (!flag3) {
                    return;
                }
                b2.c item15 = this.e;
                c4.h item16 = item15.i();
                b2.c$e$f item17 = b2.c$e$f.a;
                ((androidx.lifecycle.MutableLiveData) item16).postValue((Object) item17);
                return;
            }
            b2.c item18 = this.e;
            c4.h item19 = item18.i();
            b2.c$e$e item20 = b2.c$e$e.a;
            ((androidx.lifecycle.MutableLiveData) item19).postValue((Object) item20);
            return;
        }
    }
}
