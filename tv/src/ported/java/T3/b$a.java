package T3;

/** ConstructLEITExtensions.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final B6.a e;

    public b$a(B6.a item) {
        super(2);
        this.e = item;
    }

    public final Boolean a(int value, android.view.KeyEvent keyEvent) {
        if (value != 6) {
            return Boolean.FALSE;
        }
        B6.a item = this.e;
        item.invoke();
        return Boolean.TRUE;
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.view.KeyEvent keyEvent = (android.view.KeyEvent) object2;
        Boolean item = this.a(value, keyEvent);
        return item;
    }
}
