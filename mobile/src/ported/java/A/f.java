package A;

/** EventUserAgentDevice.kt */
public final class f implements X3.b {
    public static final A.f$a j;
    public final String e;
    public final String i;

    static {
        A.f$a item = new A.f$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public f(String brand, String model) {
        kotlin.jvm.internal.p.g((Object) brand, "brand");
        kotlin.jvm.internal.p.g((Object) model, "model");
        this.e = brand;
        this.i = model;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("brand", text);
        String text2 = this.i;
        view.e("model", text2);
    }
}
