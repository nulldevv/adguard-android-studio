package y;

/** EventUserAgentOs.kt */
public final class g implements a3.b {
    public static final y.g$a k;
    public final String e;
    public final String i;
    public final String j;

    static {
        y.g$a item = new y.g$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public g(String name, String text, String version) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) version, "version");
        this.e = name;
        this.i = text;
        this.j = version;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("name", text);
        String text2 = this.i;
        if (text2 == null) {
            String text3 = this.j;
            view.b("version", text3);
            return;
        }
        view.b("platform", text2);
        String text4 = this.j;
        view.b("version", text4);
    }
}
