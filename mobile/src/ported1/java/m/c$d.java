package m;

/** AutomationManagerImpl.kt */
public final class c$d extends kotlin.jvm.internal.r implements t7.a {
    public final m.c e;
    public final String i;
    public final m.a j;

    public c$d(m.c item, String text, m.a item2) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        m.c item = this.e;
        java.util.HashMap hashMap = m.c.z(item);
        String text = this.i;
        m.a item2 = this.j;
        ((java.util.Map) hashMap).put((Object) text, (Object) item2);
        C3.n item3 = m.c.R0();
        String text2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Registered new module for action \'");
        stringBuilder.append(text2);
        stringBuilder.append("\'");
        String text3 = stringBuilder.toString();
        item3.debug(text3);
    }
}
