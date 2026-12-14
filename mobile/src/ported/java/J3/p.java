package J3;

/** EventUserAgentDevice.kt */
public final class p implements X3.b {
    public static final J3.p$a j;
    public final String e;
    public final String i;

    static {
        J3.p$a item = new J3.p$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public p(String brand, String model) {
        kotlin.jvm.internal.p.g((Object) brand, "brand");
        kotlin.jvm.internal.p.g((Object) model, "model");
        this.e = brand;
        this.i = model;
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
        view.e("brand", text);
        String text2 = this.i;
        view.e("model", text2);
    }
}
