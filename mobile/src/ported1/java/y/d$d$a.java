package y;
import y.d;
import m.a$a;
import e.l;
import N8.o;

/** DnsFilteringManagerImpl.kt */
public final class d$d$a implements a$a {
    public final String a;
    public final d b;

    public d$d$a(d item) {
        this.b = item;
        this.a = "enable";
    }

    public String a(String extra) {
        kotlin.jvm.internal.p.g((Object) extra, "extra");
        Boolean item = o.b1(extra);
        if (item == null) {
            d item2 = this.b;
            android.content.Context context = d.e2(item2);
            int value = l.M3;
            String text = context.getString(value);
            kotlin.jvm.internal.p.f((Object) text, "getString(...)");
            return text;
        }
        boolean flag = item.booleanValue();
        d item3 = this.b;
        boolean flag2 = d.z(item3, flag);
        if (!flag2) {
            int value2 = l.G3;
            d item4 = this.b;
            android.content.Context context2 = d.e2(item4);
            String text2 = context2.getString(value2);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            return text2;
        }
        if (!flag) {
            int value3 = l.H3;
            d item5 = this.b;
            android.content.Context context3 = d.e2(item5);
            String text3 = context3.getString(value3);
            kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
            return text3;
        }
        int value4 = l.I3;
        d item6 = this.b;
        android.content.Context context4 = d.e2(item6);
        String text4 = context4.getString(value4);
        kotlin.jvm.internal.p.f((Object) text4, "getString(...)");
        return text4;
    }

    public String b() {
        return this.a;
    }
}
