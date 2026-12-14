package b2;
import m6.E;
import i.a;
import c4.h;
import b2.t;

/** TvDialogUpdatesViewModel.kt */
public final class t$k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t e;

    public t$k$a(t item) {
        super(1);
        this.e = item;
    }

    public final void a(a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t item = this.e;
        h item2 = item.g();
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) it);
    }

    public Object invoke(Object object) {
        a item = (a) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
