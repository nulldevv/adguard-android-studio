package o2;
import o2.z0;
import o2.d$a$c$a;
import m.b;
import e7.E;
import D4.g;

/** AutomationSettingActions.kt */
public final class d$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final z0 i;
    public final android.app.Activity j;
    public final b k;

    public d$a$c(kotlin.jvm.internal.G item, z0 item2, android.app.Activity activity, b item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = activity;
        this.k = item3;
    }

    public final void a(g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.G item2 = this.e;
        z0 item3 = this.i;
        android.app.Activity activity = this.j;
        b item4 = this.k;
        d$a$c$a item5 = new d$a$c$a(item2, item3, activity, item4);
        item.q((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        g item = (g) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
