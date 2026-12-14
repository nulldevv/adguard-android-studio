package m8;

/** Image.java */
public class l extends m8.r {
    public String f;
    public String g;

    public l() {
        super();
    }

    public l(String text, String text2) {
        super();
        this.f = text;
        this.g = text2;
    }

    public void a(m8.y item) {
        item.d(this);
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
