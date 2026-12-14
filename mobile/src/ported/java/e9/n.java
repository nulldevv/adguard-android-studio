package e9;

/** Link.java */
public class n extends e9.r {
    public String f;
    public String g;

    public n() {
        super();
    }

    public n(String text, String text2) {
        super();
        this.f = text;
        this.g = text2;
    }

    public void a(e9.y item) {
        item.k(this);
    }

    public String k() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("destination=");
        String text = this.f;
        stringBuilder.append(text);
        stringBuilder.append(", title=");
        String text2 = this.g;
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }

    public String m() {
        return this.f;
    }
}
