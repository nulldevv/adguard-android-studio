package M3;

/** RecyclerDataManager.kt */
public final class c$c extends kotlin.jvm.internal.r implements B6.a {
    public final M3.d e;
    public final M3.c i;

    public c$c(M3.d item, M3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        M3.d item = this.e;
        M3.c item2 = this.i;
        M3.d item3 = M3.c.a(item2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The new active recycler state found: ");
        stringBuilder.append((Object) item);
        stringBuilder.append(". The previous active recycler state: ");
        stringBuilder.append((Object) item3);
        return stringBuilder.toString();
    }
}
