package N8;

/** Strings.kt */
public final class e implements M8.h {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final kotlin.jvm.functions.Function2 d;

    public e(CharSequence input, int value, int value2, kotlin.jvm.functions.Function2 getNextMatch) {
        kotlin.jvm.internal.p.g((Object) input, "input");
        kotlin.jvm.internal.p.g((Object) getNextMatch, "getNextMatch");
        this.a = input;
        this.b = value;
        this.c = value2;
        this.d = getNextMatch;
    }

    public static final kotlin.jvm.functions.Function2 c(N8.e item) {
        return item.d;
    }

    public static final CharSequence d(N8.e item) {
        return item.a;
    }

    public static final int e(N8.e item) {
        return item.c;
    }

    public static final int f(N8.e item) {
        return item.b;
    }

    public java.util.Iterator iterator() {
        N8.e$a item = new N8.e$a(this);
        return item;
    }
}
