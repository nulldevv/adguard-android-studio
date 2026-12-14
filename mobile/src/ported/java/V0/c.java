package V0;

/** R8$$SyntheticClass */
public final class c implements java.util.function.Consumer {
    public final kotlin.jvm.functions.Function1 e;

    public c(kotlin.jvm.functions.Function1 function1) {
        this.e = function1;
    }

    public final void accept(Object object) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        byte[] array = (byte[]) object;
        V0.d.f(function1, array);
    }
}
