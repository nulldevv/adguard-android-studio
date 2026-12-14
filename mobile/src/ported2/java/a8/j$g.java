package a8;

/** predefinedEnhancementInfo.kt */
public final class j$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b8.A e;

    public j$g(b8.A item) {
        super(1);
        this.e = item;
    }

    public final void a(a8.m$a$a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$function");
        b8.A item2 = this.e;
        String text = item2.i("Spliterator");
        a8.e item3 = a8.j.b();
        a8.e item4 = a8.j.b();
        a8.e[] array = new a8.e[] {item3, item4};
        item.c(text, array);
    }

    public Object invoke(Object object) {
        a8.m$a$a item = (a8.m$a$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
