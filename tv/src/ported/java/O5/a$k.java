package O5;

/** CorePlugin.java */
public class a$k implements N5.l$c {
    public a$k() {}

    public void a(N5.l item, m8.r item2) {
        m8.d item3 = (m8.d) item2;
        this.b(item, item3);
    }

    public void b(N5.l item, m8.d item2) {
        int value = item.length();
        N5.t item3 = item.builder();
        N5.t item4 = item3.a((char) 160);
        String text = item2.m();
        N5.t item5 = item4.d(text);
        item5.a((char) 160);
        item.C((m8.r) item2, value);
    }
}
