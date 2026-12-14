package J3;

/** EventUserAgentOs.kt */
public final class q implements X3.b {
    public static final J3.q$a k;
    public final String e;
    public final String i;
    public final String j;

    static {
        J3.q$a item = new J3.q$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public q(String name, String text, String version) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) version, "version");
        this.e = name;
        this.i = text;
        this.j = version;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.j;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("name", text);
        String text2 = this.i;
        if (text2 == null) {
            String text3 = this.j;
            view.e("version", text3);
            return;
        }
        view.e("platform", text2);
        String text4 = this.j;
        view.e("version", text4);
    }
}
