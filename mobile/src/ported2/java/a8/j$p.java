package a8;

/** predefinedEnhancementInfo.kt */
public final class j$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public j$p(String text) {
        super(1);
        this.e = text;
    }

    public final void a(a8.m$a$a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$function");
        String text = this.e;
        a8.e item2 = a8.j.b();
        a8.e item3 = a8.j.b();
        a8.e item4 = a8.j.b();
        a8.e item5 = a8.j.b();
        a8.e[] array = new a8.e[] {item2, item3, item4, item5};
        item.b(text, array);
    }

    public Object invoke(Object object) {
        a8.m$a$a item = (a8.m$a$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
