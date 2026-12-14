package J3;

/** EventPageView.kt */
public final class h implements X3.b {
    public final String e;
    public final String i;

    public h(String name, String text) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        this.e = name;
        this.i = text;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.i;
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
