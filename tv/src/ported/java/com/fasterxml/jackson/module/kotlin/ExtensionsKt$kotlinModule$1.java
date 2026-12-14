package com.fasterxml.jackson.module.kotlin;

/** Extensions.kt */
final class ExtensionsKt$kotlinModule$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.fasterxml.jackson.module.kotlin.ExtensionsKt$kotlinModule$1 INSTANCE;

    static {
        com.fasterxml.jackson.module.kotlin.ExtensionsKt$kotlinModule$1 item = new com.fasterxml.jackson.module.kotlin.ExtensionsKt$kotlinModule$1();
        INSTANCE = item;
    }

    public ExtensionsKt$kotlinModule$1() {
        super(1);
    }

    public Object invoke(Object object) {
        com.fasterxml.jackson.module.kotlin.KotlinModule$Builder builder = (com.fasterxml.jackson.module.kotlin.KotlinModule$Builder) object;
        this.invoke(builder);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(com.fasterxml.jackson.module.kotlin.KotlinModule$Builder builder) {
        kotlin.jvm.internal.p.f((Object) builder, "$receiver");
    }
}
