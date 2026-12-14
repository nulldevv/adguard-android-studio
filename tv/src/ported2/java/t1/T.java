package t1;

/** SamsungPaySettingsStorageImpl.kt */
public final class T implements t1.S {
    public final r3.b a;
    public Boolean b;

    public T(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean w() {
        r3.b item = this.a;
        o1.p item2 = o1.p.EnableSamsungPayDetection;
        Boolean item3 = this.b;
        return item.a((h3.c) item2, item3);
    }
}
