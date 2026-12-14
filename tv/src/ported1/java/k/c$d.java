package k;

/** AutomationManagerImpl.kt */
public final class c$d extends kotlin.jvm.internal.r implements B6.a {
    public final k.c e;
    public final String i;
    public final k.a j;

    public c$d(k.c item, String text, k.a item2) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        k.c item = this.e;
        java.util.HashMap hashMap = k.c.z0(item);
        String text = this.i;
        k.a item2 = this.j;
        ((java.util.Map) hashMap).put((Object) text, (Object) item2);
        F2.n item3 = k.c.R1();
        String text2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Registered new module for action \'");
        stringBuilder.append(text2);
        stringBuilder.append("\'");
        String text3 = stringBuilder.toString();
        item3.debug(text3);
    }
}
