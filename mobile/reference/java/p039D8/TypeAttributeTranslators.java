package p039D8;

import java.util.List;
import p009A8.TypeAttributeTranslator;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D8.a, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributeTranslators.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributeTranslators {

    /* JADX INFO: renamed from: a */
    public final List<TypeAttributeTranslator> f1371a;

    /* JADX WARN: Multi-variable type inference failed */
    public TypeAttributeTranslators(List<? extends TypeAttributeTranslator> translators) {
        Intrinsics3.m34267g(translators, "translators");
        this.f1371a = translators;
    }

    /* JADX INFO: renamed from: a */
    public final List<TypeAttributeTranslator> m2137a() {
        return this.f1371a;
    }
}
