package L2;

/** DnsFilterViewModel.kt */
public final class c$i extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final L2.c i;

    public c$i(String text, L2.c item) {
        super(0);
        this.e = text;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        x5.y item = x5.y.a;
        String text = this.e;
        boolean flag = item.h(text);
        if (!flag) {
            L2.c item2 = this.i;
            y.c item3 = L2.c.d(item2);
            String text2 = this.e;
            item3.o3(text2);
            return;
        }
        L2.c item4 = this.i;
        String text3 = this.e;
        String text4 = L2.c.c(item4, text3);
        L2.c item5 = this.i;
        y.c item6 = L2.c.d(item5);
        item6.o3(text4);
    }
}
