package b9;

/** DocumentParser.java */
public class h$a implements g9.g {
    public final g9.d a;

    public h$a(g9.d item) {
        this.a = item;
    }

    public g9.d a() {
        return this.a;
    }

    public CharSequence b() {
        g9.d item = this.a;
        boolean flag = item instanceof b9.r;
        if (!flag) {
            return null;
        }
        b9.r item2 = (b9.r) item;
        CharSequence charSequence = item2.i();
        int value = charSequence.length();
        if (value != 0) {
            return charSequence;
        }
        return null;
    }
}
