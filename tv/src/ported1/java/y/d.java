package y;

/** EventPageView.kt */
public final class d implements a3.b {
    public static final y.d$a j;
    public final String e;
    public final String i;

    static {
        y.d$a item = new y.d$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public d(String name, String text) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        this.e = name;
        this.i = text;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("name", text);
        String text2 = this.i;
        if (text2 == null) {
            return;
        }
        view.b("ref_name", text2);
    }
}
