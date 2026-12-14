package q2;

/** Butler.kt */
public final class c$b implements a6.c {
    public final kotlin.jvm.functions.Function1 e;

    public c$b(kotlin.jvm.functions.Function1 function1) {
        this.e = function1;
    }

    public final void a(Throwable it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        F2.n item = q2.d.f();
        kotlin.jvm.functions.Function1 function1 = this.e;
        Class type = function1.getClass();
        String text = type.getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Uncaught error inside Butler Observable. The subscriber\'s lambda class is ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        item.error(text2, it);
    }

    public void accept(Object object) {
        Throwable throwable = (Throwable) object;
        this.a(throwable);
    }
}
