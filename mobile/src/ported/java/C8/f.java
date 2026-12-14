package C8;

/** ErrorScope.kt */
public class f implements t8.h {
    public final C8.g b;
    public final String c;

    public f(C8.g kind, String[] formatParams) {
        kotlin.jvm.internal.p.g((Object) kind, "kind");
        kotlin.jvm.internal.p.g((Object) formatParams, "formatParams");
        this.b = kind;
        String text = kind.getDebugMessage();
        int length = formatParams.length;
        Object[] array = java.util.Arrays.copyOf((Object[]) formatParams, length);
        int length2 = array.length;
        Object[] array2 = java.util.Arrays.copyOf(array, length2);
        String text2 = String.format(text, array2);
        kotlin.jvm.internal.p.f((Object) text2, "format(...)");
        this.c = text2;
    }

    public java.util.Collection a(i8.f item, R7.b item2) {
        java.util.Set set = this.i(item, item2);
        return set;
    }

    public java.util.Set b() {
        return f7.V.d();
    }

    public java.util.Collection c(i8.f item, R7.b item2) {
        java.util.Set set = this.h(item, item2);
        return set;
    }

    public java.util.Set d() {
        return f7.V.d();
    }

    public J7.h e(i8.f name, R7.b location) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) location, "location");
        C8.b item = C8.b.ERROR_CLASS;
        String text = item.getDebugText();
        Object[] array = new Object[] {name};
        Object[] array2 = java.util.Arrays.copyOf(array, 1);
        String text2 = String.format(text, array2);
        kotlin.jvm.internal.p.f((Object) text2, "format(...)");
        i8.f item2 = i8.f.m(text2);
        kotlin.jvm.internal.p.f((Object) item2, "special(...)");
        C8.a item3 = new C8.a(item2);
        return item3;
    }

    public java.util.Set f() {
        return f7.V.d();
    }

    public java.util.Collection g(t8.d kindFilter, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.g((Object) kindFilter, "kindFilter");
        kotlin.jvm.internal.p.g((Object) nameFilter, "nameFilter");
        java.util.List list = f7.q.m();
        return list;
    }

    public java.util.Set h(i8.f name, R7.b location) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) location, "location");
        C8.k item = C8.k.a;
        C8.a item2 = item.h();
        C8.c item3 = new C8.c((J7.e) item2);
        return f7.V.c((Object) item3);
    }

    public java.util.Set i(i8.f name, R7.b location) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) location, "location");
        C8.k item = C8.k.a;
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
