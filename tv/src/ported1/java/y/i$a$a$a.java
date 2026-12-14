package y;

/** SessionStartResponseDto.kt */
public final class i$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.Map e;
    public final String i;

    public i$a$a$a(java.util.Map map, String text) {
        super(1);
        this.e = map;
        this.i = text;
    }

    public final void a(f3.a slotView) {
        kotlin.jvm.internal.p.f((Object) slotView, "slotView");
        String text = slotView.o("experiment_name");
        String text2 = slotView.o("version_name");
        if (text == null) {
            return;
        }
        if (text2 == null) {
            return;
        }
        java.util.Map map = this.e;
        String text3 = this.i;
        y.j item = new y.j(text, text2);
        map.put((Object) text3, (Object) item);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
