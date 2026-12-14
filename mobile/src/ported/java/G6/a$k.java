package G6;

/** CorePlugin.java */
public class a$k implements F6.l$c {
    public a$k() {}

    public void a(F6.l item, e9.r item2) {
        e9.d item3 = (e9.d) item2;
        this.b(item, item3);
    }

    public void b(F6.l item, e9.d item2) {
        int value = item.length();
        F6.t item3 = item.builder();
        F6.t item4 = item3.a((char) 160);
        String text = item2.m();
        F6.t item5 = item4.d(text);
        item5.a((char) 160);
        item.z((e9.r) item2, value);
    }
}
