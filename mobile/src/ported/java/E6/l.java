package E6;

/** reflection.kt */
public final class l implements E6.g {
    public final kotlin.reflect.KClass a;
    public final Class b;
    public final t7.a c;
    public final java.util.Map d;
    public final String e;
    public final com.squareup.wire.y f;

    public l(kotlin.reflect.KClass messageType, Class builderType, t7.a createBuilder, java.util.Map fields, String text, com.squareup.wire.y syntax) {
        kotlin.jvm.internal.p.g((Object) messageType, "messageType");
        kotlin.jvm.internal.p.g((Object) builderType, "builderType");
        kotlin.jvm.internal.p.g((Object) createBuilder, "createBuilder");
        kotlin.jvm.internal.p.g((Object) fields, "fields");
        kotlin.jvm.internal.p.g((Object) syntax, "syntax");
        this.a = messageType;
        this.b = builderType;
        this.c = createBuilder;
        this.d = fields;
        this.e = text;
        this.f = syntax;
    }

    public void a(com.squareup.wire.m$a builder, int value, com.squareup.wire.d fieldEncoding, Object object) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        kotlin.jvm.internal.p.g((Object) fieldEncoding, "fieldEncoding");
        builder.a(value, fieldEncoding, object);
    }

    public java.util.Map b() {
        return this.d;
    }

    public com.squareup.wire.y c() {
        return this.f;
    }

    public void d(Object object, int value) {
        com.squareup.wire.m item = (com.squareup.wire.m) object;
        this.q(item, value);
    }

    public int e(Object object) {
        com.squareup.wire.m item = (com.squareup.wire.m) object;
        return this.o(item);
    }

    public Object f() {
        com.squareup.wire.m$a item = this.p();
        return item;
    }

    public kotlin.reflect.KClass g() {
        return this.a;
    }

    public Z8.e h(Object object) {
        com.squareup.wire.m item = (com.squareup.wire.m) object;
        return this.r(item);
    }

    public String i() {
        return this.e;
    }

    public void j(Object object) {
        com.squareup.wire.m$a item = (com.squareup.wire.m$a) object;
        this.n(item);
    }

    public void k(Object object, int value, com.squareup.wire.d item, Object object2) {
        com.squareup.wire.m$a item2 = (com.squareup.wire.m$a) object;
        this.a(item2, value, item, object2);
    }

    public Object l(Object object) {
        com.squareup.wire.m$a item = (com.squareup.wire.m$a) object;
        com.squareup.wire.m item2 = this.m(item);
        return item2;
    }

    public com.squareup.wire.m m(com.squareup.wire.m$a builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        return builder.b();
    }

    public void n(com.squareup.wire.m$a builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        builder.d();
    }

    public int o(com.squareup.wire.m message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        return message.getCachedSerializedSize$wire_runtime();
    }

    public com.squareup.wire.m$a p() {
        t7.a item = this.c;
        Object object = item.invoke();
        return (com.squareup.wire.m$a) object;
    }

    public void q(com.squareup.wire.m message, int value) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        message.setCachedSerializedSize$wire_runtime(value);
    }

    public Z8.e r(com.squareup.wire.m message) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        return message.unknownFields();
    }
}
