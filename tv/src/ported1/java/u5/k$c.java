package u5;

/** MinimalEncoder.java */
public final class k$c extends r5.f {
    public final u5.m c;
    public final int d;

    public k$c(String text, java.nio.charset.Charset charset, int value, u5.m item, int value2) {
        super(text, charset, value);
        this.c = item;
        this.d = value2;
    }

    public k$c(String text, java.nio.charset.Charset charset, int value, u5.m item, int value2, u5.k$a item2) {
        this(text, charset, value, item, value2);
    }

    public static int i(u5.k$c item) {
        return item.k();
    }

    public static u5.m j(u5.k$c item) {
        return item.l();
    }

    public final int k() {
        return this.d;
    }

    public final u5.m l() {
        return this.c;
    }
}
