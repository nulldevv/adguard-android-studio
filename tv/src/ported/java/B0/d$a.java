package B0;
import m6.E;
import e4.b;
import e.j;
import K3.c;
import J3.a;
import B0.d$a$a;

/** PrivateDnsConflictNotificationPresenter.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final int e;

    public d$a(int value) {
        super(2);
        this.e = value;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$updateNotification");
        kotlin.jvm.internal.p.f((Object) it, "it");
        b item2 = item.p();
        int value = j.r1;
        item2.f(value);
        b item3 = item.j();
        int value2 = this.e;
        item3.f(value2);
        c item4 = c.Activity;
        d$a$a item5 = d$a$a.e;
        item.q(item4, (kotlin.jvm.functions.Function2) item5);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
