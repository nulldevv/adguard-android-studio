package s;

/** ConflictCaseManagerImpl.kt */
public final class c$j extends kotlin.jvm.internal.r implements t7.a {
    public final String[] e;
    public final s.c i;

    public c$j(String[] array, s.c item) {
        super(0);
        this.e = array;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = s.c.D();
        String[] array = this.e;
        String text = f7.i.e0((Object[]) array, (CharSequence) ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Add ");
        stringBuilder.append(text);
        stringBuilder.append(" to the shown notifications");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        s.c item2 = this.i;
        E1.c item3 = s.c.S2(item2);
        s.c item4 = this.i;
        java.util.Set set = s.c.e2(item4);
        String[] array2 = this.e;
        java.util.Set set2 = f7.V.n(set, (Object[]) array2);
        item3.b(set2);
    }
}
