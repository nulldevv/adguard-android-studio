package p068G7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.Variance;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p098J7.ClassKind;
import p098J7.DescriptorVisibilities;
import p098J7.Modality;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.EmptyPackageFragmentDesciptor;
import p128M7.MutableClassDescriptor;
import p128M7.TypeParameterDescriptorImpl;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.Name2;
import p553z8.LockBasedStorageManager;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G7.l, reason: use source file name */
/* JADX INFO: compiled from: suspendFunctionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class suspendFunctionTypes {

    /* JADX INFO: renamed from: a */
    public static final MutableClassDescriptor f2844a;

    static {
        EmptyPackageFragmentDesciptor emptyPackageFragmentDesciptor = new EmptyPackageFragmentDesciptor(ErrorUtils.f890a.m1478i(), StandardNames.f2744q);
        ClassKind classKind = ClassKind.INTERFACE;
        Name2 name2M29870g = StandardNames.f2747t.m29870g();
        SourceElement sourceElement = SourceElement.f5860a;
        StorageManager storageManager = LockBasedStorageManager.f42524e;
        MutableClassDescriptor mutableClassDescriptor = new MutableClassDescriptor(emptyPackageFragmentDesciptor, classKind, false, false, name2M29870g, sourceElement, storageManager);
        mutableClassDescriptor.m8152J0(Modality.ABSTRACT);
        mutableClassDescriptor.m8154L0(DescriptorVisibilities.f5889e);
        mutableClassDescriptor.m8153K0(CollectionsJVM.m28616e(TypeParameterDescriptorImpl.m7977O0(mutableClassDescriptor, Annotations3.f6132a.m7218b(), false, Variance.IN_VARIANCE, Name2.m29897j("T"), 0, storageManager)));
        mutableClassDescriptor.m8150H0();
        f2844a = mutableClassDescriptor;
    }

    /* JADX INFO: renamed from: a */
    public static final KotlinType4 m4029a(KotlinType2 suspendFunType) {
        Intrinsics3.m34267g(suspendFunType, "suspendFunType");
        functionTypes.m3916r(suspendFunType);
        KotlinBuiltIns kotlinBuiltInsM3302i = TypeUtils2.m3302i(suspendFunType);
        Annotations3 annotations = suspendFunType.getAnnotations();
        KotlinType2 kotlinType2M3909k = functionTypes.m3909k(suspendFunType);
        List<KotlinType2> listM3903e = functionTypes.m3903e(suspendFunType);
        List<TypeProjection> listM3911m = functionTypes.m3911m(suspendFunType);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3911m, 10));
        Iterator<T> it = listM3911m.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        TypeAttributes2 typeAttributes2M411i = TypeAttributes2.f335i.m411i();
        TypeConstructor typeConstructorMo4437h = f2844a.mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        List listM28175I0 = _Collections.m28175I0(arrayList, KotlinTypeFactory.m304j(typeAttributes2M411i, typeConstructorMo4437h, CollectionsJVM.m28616e(TypeUtils2.m3294a(functionTypes.m3910l(suspendFunType))), false, null, 16, null));
        KotlinType4 kotlinType4M3967I = TypeUtils2.m3302i(suspendFunType).m3967I();
        Intrinsics3.m34266f(kotlinType4M3967I, "getNullableAnyType(...)");
        return functionTypes.m3900b(kotlinBuiltInsM3302i, annotations, kotlinType2M3909k, listM3903e, listM28175I0, null, kotlinType4M3967I, (128 & 128) != 0 ? false : false).mo262N0(suspendFunType.mo254K0());
    }
}
