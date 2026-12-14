package V7;

/** Strings.kt */
public final class e implements U7.h {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final kotlin.jvm.functions.Function2 d;

    public e(CharSequence input, int value, int value2, kotlin.jvm.functions.Function2 getNextMatch) {
        kotlin.jvm.internal.p.f((Object) input, "input");
        kotlin.jvm.internal.p.f((Object) getNextMatch, "getNextMatch");
        this.a = input;
        this.b = value;
        this.c = value2;
        this.d = getNextMatch;
    }

    public static final kotlin.jvm.functions.Function2 b(V7.e item) {
        return item.d;
    }

    public static final CharSequence c(V7.e item) {
        return item.a;
    }

    public static final int d(V7.e item) {
        return item.c;
    }

    public static final int e(V7.e item) {
        return item.b;
    }

    public java.util.Iterator iterator() {
        V7.e$a item = new V7.e$a(this);
        return item;
    }
}
