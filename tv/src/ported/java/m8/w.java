package m8;

/** Text.java */
public class w extends m8.r {
    public String f;

    public w() {
        super();
    }

    public w(String text) {
        super();
        this.f = text;
    }

    public void a(m8.y item) {
        item.u(this);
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
