package X7;

/** JobSupport.kt */
public final class m0 extends X7.t0 {
    public final kotlin.jvm.functions.Function1 l;

    public m0(kotlin.jvm.functions.Function1 function1) {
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
        kotlin.jvm.functions.Function1 function1 = this.l;
        function1.invoke((Object) throwable);
    }
}
