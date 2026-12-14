package M;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final M.h$e e;

    static {
        M.h$e item = new M.h$e();
        e = item;
    }

    public h$e() {
        super(1);
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C3.n item = M.h.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Manifest V2 found during Timeline point identification: ");
        stringBuilder.append(it);
        String text = stringBuilder.toString();
        item.info(text);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
