package p080I7;

import java.util.HashSet;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1001j;
import p116M7.InterfaceC1004m;
import p116M7.InterfaceC1005n;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.z, reason: use source file name */
/* JADX INFO: compiled from: expandedTypeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class expandedTypeUtils {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1000i m2837a(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC1000i inlineClassType) {
        Intrinsics.m19859f(typeSystemCommonBackendContext, "<this>");
        Intrinsics.m19859f(inlineClassType, "inlineClassType");
        return m2838b(typeSystemCommonBackendContext, inlineClassType, new HashSet());
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1000i m2838b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, InterfaceC1000i interfaceC1000i, HashSet<InterfaceC1004m> hashSet) {
        InterfaceC1000i interfaceC1000iM2838b;
        InterfaceC1000i interfaceC1000iMo2785N;
        InterfaceC1004m interfaceC1004mMo3128n = typeSystemCommonBackendContext.mo3128n(interfaceC1000i);
        if (!hashSet.add(interfaceC1004mMo3128n)) {
            return null;
        }
        InterfaceC1005n interfaceC1005nMo3086B = typeSystemCommonBackendContext.mo3086B(interfaceC1004mMo3128n);
        if (interfaceC1005nMo3086B != null) {
            InterfaceC1000i interfaceC1000iMo2788d0 = typeSystemCommonBackendContext.mo2788d0(interfaceC1005nMo3086B);
            interfaceC1000iM2838b = m2838b(typeSystemCommonBackendContext, interfaceC1000iMo2788d0, hashSet);
            if (interfaceC1000iM2838b == null) {
                return null;
            }
            boolean z9 = typeSystemCommonBackendContext.mo2789e0(typeSystemCommonBackendContext.mo3128n(interfaceC1000iMo2788d0)) || ((interfaceC1000iMo2788d0 instanceof InterfaceC1001j) && typeSystemCommonBackendContext.mo3098I((InterfaceC1001j) interfaceC1000iMo2788d0));
            if ((interfaceC1000iM2838b instanceof InterfaceC1001j) && typeSystemCommonBackendContext.mo3098I((InterfaceC1001j) interfaceC1000iM2838b) && typeSystemCommonBackendContext.mo3114c0(interfaceC1000i) && z9) {
                interfaceC1000iMo2785N = typeSystemCommonBackendContext.mo2785N(interfaceC1000iMo2788d0);
            } else if (!typeSystemCommonBackendContext.mo3114c0(interfaceC1000iM2838b) && typeSystemCommonBackendContext.mo3126m(interfaceC1000i)) {
                interfaceC1000iMo2785N = typeSystemCommonBackendContext.mo2785N(interfaceC1000iM2838b);
            }
            return interfaceC1000iMo2785N;
        }
        if (!typeSystemCommonBackendContext.mo2789e0(interfaceC1004mMo3128n)) {
            return interfaceC1000i;
        }
        InterfaceC1000i interfaceC1000iMo2786O = typeSystemCommonBackendContext.mo2786O(interfaceC1000i);
        if (interfaceC1000iMo2786O == null || (interfaceC1000iM2838b = m2838b(typeSystemCommonBackendContext, interfaceC1000iMo2786O, hashSet)) == null) {
            return null;
        }
        if (typeSystemCommonBackendContext.mo3114c0(interfaceC1000i)) {
            if (typeSystemCommonBackendContext.mo3114c0(interfaceC1000iM2838b)) {
                return interfaceC1000i;
            }
            return ((interfaceC1000iM2838b instanceof InterfaceC1001j) && typeSystemCommonBackendContext.mo3098I((InterfaceC1001j) interfaceC1000iM2838b)) ? interfaceC1000i : typeSystemCommonBackendContext.mo2785N(interfaceC1000iM2838b);
        }
        return interfaceC1000iM2838b;
    }
}
