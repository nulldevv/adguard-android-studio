package a8;

/** predefinedEnhancementInfo.kt */
public final class j$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public j$o(String text) {
        super(1);
        this.e = text;
    }

    public final void a(a8.m$a$a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$function");
        String text = this.e;
        a8.e item2 = a8.j.b();
        a8.e[] array = new a8.e[] {item2};
        item.b(text, array);
        String text2 = this.e;
        a8.e item3 = a8.j.b();
        a8.e[] array2 = new a8.e[] {item3};
        item.b(text2, array2);
        String text3 = this.e;
        a8.e item4 = a8.j.b();
        a8.e[] array3 = new a8.e[] {item4};
        item.b(text3, array3);
        r8.e item5 = r8.e.BOOLEAN;
        item.d(item5);
    }

    public Object invoke(Object object) {
        a8.m$a$a item = (a8.m$a$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
