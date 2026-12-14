package o8;

/** constantValues.kt */
public final class v extends o8.g {
    public v(String value) {
        super((Object) value);
        kotlin.jvm.internal.p.g((Object) value, "value");
    }

    public A8.G a(J7.H item) {
        A8.O item2 = this.c(item);
        return item2;
    }

    public A8.O c(J7.H module) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        G7.h item = module.o();
        A8.O item2 = item.W();
        kotlin.jvm.internal.p.f((Object) item2, "getStringType(...)");
        return item2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 34);
        Object object = this.b();
        String text = (String) object;
        stringBuilder.append(text);
        stringBuilder.append((char) 34);
        return stringBuilder.toString();
    }
}
