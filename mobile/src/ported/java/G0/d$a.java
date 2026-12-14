package G0;
import e7.E;
import e.l;
import K4.c;
import J4.a;
import G0.d$a$a;

/** PrivateDnsConflictNotificationPresenter.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final int e;

    public d$a(int value) {
        super(2);
        this.e = value;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$updateNotification");
        kotlin.jvm.internal.p.g((Object) it, "it");
        i5.c item2 = item.p();
        int value = l.et;
        item2.g(value);
        i5.c item3 = item.j();
        int value2 = this.e;
        item3.g(value2);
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
