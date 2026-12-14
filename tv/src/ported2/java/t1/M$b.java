package t1;

/** PlusSettingsStorageImpl.kt */
public final class M$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public M$b(Object object) {
        super(1, object, a3.c.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
    }

    public Object invoke(Object object) {
        a3.b item = (a3.b) object;
        String text = this.t(item);
        return text;
    }

    public final String t(a3.b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        a3.c item = (a3.c) object;
        return item.c(p0);
    }
}
