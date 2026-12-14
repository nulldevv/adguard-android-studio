package com.fasterxml.jackson.module.kotlin;

/** Extensions.kt */
final class ExtensionsKt$jacksonObjectMapper$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.fasterxml.jackson.module.kotlin.ExtensionsKt$jacksonObjectMapper$1 INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.ExtensionsKt$jacksonObjectMapper$1 item = new com.fasterxml.jackson.module.kotlin.ExtensionsKt$jacksonObjectMapper$1();
        INSTANCE = item;
    }

    public ExtensionsKt$jacksonObjectMapper$1() {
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
        com.fasterxml.jackson.module.kotlin.KotlinModule kotlinModule = com.fasterxml.jackson.module.kotlin.ExtensionsKt.kotlinModule$default((kotlin.jvm.functions.Function1) null, 1, (Object) null);
        ((com.fasterxml.jackson.databind.cfg.MapperBuilder) builder).addModule((com.fasterxml.jackson.databind.Module) kotlinModule);
    }
}
