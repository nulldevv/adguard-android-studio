package p543y8;

import java.util.List;
import p108K7.AnnotationDescriptor;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y8.n, reason: use source file name */
/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedAnnotations2 extends DeserializedAnnotations {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedAnnotations2(StorageManager storageManager, InterfaceC10177a<? extends List<? extends AnnotationDescriptor>> compute) {
        super(storageManager, compute);
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(compute, "compute");
    }

    @Override // p543y8.DeserializedAnnotations, p108K7.Annotations3
    public boolean isEmpty() {
        return false;
    }
}
