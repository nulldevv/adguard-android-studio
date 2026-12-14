package a8;

/** predefinedEnhancementInfo.kt */
public final class j$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;

    public j$t(String text, String text2) {
        super(1);
        this.e = text;
        this.i = text2;
    }

    public final void a(a8.m$a$a item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$function");
        String text = this.e;
        a8.e item2 = a8.j.b();
        a8.e[] array = new a8.e[] {item2};
        item.b(text, array);
        String text2 = this.e;
        a8.e item3 = a8.j.a();
        a8.e[] array2 = new a8.e[] {item3};
        item.b(text2, array2);
        String text3 = this.i;
        a8.e item4 = a8.j.b();
        a8.e item5 = a8.j.a();
        a8.e item6 = a8.j.a();
        a8.e item7 = a8.j.c();
        a8.e[] array3 = new a8.e[] {item4, item5, item6, item7};
        item.b(text3, array3);
        String text4 = this.e;
        a8.e item8 = a8.j.c();
        a8.e[] array4 = new a8.e[] {item8};
        item.c(text4, array4);
    }

    public Object invoke(Object object) {
        a8.m$a$a item = (a8.m$a$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
