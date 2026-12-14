package C;

/** ExtensionDownloader.kt */
public final class b$e extends kotlin.jvm.internal.r implements t7.a {
    public final Q3.l e;

    public b$e(Q3.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        Q3.l item = this.e;
        int value = item.c();
        Q3.l item2 = this.e;
        boolean flag = item2.e();
        Q3.l item3 = this.e;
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
