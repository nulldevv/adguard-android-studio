package w;
import w.c;
import k.a$a;
import e.j;
import V7.o;

/** DnsFilteringManagerImpl.kt */
public final class c$d$a implements a$a {
    public final String a;
    public final c b;

    public c$d$a(c item) {
        this.b = item;
        this.a = "enable";
    }

    public String a(String extra) {
        kotlin.jvm.internal.p.f((Object) extra, "extra");
        Boolean item = o.b1(extra);
        if (item == null) {
            c item2 = this.b;
            android.content.Context context = c.U1(item2);
            int value = j.n;
            String text = context.getString(value);
            kotlin.jvm.internal.p.e((Object) text, "getString(...)");
            return text;
        }
        boolean flag = item.booleanValue();
        c item3 = this.b;
        boolean flag2 = c.z0(item3, flag);
        if (!flag2) {
            int value2 = j.h;
            c item4 = this.b;
            android.content.Context context2 = c.U1(item4);
            String text2 = context2.getString(value2);
            kotlin.jvm.internal.p.e((Object) text2, "getString(...)");
            return text2;
        }
        if (!flag) {
            int value3 = j.i;
            c item5 = this.b;
            android.content.Context context3 = c.U1(item5);
            String text3 = context3.getString(value3);
            kotlin.jvm.internal.p.e((Object) text3, "getString(...)");
            return text3;
        }
        int value4 = j.j;
        c item6 = this.b;
        android.content.Context context4 = c.U1(item6);
        String text4 = context4.getString(value4);
        kotlin.jvm.internal.p.e((Object) text4, "getString(...)");
        return text4;
    }

    public String b() {
        return this.a;
    }
}
