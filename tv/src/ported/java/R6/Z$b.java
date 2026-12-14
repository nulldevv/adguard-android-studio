package R6;

/** ScopesHolderForClass.kt */
public final class Z$b extends kotlin.jvm.internal.r implements B6.a {
    public final R6.Z e;
    public final J7.g i;

    public Z$b(R6.Z item, J7.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final B7.h a() {
        R6.Z item = this.e;
        kotlin.jvm.functions.Function1 function1 = R6.Z.b(item);
        J7.g item2 = this.i;
        Object object = function1.invoke((Object) item2);
        return (B7.h) object;
    }

    public Object invoke() {
        B7.h item = this.a();
        return item;
    }
}
