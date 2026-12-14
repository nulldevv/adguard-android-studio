package i;

/** ApplicationUpdateResponse.kt */
public final class e$a implements a3.a {
    public e$a() {}

    public e$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        i.e item2 = this.b(item);
        return item2;
    }

    public i.e b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("version");
        String text2 = view.o("versionTitle");
        String text3 = view.o("updateURL");
        String text4 = view.o("releaseNotes");
        Boolean item = view.g("forced");
        i.e item2 = new i.e(text, text2, text3, text4, item);
        return item2;
    }
}
