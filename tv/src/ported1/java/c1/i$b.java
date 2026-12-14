package c1;

/** SupporterKit.kt */
public final class i$b extends kotlin.jvm.internal.r implements B6.a {
    public final c1.i e;

    public i$b(c1.i item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        c1.i item = this.e;
        c1.i$b$a item2 = new c1.i$b$a(item);
        return item.g("/system/bin/ip6tables", (B6.a) item2);
    }
}
