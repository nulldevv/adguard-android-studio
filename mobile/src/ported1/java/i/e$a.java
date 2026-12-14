package i;

/** ApplicationUpdateResponse.kt */
public final class e$a implements X3.a {
    public e$a() {}

    public e$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        i.e item2 = this.b(item);
        return item2;
    }

    public i.e b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("version");
        String text2 = view.p("versionTitle");
        String text3 = view.p("updateURL");
        String text4 = view.p("releaseNotes");
        Boolean item = view.g("forced");
        i.e item2 = new i.e(text, text2, text3, text4, item);
        return item2;
    }
}
