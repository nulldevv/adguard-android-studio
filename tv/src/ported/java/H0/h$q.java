package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$q extends kotlin.jvm.internal.r implements B6.a {
    public final H0.h e;
    public final int i;

    public h$q(H0.h item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        H0.h item = this.e;
        java.util.HashMap hashMap = H0.h.e(item);
        int value = this.i;
        Integer integer = Integer.valueOf(value);
        hashMap.remove((Object) integer);
        H0.h item2 = this.e;
        java.util.HashMap hashMap2 = H0.h.f(item2);
        int value2 = this.i;
        Integer integer2 = Integer.valueOf(value2);
        hashMap2.remove((Object) integer2);
        H0.h item3 = this.e;
        java.util.HashMap hashMap3 = H0.h.d(item3);
        int value3 = this.i;
        Integer integer3 = Integer.valueOf(value3);
        hashMap3.remove((Object) integer3);
    }
}
