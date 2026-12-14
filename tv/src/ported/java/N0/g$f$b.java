package N0;
import k.a$b;
import e.j;
import N0.g;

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
        int value = j.w;
        String text = context.getString(value);
        kotlin.jvm.internal.p.e((Object) text, "getString(...)");
        return text;
    }
}
