package T0;
import m.a$b;
import e.l;
import T0.g;

/** ProtectionManager.kt */
public final class g$f$b implements a$b {
    public final g a;

    public g$f$b(g item) {
        this.a = item;
    }

    public String c() {
        g item = this.a;
        item.d1();
        g item2 = this.a;
        android.content.Context context = g.p(item2);
        int value = l.V3;
        String text = context.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        return text;
    }
}
