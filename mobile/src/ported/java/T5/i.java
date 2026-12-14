package T5;

/** MergePaths.java */
public class i implements T5.c {
    public final String a;
    public final T5.i$a b;
    public final boolean c;

    public i(String text, T5.i$a item, boolean flag) {
        this.a = text;
        this.b = item;
        this.c = flag;
    }

    public O5.c a(com.airbnb.lottie.D item, U5.b item2) {
        boolean flag = item.A();
        if (flag) {
            O5.l item3 = new O5.l(this);
            return item3;
        }
        Y5.d.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public T5.i$a b() {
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
        T5.i$a item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
