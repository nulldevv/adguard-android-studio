package r3;

/** PreferencesAdapter.kt */
public final class b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t4.e$a e;

    public b$a$b(t4.e$a item) {
        super(1);
        this.e = item;
    }

    public final t4.e a(int value) {
        t4.e$a item = this.e;
        return t4.e$a.ofOrNull$default(item, value, (String) null, 2, (Object) null);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        t4.e item = this.a(value);
        return item;
    }
}
