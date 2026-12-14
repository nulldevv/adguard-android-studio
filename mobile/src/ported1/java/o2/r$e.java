package o2;

/** ExtensionsCatalog.kt */
public final class r$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.r e;
    public final String i;

    public r$e(o2.r item, String text) {
        super(2);
        this.e = item;
        this.i = text;
    }

    public final o2.N0 a(boolean flag, o2.z0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        o2.r item2 = this.e;
        String text = this.i;
        o2.r$e$a item3 = new o2.r$e$a(item2, flag, text);
        return o2.c0.d((t7.a) item3);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        o2.z0 item2 = (o2.z0) object2;
        o2.N0 item3 = this.a(flag, item2);
        return item3;
    }
}
