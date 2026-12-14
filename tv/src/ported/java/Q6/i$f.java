package Q6;

/** JvmBuiltInsCustomizer.kt */
public final class i$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Q6.i e;

    public i$f(Q6.i item) {
        super(1);
        this.e = item;
    }

    public final S6.g a(m6.n item) {
        kotlin.jvm.internal.p.f((Object) item, "<name for destructuring parameter 0>");
        Object object = item.a();
        String text = (String) object;
        Object object2 = item.b();
        String text2 = (String) object2;
        Q6.i item2 = this.e;
        R6.H item3 = Q6.i.g(item2);
        O6.h item4 = item3.n();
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
        S6.c item5 = S6.f.a(item4, text3, text4, "HIDDEN", false);
        S6.g$a item6 = S6.g.b;
        java.util.List list = n6.q.e((Object) item5);
        return item6.a(list);
    }

    public Object invoke(Object object) {
        m6.n item = (m6.n) object;
        S6.g item2 = this.a(item);
        return item2;
    }
}
