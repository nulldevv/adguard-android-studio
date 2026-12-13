package p347j7;

import p044E7.ClassData;
import p044E7.ClassDataFinder;
import p170S7.deserializationHelpers;
import p417q7.ClassId;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.k, reason: use source file name */
/* JADX INFO: compiled from: JavaClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    public final KotlinClassFinder f16368a;

    /* JADX INFO: renamed from: b */
    public final DeserializedDescriptorResolver f16369b;

    public JavaClassDataFinder(KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver) {
        Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.m19859f(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f16368a = kotlinClassFinder;
        this.f16369b = deserializedDescriptorResolver;
    }

    @Override // p044E7.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo1270a(ClassId classId) {
        Intrinsics.m19859f(classId, "classId");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM19016b = KotlinClassFinder2.m19016b(this.f16368a, classId, deserializationHelpers.m6170a(this.f16369b.m18963d().m1288g()));
        if (kotlinJvmBinaryClassM19016b == null) {
            return null;
        }
        Intrinsics.m19854a(kotlinJvmBinaryClassM19016b.mo7378j(), classId);
        return this.f16369b.m18969j(kotlinJvmBinaryClassM19016b);
    }
}
