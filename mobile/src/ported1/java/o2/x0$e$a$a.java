package o2;

/** SettingConfirmations.kt */
public final class x0$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.x0 e;

    public x0$e$a$a(o2.x0 item) {
        super(1);
        this.e = item;
    }

    public final void a(kotlin.jvm.functions.Function2 onRead) {
        kotlin.jvm.internal.p.g((Object) onRead, "onRead");
        o2.o item = o2.o.a;
        m3.L item2 = item.b();
        o2.x0 item3 = this.e;
        o2.x0$e$a$a$a item4 = new o2.x0$e$a$a$a(item3, onRead);
        ((m3.P) item2).d((t7.a) item4);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function2 function2 = (kotlin.jvm.functions.Function2) object;
        this.a(function2);
        e7.E item = e7.E.a;
        return item;
    }
}
