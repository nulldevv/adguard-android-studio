package p347j7;

import java.util.Collection;
import p080I7.KotlinType2;
import p160R6.ClassDescriptor;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.C, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureMapping implements descriptorBasedTypeSignatureMapping<methodSignatureMapping2> {

    /* JADX INFO: renamed from: a */
    public static final methodSignatureMapping f16289a = new methodSignatureMapping();

    @Override // p347j7.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: a */
    public String mo18874a(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p347j7.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: b */
    public KotlinType2 mo18875b(KotlinType2 kotlinType) {
        Intrinsics.m19859f(kotlinType, "kotlinType");
        return null;
    }

    @Override // p347j7.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: c */
    public String mo18876c(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p347j7.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: d */
    public KotlinType2 mo18877d(Collection<? extends KotlinType2> types) {
        Intrinsics.m19859f(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + _Collections.m21932v0(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // p347j7.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: f */
    public void mo18879f(KotlinType2 kotlinType, ClassDescriptor descriptor) {
        Intrinsics.m19859f(kotlinType, "kotlinType");
        Intrinsics.m19859f(descriptor, "descriptor");
    }

    @Override // p347j7.descriptorBasedTypeSignatureMapping
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo18878e(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        return null;
    }
}
