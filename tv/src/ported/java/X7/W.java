package X7;

/** JobSupport.kt */
public final class W implements X7.i0 {
    public final boolean e;

    public W(boolean flag) {
        this.e = flag;
    }

    public X7.y0 b() {
        return null;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Empty{");
        boolean flag = this.f();
        if (!flag) {
            stringBuilder.append("New");
            stringBuilder.append((char) 125);
            return stringBuilder.toString();
        }
        stringBuilder.append("Active");
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
