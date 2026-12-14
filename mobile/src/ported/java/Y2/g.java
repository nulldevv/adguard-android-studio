package Y2;

/** RandomTextUtils.kt */
public final class g {
    public static final Y2.g a;

    static {
        Y2.g item = new Y2.g();
        a = item;
    }

    public g() {}

    public final String a() {
        return this.b(5, 8);
    }

    public final String b(int value, int value2) {
        java.util.Random random = new java.util.Random();
        int value3 = (value2 - value);
        int value4 = random.nextInt(value3);
        int value5 = (value + value4);
        z7.h item = z7.l.q(0, value5);
        M8.h item2 = f7.q.Z((Iterable) item);
        Y2.g$a item3 = Y2.g$a.e;
        M8.h item4 = M8.k.y(item2, (kotlin.jvm.functions.Function1) item3);
        return M8.k.w(item4, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
    }
}
