package d2;

/** RandomTextUtils.kt */
public final class g {
    public static final d2.g a;

    static {
        d2.g item = new d2.g();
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
        H6.h item = H6.l.o(0, value5);
        U7.h item2 = n6.q.Z((Iterable) item);
        d2.g$a item3 = d2.g$a.e;
        U7.h item4 = U7.k.y(item2, (kotlin.jvm.functions.Function1) item3);
        return U7.k.w(item4, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
    }
}
