package y;

/** EventEntity.kt */
public final class a implements a3.b {
    public static final y.a$a j;
    public final String e;
    public final String i;

    static {
        y.a$a item = new y.a$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public a(String name, String text) {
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
