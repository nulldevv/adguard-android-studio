package y8;

/** DeserializedMemberScope.kt */
public final class h$c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final y8.h$c e;

    public h$c$c(y8.h$c item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(i8.f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        y8.h$c item = this.e;
        return y8.h$c.h(item, it);
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
