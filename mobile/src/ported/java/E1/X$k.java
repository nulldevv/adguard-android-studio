package E1;

/** UiSettingsStorageImpl.kt */
public final class X$k extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public X$k(Object object) {
        super(1, object, X3.c.class, "serialize", "serialize(Lcom/adguard/mobile/multikit/common/serialization/json/JsonSerializable;)Ljava/lang/String;", 0);
    }

    public final String b(X3.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        X3.c item = (X3.c) object;
        return item.c(p0);
    }

    public Object invoke(Object object) {
        X3.b item = (X3.b) object;
        String text = this.b(item);
        return text;
    }
}
