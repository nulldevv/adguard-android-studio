package P8;

/** CancellableContinuationImpl.kt */
public final class k0 extends P8.j {
    public final kotlin.jvm.functions.Function1 e;

    public k0(kotlin.jvm.functions.Function1 function1) {
        super();
        this.e = function1;
    }

    public void d(Throwable throwable) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        function1.invoke((Object) throwable);
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.d(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InvokeOnCancel[");
        kotlin.jvm.functions.Function1 function1 = this.e;
        String text = P8.K.a((Object) function1);
        stringBuilder.append(text);
        stringBuilder.append((char) 64);
        String text2 = P8.K.b((Object) this);
        stringBuilder.append(text2);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
