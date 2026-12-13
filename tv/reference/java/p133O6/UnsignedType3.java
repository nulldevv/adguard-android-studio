package p133O6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import p007A6.JvmPlatformAnnotations;
import p080I7.KotlinType2;
import p080I7.TypeUtils;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PackageFragmentDescriptor;
import p376m6.Tuples3;
import p386n6.Maps2;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O6.o, reason: use source file name */
/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class UnsignedType3 {

    /* JADX INFO: renamed from: a */
    public static final UnsignedType3 f4179a = new UnsignedType3();

    /* JADX INFO: renamed from: b */
    public static final Set<Name2> f4180b;

    /* JADX INFO: renamed from: c */
    public static final Set<Name2> f4181c;

    /* JADX INFO: renamed from: d */
    public static final HashMap<ClassId, ClassId> f4182d;

    /* JADX INFO: renamed from: e */
    public static final HashMap<ClassId, ClassId> f4183e;

    /* JADX INFO: renamed from: f */
    public static final HashMap<UnsignedType, Name2> f4184f;

    /* JADX INFO: renamed from: g */
    public static final Set<Name2> f4185g;

    static {
        UnsignedType2[] unsignedType2ArrValues = UnsignedType2.values();
        ArrayList arrayList = new ArrayList(unsignedType2ArrValues.length);
        for (UnsignedType2 unsignedType2 : unsignedType2ArrValues) {
            arrayList.add(unsignedType2.getTypeName());
        }
        f4180b = _Collections.m21910d1(arrayList);
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList2 = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList2.add(unsignedType.getTypeName());
        }
        f4181c = _Collections.m21910d1(arrayList2);
        f4182d = new HashMap<>();
        f4183e = new HashMap<>();
        f4184f = Maps2.m21988j(Tuples3.m21624a(UnsignedType.UBYTEARRAY, Name2.m23594j("ubyteArrayOf")), Tuples3.m21624a(UnsignedType.USHORTARRAY, Name2.m23594j("ushortArrayOf")), Tuples3.m21624a(UnsignedType.UINTARRAY, Name2.m23594j("uintArrayOf")), Tuples3.m21624a(UnsignedType.ULONGARRAY, Name2.m23594j("ulongArrayOf")));
        UnsignedType2[] unsignedType2ArrValues2 = UnsignedType2.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType2 unsignedType3 : unsignedType2ArrValues2) {
            linkedHashSet.add(unsignedType3.getArrayClassId().m23557j());
        }
        f4185g = linkedHashSet;
        for (UnsignedType2 unsignedType4 : UnsignedType2.values()) {
            f4182d.put(unsignedType4.getArrayClassId(), unsignedType4.getClassId());
            f4183e.put(unsignedType4.getClassId(), unsignedType4.getArrayClassId());
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final boolean m4971d(KotlinType2 type) {
        ClassifierDescriptor classifierDescriptorMo1837q;
        Intrinsics.m19859f(type, "type");
        if (TypeUtils.m2818w(type) || (classifierDescriptorMo1837q = type.mo2485J0().mo1839w()) == null) {
            return false;
        }
        return f4179a.m4974c(classifierDescriptorMo1837q);
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m4972a(ClassId arrayClassId) {
        Intrinsics.m19859f(arrayClassId, "arrayClassId");
        return f4182d.get(arrayClassId);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4973b(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return f4185g.contains(name);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4974c(DeclarationDescriptor descriptor) {
        Intrinsics.m19859f(descriptor, "descriptor");
        DeclarationDescriptor declarationDescriptorMo1806b = descriptor.mo1806b();
        return (declarationDescriptorMo1806b instanceof PackageFragmentDescriptor) && Intrinsics.m19854a(((PackageFragmentDescriptor) declarationDescriptorMo1806b).mo5767d(), StandardNames.f4086y) && f4180b.contains(descriptor.getName());
    }
}
