package p009A8;

import p049E8.InterfaceC0509g;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0512j;
import p049E8.InterfaceC0514l;
import p049E8.InterfaceC0517o;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.d, reason: use source file name */
/* JADX INFO: compiled from: AbstractStrictEqualityTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractStrictEqualityTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final AbstractStrictEqualityTypeChecker f334a = new AbstractStrictEqualityTypeChecker();

    /* JADX INFO: renamed from: a */
    public final boolean m398a(InterfaceC0517o interfaceC0517o, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        if (interfaceC0517o.mo941m0(interfaceC0512j) == interfaceC0517o.mo941m0(interfaceC0512j2) && interfaceC0517o.mo942n(interfaceC0512j) == interfaceC0517o.mo942n(interfaceC0512j2)) {
            if ((interfaceC0517o.mo901B0(interfaceC0512j) == null) == (interfaceC0517o.mo901B0(interfaceC0512j2) == null) && interfaceC0517o.mo940m(interfaceC0517o.mo780c(interfaceC0512j), interfaceC0517o.mo780c(interfaceC0512j2))) {
                if (interfaceC0517o.mo944o(interfaceC0512j, interfaceC0512j2)) {
                    return true;
                }
                int iMo941m0 = interfaceC0517o.mo941m0(interfaceC0512j);
                for (int i10 = 0; i10 < iMo941m0; i10++) {
                    InterfaceC0514l interfaceC0514lMo924X = interfaceC0517o.mo924X(interfaceC0512j, i10);
                    InterfaceC0514l interfaceC0514lMo924X2 = interfaceC0517o.mo924X(interfaceC0512j2, i10);
                    if (interfaceC0517o.mo923W(interfaceC0514lMo924X) != interfaceC0517o.mo923W(interfaceC0514lMo924X2)) {
                        return false;
                    }
                    if (!interfaceC0517o.mo923W(interfaceC0514lMo924X) && (interfaceC0517o.mo902C(interfaceC0514lMo924X) != interfaceC0517o.mo902C(interfaceC0514lMo924X2) || !m400c(interfaceC0517o, interfaceC0517o.mo898A(interfaceC0514lMo924X), interfaceC0517o.mo898A(interfaceC0514lMo924X2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m399b(InterfaceC0517o context, InterfaceC0511i a10, InterfaceC0511i b10) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        return m400c(context, a10, b10);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m400c(InterfaceC0517o interfaceC0517o, InterfaceC0511i interfaceC0511i, InterfaceC0511i interfaceC0511i2) {
        if (interfaceC0511i == interfaceC0511i2) {
            return true;
        }
        InterfaceC0512j interfaceC0512jMo783f = interfaceC0517o.mo783f(interfaceC0511i);
        InterfaceC0512j interfaceC0512jMo783f2 = interfaceC0517o.mo783f(interfaceC0511i2);
        if (interfaceC0512jMo783f != null && interfaceC0512jMo783f2 != null) {
            return m398a(interfaceC0517o, interfaceC0512jMo783f, interfaceC0512jMo783f2);
        }
        InterfaceC0509g interfaceC0509gMo959w = interfaceC0517o.mo959w(interfaceC0511i);
        InterfaceC0509g interfaceC0509gMo959w2 = interfaceC0517o.mo959w(interfaceC0511i2);
        if (interfaceC0509gMo959w == null || interfaceC0509gMo959w2 == null) {
            return false;
        }
        return m398a(interfaceC0517o, interfaceC0517o.mo784g(interfaceC0509gMo959w), interfaceC0517o.mo784g(interfaceC0509gMo959w2)) && m398a(interfaceC0517o, interfaceC0517o.mo779b(interfaceC0509gMo959w), interfaceC0517o.mo779b(interfaceC0509gMo959w2));
    }
}
