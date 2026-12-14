package I2;

/** HomeViewModel.kt */
public final class G$J extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.G e;

    public G$J(I2.G item) {
        super(1);
        this.e = item;
    }

    public final void a(t7.a task) {
        kotlin.jvm.internal.p.g((Object) task, "task");
        I2.G item = this.e;
        m3.L item2 = I2.G.u(item);
        ((m3.P) item2).d(task);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
