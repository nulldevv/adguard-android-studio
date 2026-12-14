package w7;

/** constantValues.kt */
public final class v extends w7.g {
    public v(String value) {
        super((Object) value);
        kotlin.jvm.internal.p.f((Object) value, "value");
    }

    public I7.G a(R6.H item) {
        I7.O item2 = this.c(item);
        return item2;
    }

    public I7.O c(R6.H module) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        O6.h item = module.n();
        I7.O item2 = item.W();
        kotlin.jvm.internal.p.e((Object) item2, "getStringType(...)");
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
