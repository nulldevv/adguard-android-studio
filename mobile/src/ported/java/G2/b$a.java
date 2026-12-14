package G2;

/** ConstructIEIIExtensions.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final t7.a e;

    public b$a(t7.a item) {
        super(2);
        this.e = item;
    }

    public final Boolean a(int value, android.view.KeyEvent keyEvent) {
        if (value != 6) {
            return Boolean.valueOf(false);
        }
        t7.a item = this.e;
        item.invoke();
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.KeyEvent keyEvent = (android.view.KeyEvent) object2;
        Boolean item = this.a(value, keyEvent);
        return item;
    }
}
