package T0;
import m.a$b;
import e.l;
import T0.h$a;
import T0.h;
import T0.g;
import C5.c;

/** ProtectionManager.kt */
public final class g$f$a implements a$b {
    public final g a;

    public g$f$a(g item) {
        this.a = item;
    }

    public String c() {
        g item = this.a;
        h$a.a((h) item, (c) null, 1, (Object) null);
        g item2 = this.a;
        android.content.Context context = g.p(item2);
        int value = l.U3;
        String text = context.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        return text;
    }
}
