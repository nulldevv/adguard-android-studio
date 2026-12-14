package C8;

/** ErrorTypeConstructor.kt */
public final class i implements A8.h0 {
    public final C8.j a;
    public final String[] b;
    public final String c;

    public i(C8.j kind, String[] formatParams) {
        kotlin.jvm.internal.p.g((Object) kind, "kind");
        kotlin.jvm.internal.p.g((Object) formatParams, "formatParams");
        this.a = kind;
        this.b = formatParams;
        C8.b item = C8.b.ERROR_TYPE;
        String text = item.getDebugText();
        String text2 = kind.getDebugMessage();
        int length = formatParams.length;
        Object[] array = java.util.Arrays.copyOf((Object[]) formatParams, length);
        int length2 = array.length;
        Object[] array2 = java.util.Arrays.copyOf(array, length2);
        String text3 = String.format(text2, array2);
        kotlin.jvm.internal.p.f((Object) text3, "format(...)");
        Object[] array3 = new Object[] {text3};
        Object[] array4 = java.util.Arrays.copyOf(array3, 1);
        String text4 = String.format(text, array4);
        kotlin.jvm.internal.p.f((Object) text4, "format(...)");
        this.c = text4;
    }

    public final C8.j c() {
        return this.a;
    }

    public final String d(int value) {
        String[] array = this.b;
        return array[value];
    }

    public java.util.List getParameters() {
        return f7.q.m();
    }

    public G7.h o() {
        G7.e$b item = G7.e.h;
        G7.e item2 = item.a();
        return item2;
    }

    public java.util.Collection p() {
        java.util.List list = f7.q.m();
        return list;
    }

    public A8.h0 q(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public J7.h r() {
        C8.k item = C8.k.a;
        C8.a item2 = item.h();
        return item2;
    }

    public boolean s() {
        return false;
    }

    public String toString() {
        return this.c;
    }
}
