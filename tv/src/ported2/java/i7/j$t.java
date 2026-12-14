package i7;

/** predefinedEnhancementInfo.kt */
public final class j$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;

    public j$t(String text, String text2) {
        super(1);
        this.e = text;
        this.i = text2;
    }

    public final void a(i7.m$a$a item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$function");
        String text = this.e;
        i7.e item2 = i7.j.b();
        i7.e[] array = new i7.e[] {item2};
        item.b(text, array);
        String text2 = this.e;
        i7.e item3 = i7.j.a();
        i7.e[] array2 = new i7.e[] {item3};
        item.b(text2, array2);
        String text3 = this.i;
        i7.e item4 = i7.j.b();
        i7.e item5 = i7.j.a();
        i7.e item6 = i7.j.a();
        i7.e item7 = i7.j.c();
        i7.e[] array3 = new i7.e[] {item4, item5, item6, item7};
        item.b(text3, array3);
        String text4 = this.e;
        i7.e item8 = i7.j.c();
        i7.e[] array4 = new i7.e[] {item8};
        item.c(text4, array4);
    }

    public Object invoke(Object object) {
        i7.m$a$a item = (i7.m$a$a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
