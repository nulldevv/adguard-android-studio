package A;

/** SessionStartResponseDto.kt */
public final class i$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.Map e;
    public final String i;

    public i$a$a$a(java.util.Map map, String text) {
        super(1);
        this.e = map;
        this.i = text;
    }

    public final void a(c4.a slotView) {
        kotlin.jvm.internal.p.g((Object) slotView, "slotView");
        String text = slotView.p("experiment_name");
        String text2 = slotView.p("version_name");
        if (text == null) {
            return;
        }
        if (text2 == null) {
            return;
        }
        java.util.Map map = this.e;
        String text3 = this.i;
        A.j item = new A.j(text, text2);
        map.put((Object) text3, (Object) item);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
