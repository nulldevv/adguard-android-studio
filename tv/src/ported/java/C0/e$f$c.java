package C0;
import k.a$a;
import e.j;
import V7.o;
import C0.e;

/** OutboundProxyManagerImpl.kt */
public final class e$f$c implements a$a {
    public final String a;
    public final e b;

    public e$f$c(e item) {
        this.b = item;
        this.a = "enable";
    }

    public String a(String extra) {
        kotlin.jvm.internal.p.f((Object) extra, "extra");
        Boolean item = o.b1(extra);
        if (item == null) {
            e item2 = this.b;
            android.content.Context context = e.U1(item2);
            int value = j.n;
            String text = context.getString(value);
            kotlin.jvm.internal.p.e((Object) text, "getString(...)");
            return text;
        }
        boolean flag = item.booleanValue();
        e item3 = this.b;
        boolean flag2 = e.z0(item3, flag);
        if (!flag2) {
            int value2 = j.s;
            e item4 = this.b;
            android.content.Context context2 = e.U1(item4);
            String text2 = context2.getString(value2);
            kotlin.jvm.internal.p.e((Object) text2, "getString(...)");
            return text2;
        }
        if (!flag) {
            int value3 = j.q;
            e item5 = this.b;
            android.content.Context context3 = e.U1(item5);
            String text3 = context3.getString(value3);
            kotlin.jvm.internal.p.e((Object) text3, "getString(...)");
            return text3;
        }
        int value4 = j.r;
        e item6 = this.b;
        android.content.Context context4 = e.U1(item6);
        String text4 = context4.getString(value4);
        kotlin.jvm.internal.p.e((Object) text4, "getString(...)");
        return text4;
    }

    public String b() {
        return this.a;
    }
}
