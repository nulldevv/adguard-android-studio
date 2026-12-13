package p284b8;

import p109K8.deserializationHelpers;
import p368i8.ClassId;
import p522w8.ClassData;
import p522w8.ClassDataFinder;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.k, reason: use source file name */
/* JADX INFO: compiled from: JavaClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    public final KotlinClassFinder f14403a;

    /* JADX INFO: renamed from: b */
    public final DeserializedDescriptorResolver f14404b;

    public JavaClassDataFinder(KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver) {
        Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics3.m34267g(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f14403a = kotlinClassFinder;
        this.f14404b = deserializedDescriptorResolver;
    }

    @Override // p522w8.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo15816a(ClassId classId) {
        Intrinsics3.m34267g(classId, "classId");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM15859b = KotlinClassFinder2.m15859b(this.f14403a, classId, deserializationHelpers.m7244a(this.f14404b.m15803d().m39652g()));
        if (kotlinJvmBinaryClassM15859b == null) {
            return null;
        }
        Intrinsics3.m34262b(kotlinJvmBinaryClassM15859b.mo9309j(), classId);
        return this.f14404b.m15809j(kotlinJvmBinaryClassM15859b);
    }
}
