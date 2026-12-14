package A;

/** ExtensionDownloader.kt */
public final class b$e extends kotlin.jvm.internal.r implements B6.a {
    public final T2.l e;

    public b$e(T2.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        T2.l item = this.e;
        int value = item.c();
        T2.l item2 = this.e;
        boolean flag = item2.e();
        T2.l item3 = this.e;
        String text = item3.d();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'Download extension\' request result: code=");
        stringBuilder.append(value);
        stringBuilder.append(" success=");
        stringBuilder.append(flag);
        stringBuilder.append(" url=");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
