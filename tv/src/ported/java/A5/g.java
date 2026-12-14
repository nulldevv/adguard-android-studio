package A5;

/** QRCode.java */
public final class g {
    public z5.b a;
    public z5.a b;
    public z5.c c;
    public int d;
    public A5.b e;

    public g() {
        this.d = -1;
    }

    public static boolean b(int value) {
        if (value < 0) {
            return false;
        }
        if (value >= 8) {
            return false;
        }
        return true;
    }

    public A5.b a() {
        return this.e;
    }

    public void c(z5.a item) {
        this.b = item;
    }

    public void d(int value) {
        this.d = value;
    }

    public void e(A5.b item) {
        this.e = item;
    }

    public void f(z5.b item) {
        this.a = item;
    }

    public void g(z5.c item) {
        this.c = item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(200);
        stringBuilder.append("<<\n");
        stringBuilder.append(" mode: ");
        z5.b item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append("\n ecLevel: ");
        z5.a item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append("\n version: ");
        z5.c item3 = this.c;
        stringBuilder.append((Object) item3);
        stringBuilder.append("\n maskPattern: ");
        int value = this.d;
        stringBuilder.append(value);
        A5.b item4 = this.e;
        if (item4 != null) {
            stringBuilder.append("\n matrix:\n");
            A5.b item5 = this.e;
            stringBuilder.append((Object) item5);
            stringBuilder.append(">>\n");
            return stringBuilder.toString();
        }
        stringBuilder.append("\n matrix: null\n");
        stringBuilder.append(">>\n");
        return stringBuilder.toString();
    }
}
