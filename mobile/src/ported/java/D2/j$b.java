package D2;

/** ThemeSymbiote.kt */
public final class j$b extends kotlin.jvm.internal.r implements t7.a {
    public final int e;
    public final D2.j i;
    public final T4.d j;

    public j$b(int value, D2.j item, T4.d item2) {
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
        D2.j item = this.i;
        int value2 = D2.j.h(item);
        T4.d item2 = this.j;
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
