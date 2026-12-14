package W4;

/** ConstructLEITExtensions.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final t7.a e;

    public c$a(t7.a item) {
        super(2);
        this.e = item;
    }

    public final Boolean a(int value, android.view.KeyEvent keyEvent) {
        if (value != 6) {
            return Boolean.FALSE;
        }
        t7.a item = this.e;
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
