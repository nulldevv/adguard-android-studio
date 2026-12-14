package b2;

/** TvDialogAllowlistViewModel.kt */
public final class l$c extends kotlin.jvm.internal.r implements B6.a {
    public final b2.l e;

    public l$c(b2.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.l item = this.e;
        y4.b item2 = b2.l.b(item);
        b2.l item3 = this.e;
        java.util.List list = b2.l.a(item3);
        b2.l item4 = this.e;
        java.util.List list2 = b2.l.c(item4);
        b2.l$b item5 = new b2.l$b(list, list2);
        item2.d((Object) item5);
        b2.l item6 = this.e;
        c4.h item7 = item6.f();
        b2.l item8 = this.e;
        y4.b item9 = b2.l.b(item8);
        ((androidx.lifecycle.MutableLiveData) item7).postValue((Object) item9);
    }
}
