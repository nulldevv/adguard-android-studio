package I0;
import m.a$a;
import e.l;
import I0.f$f;
import I0.f;

/** OutboundProxyManagerImpl.kt */
public final class f$f$a implements a$a {
    public final String a;
    public final f b;

    public f$f$a(f$f item, f item2) {
        this.b = item2;
        String text = f$f.a(item);
        this.a = text;
    }

    public String a(String extra) {
        kotlin.jvm.internal.p.g((Object) extra, "extra");
        int value = ((CharSequence) extra).length();
        if (value != 0) {
            f item = this.b;
            boolean flag = f.R0(item, extra);
            if (!flag) {
                int value2 = l.F3;
                f item2 = this.b;
                android.content.Context context = f.e2(item2);
                String text = context.getString(value2);
                kotlin.jvm.internal.p.f((Object) text, "getString(...)");
                return text;
            }
            int value3 = l.O3;
            f item3 = this.b;
            android.content.Context context2 = f.e2(item3);
            String text2 = context2.getString(value3);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            return text2;
        }
        f item4 = this.b;
        android.content.Context context3 = f.e2(item4);
        int value4 = l.M3;
        String text3 = context3.getString(value4);
        kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
        return text3;
    }

    public String b() {
        return this.a;
    }
}
