package N0;
import y4.c;
import k.a$b;
import e.j;
import N0.h$a;
import N0.h;
import N0.g;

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
        int value = j.v;
        String text = context.getString(value);
        kotlin.jvm.internal.p.e((Object) text, "getString(...)");
        return text;
    }
}
