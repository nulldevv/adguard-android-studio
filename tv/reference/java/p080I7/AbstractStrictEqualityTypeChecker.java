package p080I7;

import p116M7.InterfaceC0998g;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1001j;
import p116M7.InterfaceC1003l;
import p116M7.InterfaceC1006o;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.d, reason: use source file name */
/* JADX INFO: compiled from: AbstractStrictEqualityTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractStrictEqualityTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final AbstractStrictEqualityTypeChecker f2251a = new AbstractStrictEqualityTypeChecker();

    /* JADX INFO: renamed from: a */
    public final boolean m2627a(InterfaceC1006o interfaceC1006o, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        if (interfaceC1006o.mo3109W(interfaceC1001j) == interfaceC1006o.mo3109W(interfaceC1001j2) && interfaceC1006o.mo3123k0(interfaceC1001j) == interfaceC1006o.mo3123k0(interfaceC1001j2)) {
            if ((interfaceC1006o.mo3105R(interfaceC1001j) == null) == (interfaceC1006o.mo3105R(interfaceC1001j2) == null) && interfaceC1006o.mo3151z0(interfaceC1006o.mo2970f(interfaceC1001j), interfaceC1006o.mo2970f(interfaceC1001j2))) {
                if (interfaceC1006o.mo3110X(interfaceC1001j, interfaceC1001j2)) {
                    return true;
                }
                int iMo3109W = interfaceC1006o.mo3109W(interfaceC1001j);
                for (int i9 = 0; i9 < iMo3109W; i9++) {
                    InterfaceC1003l interfaceC1003lMo3132q = interfaceC1006o.mo3132q(interfaceC1001j, i9);
                    InterfaceC1003l interfaceC1003lMo3132q2 = interfaceC1006o.mo3132q(interfaceC1001j2, i9);
                    if (interfaceC1006o.mo3093F(interfaceC1003lMo3132q) != interfaceC1006o.mo3093F(interfaceC1003lMo3132q2)) {
                        return false;
                    }
                    if (!interfaceC1006o.mo3093F(interfaceC1003lMo3132q) && (interfaceC1006o.mo3131p(interfaceC1003lMo3132q) != interfaceC1006o.mo3131p(interfaceC1003lMo3132q2) || !m2629c(interfaceC1006o, interfaceC1006o.mo3097H(interfaceC1003lMo3132q), interfaceC1006o.mo3097H(interfaceC1003lMo3132q2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2628b(InterfaceC1006o context, InterfaceC1000i a9, InterfaceC1000i b9) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        return m2629c(context, a9, b9);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2629c(InterfaceC1006o interfaceC1006o, InterfaceC1000i interfaceC1000i, InterfaceC1000i interfaceC1000i2) {
        if (interfaceC1000i == interfaceC1000i2) {
            return true;
        }
        InterfaceC1001j interfaceC1001jMo2967c = interfaceC1006o.mo2967c(interfaceC1000i);
        InterfaceC1001j interfaceC1001jMo2967c2 = interfaceC1006o.mo2967c(interfaceC1000i2);
        if (interfaceC1001jMo2967c != null && interfaceC1001jMo2967c2 != null) {
            return m2627a(interfaceC1006o, interfaceC1001jMo2967c, interfaceC1001jMo2967c2);
        }
        InterfaceC0998g interfaceC0998gMo3118h0 = interfaceC1006o.mo3118h0(interfaceC1000i);
        InterfaceC0998g interfaceC0998gMo3118h1 = interfaceC1006o.mo3118h0(interfaceC1000i2);
        if (interfaceC0998gMo3118h0 == null || interfaceC0998gMo3118h1 == null) {
            return false;
        }
        return m2627a(interfaceC1006o, interfaceC1006o.mo2966b(interfaceC0998gMo3118h0), interfaceC1006o.mo2966b(interfaceC0998gMo3118h1)) && m2627a(interfaceC1006o, interfaceC1006o.mo2965a(interfaceC0998gMo3118h0), interfaceC1006o.mo2965a(interfaceC0998gMo3118h1));
    }
}
