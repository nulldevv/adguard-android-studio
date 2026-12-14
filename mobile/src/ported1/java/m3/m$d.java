package m3;

/** DefaultThreading.android.kt */
public final class m$d extends kotlin.jvm.internal.r implements t7.a {
    public final m3.m e;

    public m$d(m3.m item) {
        super(0);
        this.e = item;
    }

    public final m3.z a() {
        m3.m item = this.e;
        kotlin.jvm.functions.Function2 function2 = m3.m.e(item);
        m3.m item2 = this.e;
        e7.g item3 = m3.m.f(item2);
        m3.m$d$a item4 = new m3.m$d$a((Object) item3);
        return new m3.z(function2, (t7.a) item4);
    }

    public Object invoke() {
        m3.z item = this.a();
        return item;
    }
}
