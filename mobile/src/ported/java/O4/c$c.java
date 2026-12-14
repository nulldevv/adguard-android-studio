package O4;

/** RecyclerDataManager.kt */
public final class c$c extends kotlin.jvm.internal.r implements t7.a {
    public final O4.d e;
    public final O4.c i;

    public c$c(O4.d item, O4.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        O4.d item = this.e;
        O4.c item2 = this.i;
        O4.d item3 = O4.c.a(item2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The new active recycler state found: ");
        stringBuilder.append((Object) item);
        stringBuilder.append(". The previous active recycler state: ");
        stringBuilder.append((Object) item3);
        return stringBuilder.toString();
    }
}
