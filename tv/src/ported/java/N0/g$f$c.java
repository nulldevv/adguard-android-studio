package N0;
import k.a$b;
import e.j;
import N0.i$c$a;
import N0.i$c;
import N0.g;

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
        int value = j.u;
        String text = context.getString(value);
        kotlin.jvm.internal.p.e((Object) text, "getString(...)");
        return text;
    }
}
