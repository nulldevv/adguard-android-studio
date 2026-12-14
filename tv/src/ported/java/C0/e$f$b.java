package C0;
import k.a$a;
import e.j;
import C0.e$f;
import C0.e;

/** OutboundProxyManagerImpl.kt */
public final class e$f$b implements a$a {
    public final String a;
    public final e b;

    public e$f$b(e$f item, e item2) {
        this.b = item2;
        String text = e$f.a(item);
        this.a = text;
    }

    public String a(String extra) {
        kotlin.jvm.internal.p.f((Object) extra, "extra");
        int value = ((CharSequence) extra).length();
        if (value != 0) {
            e item = this.b;
            boolean flag = e.Z1(item, extra);
            if (!flag) {
                int value2 = j.f;
                e item2 = this.b;
                android.content.Context context = e.U1(item2);
                String text = context.getString(value2);
                kotlin.jvm.internal.p.e((Object) text, "getString(...)");
                return text;
            }
            int value3 = j.t;
            e item3 = this.b;
            android.content.Context context2 = e.U1(item3);
            String text2 = context2.getString(value3);
            kotlin.jvm.internal.p.e((Object) text2, "getString(...)");
            return text2;
        }
        e item4 = this.b;
        android.content.Context context3 = e.U1(item4);
        int value4 = j.n;
        String text3 = context3.getString(value4);
        kotlin.jvm.internal.p.e((Object) text3, "getString(...)");
        return text3;
    }

    public String b() {
        return this.a;
    }
}
