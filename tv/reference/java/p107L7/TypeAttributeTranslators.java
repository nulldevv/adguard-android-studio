package p107L7;

import java.util.List;
import p080I7.TypeAttributeTranslator;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L7.a, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributeTranslators.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAttributeTranslators {

    /* JADX INFO: renamed from: a */
    public final List<TypeAttributeTranslator> f3259a;

    /* JADX WARN: Multi-variable type inference failed */
    public TypeAttributeTranslators(List<? extends TypeAttributeTranslator> translators) {
        Intrinsics.m19859f(translators, "translators");
        this.f3259a = translators;
    }

    /* JADX INFO: renamed from: a */
    public final List<TypeAttributeTranslator> m3980a() {
        return this.f3259a;
    }
}
