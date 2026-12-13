package p543y8;

import java.util.Iterator;
import java.util.List;
import p008A7.KProperty4;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p368i8.FqName;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y8.a, reason: use source file name */
/* JADX INFO: compiled from: DeserializedAnnotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public class DeserializedAnnotations implements Annotations3 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ KProperty4<Object>[] f42106i = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(DeserializedAnnotations.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: e */
    public final storage5 f42107e;

    public DeserializedAnnotations(StorageManager storageManager, InterfaceC10177a<? extends List<? extends AnnotationDescriptor>> compute) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(compute, "compute");
        this.f42107e = storageManager.mo40849f(compute);
    }

    /* JADX INFO: renamed from: a */
    private final List<AnnotationDescriptor> m40450a() {
        return (List) storage7.m40888a(this.f42107e, this, f42106i[0]);
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: E0 */
    public boolean mo7215E0(FqName fqName) {
        return Annotations3.b.m7221b(this, fqName);
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: f */
    public AnnotationDescriptor mo7216f(FqName fqName) {
        return Annotations3.b.m7220a(this, fqName);
    }

    @Override // p108K7.Annotations3
    public boolean isEmpty() {
        return m40450a().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return m40450a().iterator();
    }
}
