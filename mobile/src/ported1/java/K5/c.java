package K5;

/** StringBuilderBase.kt */
public class c {
    public final StringBuilder a;

    public c() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public c(String initialString) {
        kotlin.jvm.internal.p.g((Object) initialString, "initialString");
        StringBuilder stringBuilder = new StringBuilder();
        this.a = stringBuilder;
        int value = ((CharSequence) initialString).length();
        if (value <= 0) {
            return;
        }
        stringBuilder.append(initialString);
    }

    public c(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? "" : text));
    }

    public final void a(Object value) {
        kotlin.jvm.internal.p.g(value, "value");
        StringBuilder stringBuilder = this.a;
        String text = value.toString();
        stringBuilder.append(text);
    }

    public final void b() {
        StringBuilder stringBuilder = this.a;
        stringBuilder.append((char) 10);
        kotlin.jvm.internal.p.f((Object) stringBuilder, "append(...)");
    }

    public String c() {
        StringBuilder stringBuilder = this.a;
        String text = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text, "toString(...)");
        return text;
    }

    public final boolean d() {
        StringBuilder stringBuilder = this.a;
        int value = ((CharSequence) stringBuilder).length();
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = this.a;
        String text = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text, "toString(...)");
        return text;
    }
}
