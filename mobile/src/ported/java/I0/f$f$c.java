package I0;
import m.a$a;
import e.l;
import N8.o;
import I0.f;

/** OutboundProxyManagerImpl.kt */
public final class f$f$c implements a$a {
    public final String a;
    public final f b;

    public f$f$c(f item) {
        this.b = item;
        this.a = "enable";
    }

    public String a(String extra) {
        kotlin.jvm.internal.p.g((Object) extra, "extra");
        Boolean item = o.b1(extra);
        if (item == null) {
            f item2 = this.b;
            android.content.Context context = f.e2(item2);
            int value = l.M3;
            String text = context.getString(value);
            kotlin.jvm.internal.p.f((Object) text, "getString(...)");
            return text;
        }
        boolean flag = item.booleanValue();
        f item3 = this.b;
        boolean flag2 = f.D(item3, flag);
        if (!flag2) {
            int value2 = l.R3;
            f item4 = this.b;
            android.content.Context context2 = f.e2(item4);
            String text2 = context2.getString(value2);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            return text2;
        }
        if (!flag) {
            int value3 = l.P3;
            f item5 = this.b;
            android.content.Context context3 = f.e2(item5);
            String text3 = context3.getString(value3);
            kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
            return text3;
        }
        int value4 = l.Q3;
        f item6 = this.b;
        android.content.Context context4 = f.e2(item6);
        String text4 = context4.getString(value4);
        kotlin.jvm.internal.p.f((Object) text4, "getString(...)");
        return text4;
    }

    public String b() {
        return this.a;
    }
}
