package w7;

/** constantValues.kt */
public final class k$b extends w7.k {
    public final String c;

    public k$b(String message) {
        super();
        kotlin.jvm.internal.p.f((Object) message, "message");
        this.c = message;
    }

    public I7.G a(R6.H item) {
        K7.h item2 = this.d(item);
        return item2;
    }

    public K7.h d(R6.H module) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        K7.j item = K7.j.ERROR_CONSTANT_VALUE;
        String text = this.c;
        String[] array = new String[] {text};
        return K7.k.d(item, array);
    }

    public String toString() {
        return this.c;
    }
}
