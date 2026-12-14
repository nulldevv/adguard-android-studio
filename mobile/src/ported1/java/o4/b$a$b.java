package o4;

/** PreferencesAdapter.kt */
public final class b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final x5.e$a e;

    public b$a$b(x5.e$a item) {
        super(1);
        this.e = item;
    }

    public final x5.e a(int value) {
        x5.e$a item = this.e;
        return x5.e$a.ofOrNull$default(item, value, (String) null, 2, (Object) null);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        x5.e item = this.a(value);
        return item;
    }
}
