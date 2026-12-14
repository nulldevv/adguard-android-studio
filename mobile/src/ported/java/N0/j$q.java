package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$q extends kotlin.jvm.internal.r implements t7.a {
    public final N0.j e;
    public final int i;

    public j$q(N0.j item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        N0.j item = this.e;
        java.util.HashMap hashMap = N0.j.e(item);
        int value = this.i;
        Integer integer = Integer.valueOf(value);
        hashMap.remove((Object) integer);
        N0.j item2 = this.e;
        java.util.HashMap hashMap2 = N0.j.f(item2);
        int value2 = this.i;
        Integer integer2 = Integer.valueOf(value2);
        hashMap2.remove((Object) integer2);
        N0.j item3 = this.e;
        java.util.HashMap hashMap3 = N0.j.d(item3);
        int value3 = this.i;
        Integer integer3 = Integer.valueOf(value3);
        hashMap3.remove((Object) integer3);
    }
}
