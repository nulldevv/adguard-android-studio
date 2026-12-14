package i1;

/** SupporterKit.kt */
public final class i$b extends kotlin.jvm.internal.r implements t7.a {
    public final i1.i e;

    public i$b(i1.i item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        i1.i item = this.e;
        i1.i$b$a item2 = new i1.i$b$a(item);
        return item.g("/system/bin/ip6tables", (t7.a) item2);
    }
}
