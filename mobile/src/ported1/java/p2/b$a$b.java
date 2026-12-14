package p2;

/** Kind.kt */
public final class b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.o e;
    public final m3.e i;

    public b$a$b(t7.o item, m3.e item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(q0.a$e event) {
        kotlin.jvm.internal.p.g((Object) event, "event");
        int[] array = p2.b$a$b$a.a;
        int value = ((Enum) event).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            t7.o item = this.e;
            Boolean item2 = Boolean.TRUE;
            String text = event.getDatabasePath();
            android.net.Uri uri = event.getUri();
            item.invoke((Object) item2, (Object) text, (Object) uri);
            return;
        }
        if (value2 == 2) {
            t7.o item3 = this.e;
            Boolean item4 = Boolean.FALSE;
            item3.invoke((Object) item4, (Object) null, (Object) null);
            return;
        }
        if (value2 == 3) {
            m3.e item5 = this.i;
            p2.b$a item6 = p2.b$a.i;
            kotlin.reflect.KClass kClass = ((p2.b) item6).g();
            item5.d((Object) kClass);
            return;
        }
    }

    public Object invoke(Object object) {
        q0.a$e item = (q0.a$e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
