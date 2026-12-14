package i7;

/** predefinedEnhancementInfo.kt */
public final class j$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public j$h(String text) {
        super(1);
        this.e = text;
    }

    public final void a(i7.m$a$a item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$function");
        String text = this.e;
        i7.e item2 = i7.j.b();
        i7.e item3 = i7.j.b();
        i7.e[] array = new i7.e[] {item2, item3};
        item.b(text, array);
        z7.e item4 = z7.e.BOOLEAN;
        item.d(item4);
    }

    public Object invoke(Object object) {
        i7.m$a$a item = (i7.m$a$a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
