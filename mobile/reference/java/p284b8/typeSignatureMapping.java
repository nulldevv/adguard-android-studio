package p284b8;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.TypeSystemCommonBackendContext;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0515m;
import p068G7.PrimitiveType;
import p088I7.JavaToKotlinClassMap;
import p269a8.typeEnhancementUtils;
import p368i8.ClassId;
import p368i8.FqNameUnsafe;
import p467r8.JvmClassName;
import p467r8.JvmPrimitiveType;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.E, reason: use source file name */
/* JADX INFO: compiled from: typeSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeSignatureMapping {
    /* JADX INFO: renamed from: a */
    public static final <T> T m15717a(typeSignatureMapping3<T> typesignaturemapping3, T possiblyPrimitiveType, boolean z9) {
        Intrinsics3.m34267g(typesignaturemapping3, "<this>");
        Intrinsics3.m34267g(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z9 ? typesignaturemapping3.mo15847e(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> T m15718b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC0511i type, typeSignatureMapping3<T> typeFactory, TypeMappingMode mode) {
        Intrinsics3.m34267g(typeSystemCommonBackendContext, "<this>");
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(typeFactory, "typeFactory");
        Intrinsics3.m34267g(mode, "mode");
        InterfaceC0515m interfaceC0515mMo947p0 = typeSystemCommonBackendContext.mo947p0(type);
        if (!typeSystemCommonBackendContext.mo953s0(interfaceC0515mMo947p0)) {
            return null;
        }
        PrimitiveType primitiveTypeMo559T = typeSystemCommonBackendContext.mo559T(interfaceC0515mMo947p0);
        if (primitiveTypeMo559T != null) {
            return (T) m15717a(typeFactory, typeFactory.mo15844b(primitiveTypeMo559T), typeSystemCommonBackendContext.mo905E0(type) || typeEnhancementUtils.m14546c(typeSystemCommonBackendContext, type));
        }
        PrimitiveType primitiveTypeMo558E = typeSystemCommonBackendContext.mo558E(interfaceC0515mMo947p0);
        if (primitiveTypeMo558E != null) {
            return typeFactory.mo15845c('[' + JvmPrimitiveType.get(primitiveTypeMo558E).getDesc());
        }
        if (typeSystemCommonBackendContext.mo564v0(interfaceC0515mMo947p0)) {
            FqNameUnsafe fqNameUnsafeMo563i = typeSystemCommonBackendContext.mo563i(interfaceC0515mMo947p0);
            ClassId classIdM6390n = fqNameUnsafeMo563i != null ? JavaToKotlinClassMap.f5450a.m6390n(fqNameUnsafeMo563i) : null;
            if (classIdM6390n != null) {
                if (!mode.m15710a()) {
                    List<JavaToKotlinClassMap.a> listM6385i = JavaToKotlinClassMap.f5450a.m6385i();
                    if (!(listM6385i instanceof Collection) || !listM6385i.isEmpty()) {
                        Iterator<T> it = listM6385i.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics3.m34262b(((JavaToKotlinClassMap.a) it.next()).m6396d(), classIdM6390n)) {
                                return null;
                            }
                        }
                    }
                }
                String strM37800f = JvmClassName.m37796b(classIdM6390n).m37800f();
                Intrinsics3.m34266f(strM37800f, "getInternalName(...)");
                return typeFactory.mo15846d(strM37800f);
            }
        }
        return null;
    }
}
