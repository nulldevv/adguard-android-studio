package g2;
import i5.d;
import g2.b$a$c;
import g2.b$a$b;
import g2.b$a$a;
import e7.E;
import e.l;
import e.g;
import C4.f;
import C4.b;
import C4.a;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final android.app.Activity j;

    public b$a(String text, String text2, android.app.Activity activity) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = activity;
    }

    public final void a(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        d item2 = ((a) item).v();
        int value = l.Ws;
        item2.h(value);
        f item3 = ((a) item).o();
        String text = this.e;
        b$a$a item4 = new b$a$a(text);
        item3.i((kotlin.jvm.functions.Function1) item4);
        int value2 = g.q;
        b$a$b item5 = b$a$b.e;
        item.C(value2, (kotlin.jvm.functions.Function1) item5);
        String text2 = this.i;
        String text3 = this.e;
        android.app.Activity activity = this.j;
        b$a$c item6 = new b$a$c(text2, text3, activity);
        item.A((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
