package l1;

/** VpnSettingsManagerImpl.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l1.b$a e;

    static {
        l1.b$a item = new l1.b$a();
        e = item;
    }

    public b$a() {
        super(1);
    }

    public final Boolean invoke(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        G5.e item = G5.e.n;
        boolean flag = ((G5.f) item).e(it, false);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
