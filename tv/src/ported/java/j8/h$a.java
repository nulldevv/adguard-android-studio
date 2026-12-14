package j8;

/** DocumentParser.java */
public class h$a implements o8.g {
    public final o8.d a;

    public h$a(o8.d item) {
        this.a = item;
    }

    public o8.d a() {
        return this.a;
    }

    public CharSequence b() {
        o8.d item = this.a;
        boolean flag = item instanceof j8.r;
        if (!flag) {
            return null;
        }
        j8.r item2 = (j8.r) item;
        CharSequence charSequence = item2.i();
        int value = charSequence.length();
        if (value != 0) {
            return charSequence;
        }
        return null;
    }
}
