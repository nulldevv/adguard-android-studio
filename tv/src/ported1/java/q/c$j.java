package q;

/** ConflictCaseManagerImpl.kt */
public final class c$j extends kotlin.jvm.internal.r implements B6.a {
    public final String[] e;
    public final q.c i;

    public c$j(String[] array, q.c item) {
        super(0);
        this.e = array;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = q.c.O0();
        String[] array = this.e;
        String text = n6.i.b0((Object[]) array, (CharSequence) ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Add ");
        stringBuilder.append(text);
        stringBuilder.append(" to the shown notifications");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        q.c item2 = this.i;
        t1.c item3 = q.c.X1(item2);
        q.c item4 = this.i;
        java.util.Set set = q.c.V1(item4);
        String[] array2 = this.e;
        java.util.Set set2 = n6.V.n(set, (Object[]) array2);
        item3.b(set2);
    }
}
