package p098J7;

import java.util.List;
import p009A8.TypeProjection;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.T, reason: use source file name */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeParameterUtils {

    /* JADX INFO: renamed from: a */
    public final ClassifierDescriptorWithTypeParameters f5848a;

    /* JADX INFO: renamed from: b */
    public final List<TypeProjection> f5849b;

    /* JADX INFO: renamed from: c */
    public final typeParameterUtils f5850c;

    /* JADX WARN: Multi-variable type inference failed */
    public typeParameterUtils(ClassifierDescriptorWithTypeParameters classifierDescriptor, List<? extends TypeProjection> arguments, typeParameterUtils typeparameterutils) {
        Intrinsics3.m34267g(classifierDescriptor, "classifierDescriptor");
        Intrinsics3.m34267g(arguments, "arguments");
        this.f5848a = classifierDescriptor;
        this.f5849b = arguments;
        this.f5850c = typeparameterutils;
    }

    /* JADX INFO: renamed from: a */
    public final List<TypeProjection> m6893a() {
        return this.f5849b;
    }

    /* JADX INFO: renamed from: b */
    public final ClassifierDescriptorWithTypeParameters m6894b() {
        return this.f5848a;
    }

    /* JADX INFO: renamed from: c */
    public final typeParameterUtils m6895c() {
        return this.f5850c;
    }
}
