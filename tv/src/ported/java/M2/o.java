package M2;

/** EventUserAgentDevice.kt */
public final class o implements a3.b {
    public static final M2.o$a j;
    public final String e;
    public final String i;

    static {
        M2.o$a item = new M2.o$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public o(String brand, String model) {
        kotlin.jvm.internal.p.f((Object) brand, "brand");
        kotlin.jvm.internal.p.f((Object) model, "model");
        this.e = brand;
        this.i = model;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.i;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("brand", text);
        String text2 = this.i;
        view.b("model", text2);
    }
}
