package com.fasterxml.jackson.module.kotlin;

/** Extensions.kt */
final class ExtensionsKt$jsonMapper$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.fasterxml.jackson.module.kotlin.ExtensionsKt$jsonMapper$1 INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.ExtensionsKt$jsonMapper$1 item = new com.fasterxml.jackson.module.kotlin.ExtensionsKt$jsonMapper$1();
        INSTANCE = item;
    }

    public ExtensionsKt$jsonMapper$1() {
        super(1);
    }

    public Object invoke(Object object) {
        com.fasterxml.jackson.databind.json.JsonMapper$Builder builder = (com.fasterxml.jackson.databind.json.JsonMapper$Builder) object;
        this.invoke(builder);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(com.fasterxml.jackson.databind.json.JsonMapper$Builder builder) {
        kotlin.jvm.internal.p.g((Object) builder, "$receiver");
    }
}
