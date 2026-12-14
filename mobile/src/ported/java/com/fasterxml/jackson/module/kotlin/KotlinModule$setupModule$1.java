package com.fasterxml.jackson.module.kotlin;

/** KotlinModule.kt */
final class KotlinModule$setupModule$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    final com.fasterxml.jackson.databind.Module$SetupContext $context;

    public KotlinModule$setupModule$1(com.fasterxml.jackson.databind.Module$SetupContext setupContext) {
        super(2);
        this.$context = setupContext;
    }

    public Object invoke(Object object, Object object2) {
        Class type = (Class) object;
        Class type2 = (Class) object2;
        this.invoke(type, type2);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Class clazz, Class mixin) {
        kotlin.jvm.internal.p.g((Object) clazz, "clazz");
        kotlin.jvm.internal.p.g((Object) mixin, "mixin");
        com.fasterxml.jackson.databind.Module$SetupContext setupContext = this.$context;
        setupContext.setMixInAnnotations(clazz, mixin);
    }
}
