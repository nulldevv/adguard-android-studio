package p062G7;

import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G7.a, reason: use source file name */
/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public class DeserializedAnnotations implements Annotations3 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ KProperty4<Object>[] f1507i = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(DeserializedAnnotations.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: e */
    public final storage5 f1508e;

    public DeserializedAnnotations(StorageManager storageManager, InterfaceC0107a<? extends List<? extends AnnotationDescriptor>> compute) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(compute, "compute");
        this.f1508e = storageManager.mo2302a(compute);
    }

    /* JADX INFO: renamed from: a */
    private final List<AnnotationDescriptor> m1764a() {
        return (List) storage7.m2346a(this.f1508e, this, f1507i[0]);
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: T */
    public boolean mo1765T(FqName fqName) {
        return Annotations3.b.m6147b(this, fqName);
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo1766f(FqName fqName) {
        return Annotations3.b.m6146a(this, fqName);
    }

    @Override // p169S6.Annotations3
    public boolean isEmpty() {
        return m1764a().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return m1764a().iterator();
    }
}
