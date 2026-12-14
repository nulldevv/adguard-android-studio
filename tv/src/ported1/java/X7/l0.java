package X7;

/** JobSupport.kt */
public final class l0 extends X7.p0 {
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater m;
    private volatile int _invoked;
    public final kotlin.jvm.functions.Function1 l;

    static {
        Class type = X7.l0.class;
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(type, "_invoked");
        m = atomicIntegerFieldUpdater;
    }

    public l0(kotlin.jvm.functions.Function1 function1) {
        super();
        this.l = function1;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.t(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public void t(Throwable throwable) {
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = X7.l0.m;
        boolean flag = atomicIntegerFieldUpdater.compareAndSet((Object) this, 0, 1);
        if (!flag) {
            return;
        }
        kotlin.jvm.functions.Function1 function1 = this.l;
        function1.invoke((Object) throwable);
    }
}
