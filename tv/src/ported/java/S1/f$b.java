package S1;

/** ThemeSymbiote.kt */
public final class f$b extends kotlin.jvm.internal.r implements B6.a {
    public final int e;
    public final S1.f i;
    public final Q3.d j;

    public f$b(int value, S1.f item, Q3.d item2) {
        super(0);
        this.e = value;
        this.i = item;
        this.j = item2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        int value = this.e;
        S1.f item = this.i;
        int value2 = S1.f.h(item);
        Q3.d item2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setting theme ");
        stringBuilder.append(value);
        stringBuilder.append(" (current theme Id: ");
        stringBuilder.append(value2);
        stringBuilder.append(") for activity ");
        stringBuilder.append((Object) item2);
        stringBuilder.append(" and recreate it");
        return stringBuilder.toString();
    }
}
