package com.fasterxml.jackson.module.kotlin;

import p007A6.JvmClassMapping;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: com.fasterxml.jackson.module.kotlin.KotlinBeanDeserializerModifierKt, reason: use source file name */
/* JADX INFO: compiled from: KotlinBeanDeserializerModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19800bv = {1, 0, 3}, m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002¨\u0006\u0004"}, m19802d2 = {"objectSingletonInstance", "", "beanClass", "Ljava/lang/Class;", "jackson-module-kotlin"}, m19803k = 2, m19804mv = {1, 4, 0})
public final class KotlinBeanDeserializerModifier2 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Object objectSingletonInstance(Class<?> cls) {
        if (KotlinModule2.isKotlinClass(cls)) {
            return JvmClassMapping.m222e(cls).mo3864p();
        }
        return null;
    }
}
