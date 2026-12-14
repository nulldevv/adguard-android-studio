package R6;

/** ScopesHolderForClass.kt */
public final class Z$c extends kotlin.jvm.internal.r implements B6.a {
    public final R6.Z e;

    public Z$c(R6.Z item) {
        super(0);
        this.e = item;
    }

    public final B7.h a() {
        R6.Z item = this.e;
        kotlin.jvm.functions.Function1 function1 = R6.Z.b(item);
        R6.Z item2 = this.e;
        J7.g item3 = R6.Z.a(item2);
        Object object = function1.invoke((Object) item3);
        return (B7.h) object;
    }

    public Object invoke() {
        B7.h item = this.a();
        return item;
    }
}
