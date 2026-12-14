package b2;

/** TvHomeViewModel.kt */
public final class w$g extends kotlin.jvm.internal.r implements B6.a {
    public final b2.w e;

    public w$g(b2.w item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.w item = this.e;
        d1.c item2 = b2.w.h(item);
        boolean flag = item2.A1();
        if (!flag) {
            b2.w item3 = this.e;
            i0.c item4 = b2.w.b(item3);
            boolean flag2 = item4.x1();
            if (!flag2) {
                i0.b$c item5 = i0.b.a;
                b2.w item6 = this.e;
                i0.c item7 = b2.w.b(item6);
                j2.d item8 = item7.D0();
                i0.b item9 = item5.a(item8);
                i0.b$a item10 = i0.b$a.b;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item9, (Object) item10);
                if (!flag3) {
                    i0.b$f item11 = i0.b$f.b;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) item9, (Object) item11);
                    if (!flag4) {
                        return;
                    }
                    b2.w item12 = this.e;
                    c4.h item13 = item12.p();
                    b2.w$d$b item14 = b2.w$d$b.a;
                    ((androidx.lifecycle.MutableLiveData) item13).postValue((Object) item14);
                    return;
                }
                b2.w item15 = this.e;
                c4.h item16 = item15.p();
                b2.w$d$a item17 = b2.w$d$a.a;
                ((androidx.lifecycle.MutableLiveData) item16).postValue((Object) item17);
                return;
            }
            return;
        }
    }
}
