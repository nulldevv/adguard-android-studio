package i7;

/** predefinedEnhancementInfo.kt */
public final class j$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final j7.A e;

    public j$g(j7.A item) {
        super(1);
        this.e = item;
    }

    public final void a(i7.m$a$a item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$function");
        j7.A item2 = this.e;
        String text = item2.i("Spliterator");
        i7.e item3 = i7.j.b();
        i7.e item4 = i7.j.b();
        i7.e[] array = new i7.e[] {item3, item4};
        item.c(text, array);
    }

    public Object invoke(Object object) {
        i7.m$a$a item = (i7.m$a$a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
