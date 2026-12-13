package p284b8;

import java.util.Collection;
import p009A8.KotlinType2;
import p098J7.ClassDescriptor;
import p334f7._Collections;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.C, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureMapping implements descriptorBasedTypeSignatureMapping<methodSignatureMapping2> {

    /* JADX INFO: renamed from: a */
    public static final methodSignatureMapping f14324a = new methodSignatureMapping();

    @Override // p284b8.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: a */
    public String mo15703a(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p284b8.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: b */
    public String mo15704b(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p284b8.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: c */
    public KotlinType2 mo15705c(Collection<? extends KotlinType2> types) {
        Intrinsics3.m34267g(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + _Collections.m28223u0(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // p284b8.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: d */
    public KotlinType2 mo15706d(KotlinType2 kotlinType) {
        Intrinsics3.m34267g(kotlinType, "kotlinType");
        return null;
    }

    @Override // p284b8.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: f */
    public void mo15708f(KotlinType2 kotlinType, ClassDescriptor descriptor) {
        Intrinsics3.m34267g(kotlinType, "kotlinType");
        Intrinsics3.m34267g(descriptor, "descriptor");
    }

    @Override // p284b8.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo15707e(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        return null;
    }
}
