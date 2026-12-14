package V7;

/** Strings.kt */
public final class y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final char[] e;
    public final boolean i;

    public y$a(char[] array, boolean flag) {
        super(2);
        this.e = array;
        this.i = flag;
    }

    public final m6.n a(CharSequence charSequence, int value) {
        kotlin.jvm.internal.p.f((Object) charSequence, "$this$$receiver");
        char[] array = this.e;
        boolean flag = this.i;
        int value2 = V7.y.d0(charSequence, array, value, flag);
        if (value2 >= 0) {
            Integer integer = Integer.valueOf(value2);
            Integer integer2 = Integer.valueOf(1);
            return m6.t.a((Object) integer, (Object) integer2);
        }
        return null;
    }

    public Object invoke(Object object, Object object2) {
        CharSequence charSequence = (CharSequence) object;
        Number number = (Number) object2;
        int value = number.intValue();
        m6.n item = this.a(charSequence, value);
        return item;
    }
}
