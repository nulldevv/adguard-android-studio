package o2;
import o2.z0;
import o2.f0$c$a;
import i5.d;
import e7.E;
import e.l;
import C4.f;
import C4.b;
import C4.a;

/** ProxySettingActions.kt */
public final class f0$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final z0 e;
    public final android.view.View i;

    public f0$c(z0 item, android.view.View view) {
        super(1);
        this.e = item;
        this.i = view;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Qq;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.Pq;
        item3.g(value2);
        z0 item4 = this.e;
        android.view.View view = this.i;
        f0$c$a item5 = new f0$c$a(item4, view);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
