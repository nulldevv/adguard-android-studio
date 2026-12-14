package K7;

/** ErrorTypeConstructor.kt */
public final class i implements I7.h0 {
    public final K7.j a;
    public final String[] b;
    public final String c;

    public i(K7.j kind, String[] formatParams) {
        kotlin.jvm.internal.p.f((Object) kind, "kind");
        kotlin.jvm.internal.p.f((Object) formatParams, "formatParams");
        this.a = kind;
        this.b = formatParams;
        K7.b item = K7.b.ERROR_TYPE;
        String text = item.getDebugText();
        String text2 = kind.getDebugMessage();
        int length = formatParams.length;
        Object[] array = java.util.Arrays.copyOf((Object[]) formatParams, length);
        int length2 = array.length;
        Object[] array2 = java.util.Arrays.copyOf(array, length2);
        String text3 = String.format(text2, array2);
        kotlin.jvm.internal.p.e((Object) text3, "format(...)");
        Object[] array3 = new Object[] {text3};
        Object[] array4 = java.util.Arrays.copyOf(array3, 1);
        String text4 = String.format(text, array4);
        kotlin.jvm.internal.p.e((Object) text4, "format(...)");
        this.c = text4;
    }

    public final K7.j c() {
        return this.a;
    }

    public final String d(int value) {
        String[] array = this.b;
        return array[value];
    }

    public java.util.List getParameters() {
        return n6.q.m();
    }

    public O6.h n() {
        O6.e$b item = O6.e.h;
        O6.e item2 = item.a();
        return item2;
    }

    public java.util.Collection o() {
        java.util.List list = n6.q.m();
        return list;
    }

    public I7.h0 p(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public R6.h q() {
        K7.k item = K7.k.a;
        K7.a item2 = item.h();
        return item2;
    }

    public boolean r() {
        return false;
    }

    public String toString() {
        return this.c;
    }
}
