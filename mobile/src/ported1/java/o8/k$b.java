package o8;

/** constantValues.kt */
public final class k$b extends o8.k {
    public final String c;

    public k$b(String message) {
        super();
        kotlin.jvm.internal.p.g((Object) message, "message");
        this.c = message;
    }

    public A8.G a(J7.H item) {
        C8.h item2 = this.d(item);
        return item2;
    }

    public C8.h d(J7.H module) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        C8.j item = C8.j.ERROR_CONSTANT_VALUE;
        String text = this.c;
        String[] array = new String[] {text};
        return C8.k.d(item, array);
    }

    public String toString() {
        return this.c;
    }
}
