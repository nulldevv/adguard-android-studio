package I2;
import i.a$c;
import i.a;
import g5.l;
import e7.E;
import I2.d0;

/** UpdatesViewModel.kt */
public final class d0$r$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d0 e;

    public d0$r$a(d0 item) {
        super(1);
        this.e = item;
    }

    public final void a(a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        d0 item = this.e;
        l item2 = item.n();
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) it);
        d0 item3 = this.e;
        boolean flag = it instanceof a$c;
        boolean flag2 = (flag ^ true);
        Boolean item4 = Boolean.valueOf(flag2);
        d0.W(item3, (Boolean) null, item4, 1, (Object) null);
    }

    public Object invoke(Object object) {
        a item = (a) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
