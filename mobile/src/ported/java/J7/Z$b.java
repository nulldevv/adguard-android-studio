package J7;

/** ScopesHolderForClass.kt */
public final class Z$b extends kotlin.jvm.internal.r implements t7.a {
    public final J7.Z e;
    public final B8.g i;

    public Z$b(J7.Z item, B8.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final t8.h a() {
        J7.Z item = this.e;
        kotlin.jvm.functions.Function1 function1 = J7.Z.b(item);
        B8.g item2 = this.i;
        Object object = function1.invoke((Object) item2);
        return (t8.h) object;
    }

    public Object invoke() {
        t8.h item = this.a();
        return item;
    }
}
