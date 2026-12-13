package p160R6;

import java.util.List;
import p080I7.TypeProjection;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.T, reason: use source file name */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeParameterUtils {

    /* JADX INFO: renamed from: a */
    public final ClassifierDescriptorWithTypeParameters f5085a;

    /* JADX INFO: renamed from: b */
    public final List<TypeProjection> f5086b;

    /* JADX INFO: renamed from: c */
    public final typeParameterUtils f5087c;

    /* JADX WARN: Multi-variable type inference failed */
    public typeParameterUtils(ClassifierDescriptorWithTypeParameters classifierDescriptor, List<? extends TypeProjection> arguments, typeParameterUtils typeparameterutils) {
        Intrinsics.m19859f(classifierDescriptor, "classifierDescriptor");
        Intrinsics.m19859f(arguments, "arguments");
        this.f5085a = classifierDescriptor;
        this.f5086b = arguments;
        this.f5087c = typeparameterutils;
    }

    /* JADX INFO: renamed from: a */
    public final List<TypeProjection> m5777a() {
        return this.f5086b;
    }

    /* JADX INFO: renamed from: b */
    public final ClassifierDescriptorWithTypeParameters m5778b() {
        return this.f5085a;
    }

    /* JADX INFO: renamed from: c */
    public final typeParameterUtils m5779c() {
        return this.f5087c;
    }
}
