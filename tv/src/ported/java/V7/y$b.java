package V7;

/** Strings.kt */
public final class y$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final java.util.List e;
    public final boolean i;

    public y$b(java.util.List list, boolean flag) {
        super(2);
        this.e = list;
        this.i = flag;
    }

    public final m6.n a(CharSequence charSequence, int value) {
        kotlin.jvm.internal.p.f((Object) charSequence, "$this$$receiver");
        java.util.List list = this.e;
        boolean flag = this.i;
        m6.n item = V7.y.L(charSequence, (java.util.Collection) list, value, flag, false);
        if (item == null) {
            return null;
        }
        Object object = item.c();
        Object object2 = item.d();
        String text = (String) object2;
        int value2 = text.length();
        Integer integer = Integer.valueOf(value2);
        m6.n item2 = m6.t.a(object, (Object) integer);
        return item2;
    }

    public Object invoke(Object object, Object object2) {
        CharSequence charSequence = (CharSequence) object;
        Number number = (Number) object2;
        int value = number.intValue();
        m6.n item = this.a(charSequence, value);
        return item;
    }
}
