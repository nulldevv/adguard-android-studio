package y;

/** EventUserAgentDevice.kt */
public final class f implements a3.b {
    public static final y.f$a j;
    public final String e;
    public final String i;

    static {
        y.f$a item = new y.f$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public f(String brand, String model) {
        kotlin.jvm.internal.p.f((Object) brand, "brand");
        kotlin.jvm.internal.p.f((Object) model, "model");
        this.e = brand;
        this.i = model;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("brand", text);
        String text2 = this.i;
        view.b("model", text2);
    }
}
