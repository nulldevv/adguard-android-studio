package J7;

/** ScopesHolderForClass.kt */
public final class Z$c extends kotlin.jvm.internal.r implements t7.a {
    public final J7.Z e;

    public Z$c(J7.Z item) {
        super(0);
        this.e = item;
    }

    public final t8.h a() {
        J7.Z item = this.e;
        kotlin.jvm.functions.Function1 function1 = J7.Z.b(item);
        J7.Z item2 = this.e;
        B8.g item3 = J7.Z.a(item2);
        Object object = function1.invoke((Object) item3);
        return (t8.h) object;
    }

    public Object invoke() {
        t8.h item = this.a();
        return item;
    }
}
