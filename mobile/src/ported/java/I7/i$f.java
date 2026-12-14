package I7;

/** JvmBuiltInsCustomizer.kt */
public final class i$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I7.i e;

    public i$f(I7.i item) {
        super(1);
        this.e = item;
    }

    public final K7.g a(e7.n item) {
        kotlin.jvm.internal.p.g((Object) item, "<name for destructuring parameter 0>");
        Object object = item.a();
        String text = (String) object;
        Object object2 = item.b();
        String text2 = (String) object2;
        I7.i item2 = this.e;
        J7.H item3 = I7.i.g(item2);
        G7.h item4 = item3.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 39);
        stringBuilder.append(text);
        stringBuilder.append("()\' member of List is redundant in Kotlin and might be removed soon. Please use \'");
        stringBuilder.append(text2);
        stringBuilder.append("()\' stdlib extension instead");
        String text3 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(text2);
        stringBuilder2.append("()");
        String text4 = stringBuilder2.toString();
        K7.c item5 = K7.f.a(item4, text3, text4, "HIDDEN", false);
        K7.g$a item6 = K7.g.a;
        java.util.List list = f7.q.e((Object) item5);
        return item6.a(list);
    }

    public Object invoke(Object object) {
        e7.n item = (e7.n) object;
        K7.g item2 = this.a(item);
        return item2;
    }
}
