package I2;

/** ApplySettingsViewModel.kt */
public final class j$j extends kotlin.jvm.internal.r implements t7.a {
    public final I2.j e;
    public final I2.j$c i;

    public j$j(I2.j item, I2.j$c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        I2.j item = this.e;
        java.util.HashMap hashMap = I2.j.c(item);
        I2.j$c item2 = this.i;
        Object object = hashMap.get((Object) item2);
        Boolean item3 = (Boolean) object;
        if (item3 != null) {
            return item3;
        }
        return Boolean.TRUE;
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
