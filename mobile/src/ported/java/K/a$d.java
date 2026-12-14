package K;

/** IconsProvider.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K.a e;
    public final String i;
    public final kotlin.jvm.functions.Function1 j;

    public a$d(K.a item, String text, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = text;
        this.j = function1;
    }

    public final void a(android.graphics.drawable.Drawable drawable) {
        if (drawable == null) {
            K.a item = this.e;
            x5.n item2 = K.a.b(item);
            String text = this.i;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("statistics-company-default-");
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            K.a item3 = this.e;
            String text3 = this.i;
            K.a$d$b item4 = new K.a$d$b(item3, text3);
            kotlin.jvm.functions.Function1 function1 = this.j;
            K.a$d$c item5 = new K.a$d$c(function1);
            item2.l((Object) text2, (t7.a) item4, (kotlin.jvm.functions.Function1) item5, true);
            return;
        }
        K.a item6 = this.e;
        m3.N item7 = K.a.c(item6);
        m3.L item8 = item7.a();
        kotlin.jvm.functions.Function1 function12 = this.j;
        K.a$d$a item9 = new K.a$d$a(function12, drawable);
        m3.M.a(item8, (t7.a) item9);
    }

    public Object invoke(Object object) {
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        this.a(drawable);
        e7.E item = e7.E.a;
        return item;
    }
}
