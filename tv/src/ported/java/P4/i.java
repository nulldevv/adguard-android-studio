package P4;

/** MergePaths.java */
public class i implements P4.c {
    public final String a;
    public final P4.i$a b;
    public final boolean c;

    public i(String text, P4.i$a item, boolean flag) {
        this.a = text;
        this.b = item;
        this.c = flag;
    }

    public K4.c a(com.airbnb.lottie.D item, Q4.b item2) {
        boolean flag = item.A();
        if (flag) {
            K4.l item3 = new K4.l(this);
            return item3;
        }
        U4.d.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public P4.i$a b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MergePaths{mode=");
        P4.i$a item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
