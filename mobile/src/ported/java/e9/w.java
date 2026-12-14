package e9;

/** Text.java */
public class w extends e9.r {
    public String f;

    public w() {
        super();
    }

    public w(String text) {
        super();
        this.f = text;
    }

    public void a(e9.y item) {
        item.c(this);
    }

    public String k() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("literal=");
        String text = this.f;
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public String m() {
        return this.f;
    }

    public void n(String text) {
        this.f = text;
    }
}
