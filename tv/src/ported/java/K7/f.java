package K7;

/** ErrorScope.kt */
public class f implements B7.h {
    public final K7.g b;
    public final String c;

    public f(K7.g kind, String[] formatParams) {
        kotlin.jvm.internal.p.f((Object) kind, "kind");
        kotlin.jvm.internal.p.f((Object) formatParams, "formatParams");
        this.b = kind;
        String text = kind.getDebugMessage();
        int length = formatParams.length;
        Object[] array = java.util.Arrays.copyOf((Object[]) formatParams, length);
        int length2 = array.length;
        Object[] array2 = java.util.Arrays.copyOf(array, length2);
        String text2 = String.format(text, array2);
        kotlin.jvm.internal.p.e((Object) text2, "format(...)");
        this.c = text2;
    }

    public java.util.Collection a(q7.f item, Z6.b item2) {
        java.util.Set set = this.h(item, item2);
        return set;
    }

    public java.util.Set b() {
        return n6.V.d();
    }

    public java.util.Collection c(q7.f item, Z6.b item2) {
        java.util.Set set = this.i(item, item2);
        return set;
    }

    public java.util.Set d() {
        return n6.V.d();
    }

    public R6.h e(q7.f name, Z6.b location) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) location, "location");
        K7.b item = K7.b.ERROR_CLASS;
        String text = item.getDebugText();
        Object[] array = new Object[] {name};
        Object[] array2 = java.util.Arrays.copyOf(array, 1);
        String text2 = String.format(text, array2);
        kotlin.jvm.internal.p.e((Object) text2, "format(...)");
        q7.f item2 = q7.f.m(text2);
        kotlin.jvm.internal.p.e((Object) item2, "special(...)");
        K7.a item3 = new K7.a(item2);
        return item3;
    }

    public java.util.Set f() {
        return n6.V.d();
    }

    public java.util.Collection g(B7.d kindFilter, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.f((Object) kindFilter, "kindFilter");
        kotlin.jvm.internal.p.f((Object) nameFilter, "nameFilter");
        java.util.List list = n6.q.m();
        return list;
    }

    public java.util.Set h(q7.f name, Z6.b location) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) location, "location");
        K7.k item = K7.k.a;
        K7.a item2 = item.h();
        K7.c item3 = new K7.c((R6.e) item2);
        return n6.V.c((Object) item3);
    }

    public java.util.Set i(q7.f name, Z6.b location) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) location, "location");
        K7.k item = K7.k.a;
        return item.j();
    }

    public final String j() {
        return this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ErrorScope{");
        String text = this.c;
        stringBuilder.append(text);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
