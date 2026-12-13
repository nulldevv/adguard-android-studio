package p133O6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p071H7.LockBasedStorageManager;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.Variance;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p160R6.ClassKind;
import p160R6.DescriptorVisibilities;
import p160R6.Modality;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.EmptyPackageFragmentDesciptor;
import p187U6.MutableClassDescriptor;
import p187U6.TypeParameterDescriptorImpl;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O6.l, reason: use source file name */
/* JADX INFO: compiled from: suspendFunctionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class suspendFunctionTypes {

    /* JADX INFO: renamed from: a */
    public static final MutableClassDescriptor f4178a;

    static {
        EmptyPackageFragmentDesciptor emptyPackageFragmentDesciptor = new EmptyPackageFragmentDesciptor(ErrorUtils.f2803a.m3463i(), StandardNames.f4078q);
        ClassKind classKind = ClassKind.INTERFACE;
        Name2 name2M23567g = StandardNames.f4081t.m23567g();
        SourceElement sourceElement = SourceElement.f5097a;
        StorageManager storageManager = LockBasedStorageManager.f1949e;
        MutableClassDescriptor mutableClassDescriptor = new MutableClassDescriptor(emptyPackageFragmentDesciptor, classKind, false, false, name2M23567g, sourceElement, storageManager);
        mutableClassDescriptor.m6844J0(Modality.ABSTRACT);
        mutableClassDescriptor.m6846L0(DescriptorVisibilities.f5126e);
        mutableClassDescriptor.m6845K0(CollectionsJVM.m22317e(TypeParameterDescriptorImpl.m6675O0(mutableClassDescriptor, Annotations3.f5341b.m6144b(), false, Variance.IN_VARIANCE, Name2.m23594j("T"), 0, storageManager)));
        mutableClassDescriptor.m6842H0();
        f4178a = mutableClassDescriptor;
    }

    /* JADX INFO: renamed from: a */
    public static final KotlinType4 m4970a(KotlinType2 suspendFunType) {
        Intrinsics.m19859f(suspendFunType, "suspendFunType");
        functionTypes.m4857r(suspendFunType);
        KotlinBuiltIns kotlinBuiltInsM4673i = TypeUtils2.m4673i(suspendFunType);
        Annotations3 annotations = suspendFunType.getAnnotations();
        KotlinType2 kotlinType2M4850k = functionTypes.m4850k(suspendFunType);
        List<KotlinType2> listM4844e = functionTypes.m4844e(suspendFunType);
        List<TypeProjection> listM4852m = functionTypes.m4852m(suspendFunType);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM4852m, 10));
        Iterator<T> it = listM4852m.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        TypeAttributes2 typeAttributes2M2640i = TypeAttributes2.f2252i.m2640i();
        TypeConstructor typeConstructorMo1811h = f4178a.mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        List listM21883I0 = _Collections.m21883I0(arrayList, KotlinTypeFactory.m2534j(typeAttributes2M2640i, typeConstructorMo1811h, CollectionsJVM.m22317e(TypeUtils2.m4665a(functionTypes.m4851l(suspendFunType))), false, null, 16, null));
        KotlinType4 kotlinType4M4908I = TypeUtils2.m4673i(suspendFunType).m4908I();
        Intrinsics.m19858e(kotlinType4M4908I, "getNullableAnyType(...)");
        return functionTypes.m4841b(kotlinBuiltInsM4673i, annotations, kotlinType2M4850k, listM4844e, listM21883I0, null, kotlinType4M4908I, (128 & 128) != 0 ? false : false).mo2493N0(suspendFunType.mo2486K0());
    }
}
