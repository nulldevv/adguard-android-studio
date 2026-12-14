package m3;

/** DefaultThreading.android.kt */
public final class m$b extends kotlin.jvm.internal.r implements t7.a {
    public final m3.m e;

    public m$b(m3.m item) {
        super(0);
        this.e = item;
    }

    public final m3.D a() {
        m3.m item = this.e;
        long value = m3.m.d(item);
        m3.m item2 = this.e;
        kotlin.jvm.functions.Function2 function2 = m3.m.e(item2);
        m3.m item3 = this.e;
        e7.g item4 = m3.m.f(item3);
        m3.m$b$a item5 = new m3.m$b$a((Object) item4);
        m3.D item6 = new m3.D("background", 10, value, function2, (t7.a) item5);
        return item6;
    }

    public Object invoke() {
        m3.D item = this.a();
        return item;
    }
}
