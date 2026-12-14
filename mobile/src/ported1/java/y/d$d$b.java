package y;
import y.d;
import y.c$c$b;
import y.c$c;
import m.a$a;
import e.l;

/** DnsFilteringManagerImpl.kt */
public final class d$d$b implements a$a {
    public final String a;
    public final d b;
    public final String c;

    public d$d$b(d item, String text) {
        this.b = item;
        this.c = text;
        this.a = "server";
    }

    public String a(String extra) {
        kotlin.jvm.internal.p.g((Object) extra, "extra");
        int value = ((CharSequence) extra).length();
        if (value != 0) {
            d item = this.b;
            String text = this.c;
            c$c$b item2 = new c$c$b(text);
            boolean flag = d.R0(item, extra, (c$c) item2);
            if (!flag) {
                int value2 = l.K3;
                d item3 = this.b;
                android.content.Context context = d.e2(item3);
                String text2 = context.getString(value2);
                kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
                return text2;
            }
            int value3 = l.J3;
            d item4 = this.b;
            android.content.Context context2 = d.e2(item4);
            String text3 = context2.getString(value3);
            kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
            return text3;
        }
        d item5 = this.b;
        android.content.Context context3 = d.e2(item5);
        int value4 = l.M3;
        String text4 = context3.getString(value4);
        kotlin.jvm.internal.p.f((Object) text4, "getString(...)");
        return text4;
    }

    public String b() {
        return this.a;
    }
}
