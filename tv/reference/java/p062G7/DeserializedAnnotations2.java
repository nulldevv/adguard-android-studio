package p062G7;

import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p169S6.AnnotationDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G7.n, reason: use source file name */
/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedAnnotations2 extends DeserializedAnnotations {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedAnnotations2(StorageManager storageManager, InterfaceC0107a<? extends List<? extends AnnotationDescriptor>> compute) {
        super(storageManager, compute);
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(compute, "compute");
    }

    @Override // p062G7.DeserializedAnnotations, p169S6.Annotations3
    public boolean isEmpty() {
        return false;
    }
}
