package P5;

/** LinkSpanFactory.java */
public class f implements N5.s {
    public f() {}

    public Object a(N5.g item, N5.q item2) {
        O5.c item3 = item.e();
        N5.o item4 = O5.b.e;
        Object object = item4.c(item2);
        String text = (String) object;
        N5.c item5 = item.b();
        io.noties.markwon.core.spans.LinkSpan linkSpan = new io.noties.markwon.core.spans.LinkSpan(item3, text, item5);
        return linkSpan;
    }
}
