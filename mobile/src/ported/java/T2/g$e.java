package T2;

/** RequestDetailsViewModel.kt */
public final class g$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T2.g e;

    public g$e(T2.g item) {
        super(1);
        this.e = item;
    }

    public final p1.a a(int value) {
        T2.g item = this.e;
        com.adguard.android.management.filtering.a item2 = T2.g.d(item);
        p1.d item3 = item2.L3(value);
        if (item3 == null) {
            return null;
        }
        p1.a item4 = item3.a();
        return item4;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        p1.a item = this.a(value);
        return item;
    }
}
