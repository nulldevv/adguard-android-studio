package A;

/** EventPageView.kt */
public final class d implements X3.b {
    public static final A.d$a j;
    public final String e;
    public final String i;

    static {
        A.d$a item = new A.d$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public d(String name, String text) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        this.e = name;
        this.i = text;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("name", text);
        String text2 = this.i;
        if (text2 == null) {
            return;
        }
        view.e("ref_name", text2);
    }
}
