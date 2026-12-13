package p068G7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import p009A8.KotlinType2;
import p009A8.TypeUtils;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PackageFragmentDescriptor;
import p323e7.Tuples3;
import p334f7.Maps2;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.Name2;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G7.o, reason: use source file name */
/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class UnsignedType3 {

    /* JADX INFO: renamed from: a */
    public static final UnsignedType3 f2845a = new UnsignedType3();

    /* JADX INFO: renamed from: b */
    public static final Set<Name2> f2846b;

    /* JADX INFO: renamed from: c */
    public static final Set<Name2> f2847c;

    /* JADX INFO: renamed from: d */
    public static final HashMap<ClassId, ClassId> f2848d;

    /* JADX INFO: renamed from: e */
    public static final HashMap<ClassId, ClassId> f2849e;

    /* JADX INFO: renamed from: f */
    public static final HashMap<UnsignedType, Name2> f2850f;

    /* JADX INFO: renamed from: g */
    public static final Set<Name2> f2851g;

    static {
        UnsignedType2[] unsignedType2ArrValues = UnsignedType2.values();
        ArrayList arrayList = new ArrayList(unsignedType2ArrValues.length);
        for (UnsignedType2 unsignedType2 : unsignedType2ArrValues) {
            arrayList.add(unsignedType2.getTypeName());
        }
        f2846b = _Collections.m28202d1(arrayList);
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList2 = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList2.add(unsignedType.getTypeName());
        }
        f2847c = _Collections.m28202d1(arrayList2);
        f2848d = new HashMap<>();
        f2849e = new HashMap<>();
        f2850f = Maps2.m28280j(Tuples3.m27680a(UnsignedType.UBYTEARRAY, Name2.m29897j("ubyteArrayOf")), Tuples3.m27680a(UnsignedType.USHORTARRAY, Name2.m29897j("ushortArrayOf")), Tuples3.m27680a(UnsignedType.UINTARRAY, Name2.m29897j("uintArrayOf")), Tuples3.m27680a(UnsignedType.ULONGARRAY, Name2.m29897j("ulongArrayOf")));
        UnsignedType2[] unsignedType2ArrValues2 = UnsignedType2.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType2 unsignedType3 : unsignedType2ArrValues2) {
            linkedHashSet.add(unsignedType3.getArrayClassId().m29860j());
        }
        f2851g = linkedHashSet;
        for (UnsignedType2 unsignedType4 : UnsignedType2.values()) {
            f2848d.put(unsignedType4.getArrayClassId(), unsignedType4.getClassId());
            f2849e.put(unsignedType4.getClassId(), unsignedType4.getArrayClassId());
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final boolean m4030d(KotlinType2 type) {
        ClassifierDescriptor classifierDescriptorMo290r;
        Intrinsics3.m34267g(type, "type");
        if (TypeUtils.m591w(type) || (classifierDescriptorMo290r = type.mo253J0().mo290r()) == null) {
            return false;
        }
        return f2845a.m4033c(classifierDescriptorMo290r);
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m4031a(ClassId arrayClassId) {
        Intrinsics3.m34267g(arrayClassId, "arrayClassId");
        return f2848d.get(arrayClassId);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4032b(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return f2851g.contains(name);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4033c(DeclarationDescriptor descriptor) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        DeclarationDescriptor declarationDescriptorMo1427b = descriptor.mo1427b();
        return (declarationDescriptorMo1427b instanceof PackageFragmentDescriptor) && Intrinsics3.m34262b(((PackageFragmentDescriptor) declarationDescriptorMo1427b).mo6879d(), StandardNames.f2752y) && f2846b.contains(descriptor.getName());
    }
}
