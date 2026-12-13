package p347j7;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p080I7.TypeSystemCommonBackendContext;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1004m;
import p133O6.PrimitiveType;
import p151Q6.JavaToKotlinClassMap;
import p337i7.typeEnhancementUtils;
import p417q7.ClassId;
import p417q7.FqNameUnsafe;
import p507z7.JvmClassName;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.E, reason: use source file name */
/* JADX INFO: compiled from: typeSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeSignatureMapping {
    /* JADX INFO: renamed from: a */
    public static final <T> T m18888a(typeSignatureMapping3<T> typesignaturemapping3, T possiblyPrimitiveType, boolean z9) {
        Intrinsics.m19859f(typesignaturemapping3, "<this>");
        Intrinsics.m19859f(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z9 ? typesignaturemapping3.mo19004e(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> T m18889b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC1000i type, typeSignatureMapping3<T> typeFactory, TypeMappingMode mode) {
        Intrinsics.m19859f(typeSystemCommonBackendContext, "<this>");
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(typeFactory, "typeFactory");
        Intrinsics.m19859f(mode, "mode");
        InterfaceC1004m interfaceC1004mMo3128n = typeSystemCommonBackendContext.mo3128n(type);
        if (!typeSystemCommonBackendContext.mo3111Y(interfaceC1004mMo3128n)) {
            return null;
        }
        PrimitiveType primitiveTypeMo2790i0 = typeSystemCommonBackendContext.mo2790i0(interfaceC1004mMo3128n);
        if (primitiveTypeMo2790i0 != null) {
            return (T) m18888a(typeFactory, typeFactory.mo19001b(primitiveTypeMo2790i0), typeSystemCommonBackendContext.mo3114c0(type) || typeEnhancementUtils.m15781c(typeSystemCommonBackendContext, type));
        }
        PrimitiveType primitiveTypeMo2791o0 = typeSystemCommonBackendContext.mo2791o0(interfaceC1004mMo3128n);
        if (primitiveTypeMo2791o0 != null) {
            return typeFactory.mo19002c('[' + JvmPrimitiveType.get(primitiveTypeMo2791o0).getDesc());
        }
        if (typeSystemCommonBackendContext.mo2792p0(interfaceC1004mMo3128n)) {
            FqNameUnsafe fqNameUnsafeMo2784C0 = typeSystemCommonBackendContext.mo2784C0(interfaceC1004mMo3128n);
            ClassId classIdM5541n = fqNameUnsafeMo2784C0 != null ? JavaToKotlinClassMap.f4881a.m5541n(fqNameUnsafeMo2784C0) : null;
            if (classIdM5541n != null) {
                if (!mode.m18881a()) {
                    List<JavaToKotlinClassMap.a> listM5536i = JavaToKotlinClassMap.f4881a.m5536i();
                    if (!(listM5536i instanceof Collection) || !listM5536i.isEmpty()) {
                        Iterator<T> it = listM5536i.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.m19854a(((JavaToKotlinClassMap.a) it.next()).m5547d(), classIdM5541n)) {
                                return null;
                            }
                        }
                    }
                }
                String strM26405f = JvmClassName.m26401b(classIdM5541n).m26405f();
                Intrinsics.m19858e(strM26405f, "getInternalName(...)");
                return typeFactory.mo19003d(strM26405f);
            }
        }
        return null;
    }
}
