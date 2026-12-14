package T0;
import m.a$b;
import e.l;
import T0.i$c$a;
import T0.i$c;
import T0.g;

/** ProtectionManager.kt */
public final class g$f$c implements a$b {
    public final g a;

    public g$f$c(g item) {
        this.a = item;
    }

    public String c() {
        g item = this.a;
        i$c$a item2 = i$c$a.a;
        item.I0((i$c) item2);
        g item3 = this.a;
        android.content.Context context = g.p(item3);
        int value = l.T3;
        String text = context.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        return text;
    }
}
