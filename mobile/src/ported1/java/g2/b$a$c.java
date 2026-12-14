package g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final android.app.Activity j;

    public b$a$c(String text, String text2, android.app.Activity activity) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = activity;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        String text = this.e;
        String text2 = this.i;
        android.app.Activity activity = this.j;
        g2.b$a$c$a item2 = new g2.b$a$c$a(text, text2, activity);
        item.q((kotlin.jvm.functions.Function1) item2);
        g2.b$a$c$b item3 = g2.b$a$c$b.e;
        item.o((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
