package H6;

/** LinkSpanFactory.java */
public class f implements F6.s {
    public f() {}

    public Object a(F6.g item, F6.q item2) {
        G6.c item3 = item.e();
        F6.o item4 = G6.b.e;
        Object object = item4.c(item2);
        String text = (String) object;
        F6.c item5 = item.b();
        io.noties.markwon.core.spans.LinkSpan linkSpan = new io.noties.markwon.core.spans.LinkSpan(item3, text, item5);
        return linkSpan;
    }
}
