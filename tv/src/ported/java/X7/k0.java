package X7;

/** CancellableContinuationImpl.kt */
public final class k0 extends X7.j {
    public final kotlin.jvm.functions.Function1 e;

    public k0(kotlin.jvm.functions.Function1 function1) {
        super();
        this.e = function1;
    }

    public void c(Throwable throwable) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        function1.invoke((Object) throwable);
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.c(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InvokeOnCancel[");
        kotlin.jvm.functions.Function1 function1 = this.e;
        String text = X7.K.a((Object) function1);
        stringBuilder.append(text);
        stringBuilder.append((char) 64);
        String text2 = X7.K.b((Object) this);
        stringBuilder.append(text2);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
