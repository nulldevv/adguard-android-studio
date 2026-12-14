package E1;

/** SamsungPaySettingsStorageImpl.kt */
public final class T implements E1.S {
    public final o4.b a;
    public Boolean b;

    public T(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean B0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.EnableSamsungPayDetection;
        Boolean item3 = this.b;
        return item.s((e4.c) item2, item3);
    }

    public void C0(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.EnableSamsungPayDetection;
        item2.m((e4.c) item3, item);
    }
}
