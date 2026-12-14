package P8;

/** JobSupport.kt */
public final class m0 extends P8.t0 {
    public final kotlin.jvm.functions.Function1 l;

    public m0(kotlin.jvm.functions.Function1 function1) {
        super();
        this.l = function1;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.t(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public void t(Throwable throwable) {
        kotlin.jvm.functions.Function1 function1 = this.l;
        function1.invoke((Object) throwable);
    }
}
