package N8;

/** Strings.kt */
public final class y$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final java.util.List e;
    public final boolean i;

    public y$b(java.util.List list, boolean flag) {
        super(2);
        this.e = list;
        this.i = flag;
    }

    public final e7.n a(CharSequence charSequence, int value) {
        kotlin.jvm.internal.p.g((Object) charSequence, "$this$$receiver");
        java.util.List list = this.e;
        boolean flag = this.i;
        e7.n item = N8.y.L(charSequence, (java.util.Collection) list, value, flag, false);
        if (item == null) {
            return null;
        }
        Object object = item.c();
        Object object2 = item.d();
        String text = (String) object2;
        int value2 = text.length();
        Integer integer = Integer.valueOf(value2);
        e7.n item2 = e7.t.a(object, (Object) integer);
        return item2;
    }

    public Object invoke(Object object, Object object2) {
        CharSequence charSequence = (CharSequence) object;
        Number number = (Number) object2;
        int value = number.intValue();
        e7.n item = this.a(charSequence, value);
        return item;
    }
}
