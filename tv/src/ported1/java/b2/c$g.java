package b2;

/** TvAdGuardVpnViewModel.kt */
public final class c$g extends kotlin.jvm.internal.r implements B6.a {
    public final b2.c e;

    public c$g(b2.c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.c item = this.e;
        i0.b item2 = b2.c.b(item);
        boolean flag = item2 instanceof i0.b$b;
        if (!flag) {
            i0.b$a item3 = i0.b$a.b;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
            if (!flag2) {
                i0.b$f item4 = i0.b$f.b;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item2, (Object) item4);
                if (!flag3) {
                    i0.b$e item5 = i0.b$e.b;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) item2, (Object) item5);
                    if (!flag4) {
                        i0.b$d item6 = i0.b$d.b;
                        kotlin.jvm.internal.p.a((Object) item2, (Object) item6);
                        return;
                    }
                    return;
                }
                b2.c item7 = this.e;
                c4.h item8 = item7.i();
                b2.c$e$f item9 = b2.c$e$f.a;
                ((androidx.lifecycle.MutableLiveData) item8).postValue((Object) item9);
                return;
            }
            b2.c item10 = this.e;
            c4.h item11 = item10.i();
            b2.c$e$e item12 = b2.c$e$e.a;
            ((androidx.lifecycle.MutableLiveData) item11).postValue((Object) item12);
            return;
        }
        i0.b$b item13 = (i0.b$b) item2;
        boolean flag5 = item13.a();
        if (!flag5) {
            b2.c item14 = this.e;
            i0.c item15 = b2.c.a(item14);
            item15.y0(true);
            b2.c item16 = this.e;
            item16.n();
            return;
        }
        b2.c item17 = this.e;
        c4.h item18 = item17.i();
        b2.c$e$c item19 = b2.c$e$c.a;
        ((androidx.lifecycle.MutableLiveData) item18).postValue((Object) item19);
    }
}
