package H;
import i5.c;
import e7.E;
import e.l;
import K4.b;
import K4.a;

/** FirewallManagerImpl.kt */
public final class y$M$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final int e;
    public final String i;
    public final android.content.Context j;

    public y$M$a$b(int value, String text, android.content.Context context) {
        super(2);
        this.e = value;
        this.i = text;
        this.j = context;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$button");
        kotlin.jvm.internal.p.g((Object) it, "it");
        c item2 = item.j();
        int value = l.ka;
        item2.g(value);
        android.content.Intent intent = new android.content.Intent("Allow app temporary");
        int value2 = this.e;
        android.content.Intent intent2 = intent.putExtra("uid", value2);
        String text = this.i;
        android.content.Intent intent3 = intent2.putExtra("package name", text);
        android.content.Context context = this.j;
        String text2 = context.getPackageName();
        android.content.Intent intent4 = intent3.setPackage(text2);
        ((b) item).h(intent4);
        ((b) item).g(0x40000000);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
