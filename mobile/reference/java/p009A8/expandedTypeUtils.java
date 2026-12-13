package p009A8;

import java.util.HashSet;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0512j;
import p049E8.InterfaceC0515m;
import p049E8.InterfaceC0516n;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.z, reason: use source file name */
/* JADX INFO: compiled from: expandedTypeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class expandedTypeUtils {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0511i m610a(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC0511i inlineClassType) {
        Intrinsics3.m34267g(typeSystemCommonBackendContext, "<this>");
        Intrinsics3.m34267g(inlineClassType, "inlineClassType");
        return m611b(typeSystemCommonBackendContext, inlineClassType, new HashSet());
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC0511i m611b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC0511i interfaceC0511i, HashSet<InterfaceC0515m> hashSet) {
        InterfaceC0511i interfaceC0511iM611b;
        InterfaceC0511i interfaceC0511iMo557C0;
        InterfaceC0515m interfaceC0515mMo947p0 = typeSystemCommonBackendContext.mo947p0(interfaceC0511i);
        if (!hashSet.add(interfaceC0515mMo947p0)) {
            return null;
        }
        InterfaceC0516n interfaceC0516nMo963y0 = typeSystemCommonBackendContext.mo963y0(interfaceC0515mMo947p0);
        if (interfaceC0516nMo963y0 != null) {
            InterfaceC0511i interfaceC0511iMo561b0 = typeSystemCommonBackendContext.mo561b0(interfaceC0516nMo963y0);
            interfaceC0511iM611b = m611b(typeSystemCommonBackendContext, interfaceC0511iMo561b0, hashSet);
            if (interfaceC0511iM611b == null) {
                return null;
            }
            boolean z9 = typeSystemCommonBackendContext.mo562h0(typeSystemCommonBackendContext.mo947p0(interfaceC0511iMo561b0)) || ((interfaceC0511iMo561b0 instanceof InterfaceC0512j) && typeSystemCommonBackendContext.mo950r((InterfaceC0512j) interfaceC0511iMo561b0));
            if ((interfaceC0511iM611b instanceof InterfaceC0512j) && typeSystemCommonBackendContext.mo950r((InterfaceC0512j) interfaceC0511iM611b) && typeSystemCommonBackendContext.mo905E0(interfaceC0511i) && z9) {
                interfaceC0511iMo557C0 = typeSystemCommonBackendContext.mo557C0(interfaceC0511iMo561b0);
            } else if (!typeSystemCommonBackendContext.mo905E0(interfaceC0511iM611b) && typeSystemCommonBackendContext.mo951r0(interfaceC0511i)) {
                interfaceC0511iMo557C0 = typeSystemCommonBackendContext.mo557C0(interfaceC0511iM611b);
            }
            return interfaceC0511iMo557C0;
        }
        if (!typeSystemCommonBackendContext.mo562h0(interfaceC0515mMo947p0)) {
            return interfaceC0511i;
        }
        InterfaceC0511i interfaceC0511iMo565y = typeSystemCommonBackendContext.mo565y(interfaceC0511i);
        if (interfaceC0511iMo565y == null || (interfaceC0511iM611b = m611b(typeSystemCommonBackendContext, interfaceC0511iMo565y, hashSet)) == null) {
            return null;
        }
        if (typeSystemCommonBackendContext.mo905E0(interfaceC0511i)) {
            if (typeSystemCommonBackendContext.mo905E0(interfaceC0511iM611b)) {
                return interfaceC0511i;
            }
            return ((interfaceC0511iM611b instanceof InterfaceC0512j) && typeSystemCommonBackendContext.mo950r((InterfaceC0512j) interfaceC0511iM611b)) ? interfaceC0511i : typeSystemCommonBackendContext.mo557C0(interfaceC0511iM611b);
        }
        return interfaceC0511iM611b;
    }
}
