package p080I7;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import p116M7.InterfaceC0995d;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1001j;
import p116M7.InterfaceC1004m;
import p116M7.InterfaceC1006o;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.c, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final AbstractTypeChecker f2250a = new AbstractTypeChecker();

    /* JADX INFO: renamed from: a */
    public final boolean m2620a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j type, AbstractTypeChecker3.c supertypesPolicy) {
        Intrinsics.m19859f(abstractTypeChecker3, "<this>");
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(supertypesPolicy, "supertypesPolicy");
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        if ((interfaceC1006oM2700j.mo3121j0(type) && !interfaceC1006oM2700j.mo3123k0(type)) || interfaceC1006oM2700j.mo3116g0(type)) {
            return true;
        }
        abstractTypeChecker3.m2701k();
        ArrayDeque<InterfaceC1001j> arrayDequeM2698h = abstractTypeChecker3.m2698h();
        Intrinsics.m19856c(arrayDequeM2698h);
        Set<InterfaceC1001j> setM2699i = abstractTypeChecker3.m2699i();
        Intrinsics.m19856c(setM2699i);
        arrayDequeM2698h.push(type);
        while (!arrayDequeM2698h.isEmpty()) {
            if (setM2699i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + _Collections.m21932v0(setM2699i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC1001j interfaceC1001jPop = arrayDequeM2698h.pop();
            Intrinsics.m19856c(interfaceC1001jPop);
            if (setM2699i.add(interfaceC1001jPop)) {
                AbstractTypeChecker3.c cVar = interfaceC1006oM2700j.mo3123k0(interfaceC1001jPop) ? AbstractTypeChecker3.c.C7685c.f2298a : supertypesPolicy;
                if (!(!Intrinsics.m19854a(cVar, AbstractTypeChecker3.c.C7685c.f2298a))) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC1006o interfaceC1006oM2700j2 = abstractTypeChecker3.m2700j();
                    Iterator<InterfaceC1000i> it = interfaceC1006oM2700j2.mo3087B0(interfaceC1006oM2700j2.mo2970f(interfaceC1001jPop)).iterator();
                    while (it.hasNext()) {
                        InterfaceC1001j interfaceC1001jMo2710a = cVar.mo2710a(abstractTypeChecker3, it.next());
                        if ((interfaceC1006oM2700j.mo3121j0(interfaceC1001jMo2710a) && !interfaceC1006oM2700j.mo3123k0(interfaceC1001jMo2710a)) || interfaceC1006oM2700j.mo3116g0(interfaceC1001jMo2710a)) {
                            abstractTypeChecker3.m2695e();
                            return true;
                        }
                        arrayDequeM2698h.add(interfaceC1001jMo2710a);
                    }
                }
            }
        }
        abstractTypeChecker3.m2695e();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2621b(AbstractTypeChecker3 state, InterfaceC1001j start, InterfaceC1004m end) {
        Intrinsics.m19859f(state, "state");
        Intrinsics.m19859f(start, "start");
        Intrinsics.m19859f(end, "end");
        InterfaceC1006o interfaceC1006oM2700j = state.m2700j();
        if (f2250a.m2622c(state, start, end)) {
            return true;
        }
        state.m2701k();
        ArrayDeque<InterfaceC1001j> arrayDequeM2698h = state.m2698h();
        Intrinsics.m19856c(arrayDequeM2698h);
        Set<InterfaceC1001j> setM2699i = state.m2699i();
        Intrinsics.m19856c(setM2699i);
        arrayDequeM2698h.push(start);
        while (!arrayDequeM2698h.isEmpty()) {
            if (setM2699i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + _Collections.m21932v0(setM2699i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC1001j interfaceC1001jPop = arrayDequeM2698h.pop();
            Intrinsics.m19856c(interfaceC1001jPop);
            if (setM2699i.add(interfaceC1001jPop)) {
                AbstractTypeChecker3.c cVar = interfaceC1006oM2700j.mo3123k0(interfaceC1001jPop) ? AbstractTypeChecker3.c.C7685c.f2298a : AbstractTypeChecker3.c.b.f2297a;
                if (!(!Intrinsics.m19854a(cVar, AbstractTypeChecker3.c.C7685c.f2298a))) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC1006o interfaceC1006oM2700j2 = state.m2700j();
                    Iterator<InterfaceC1000i> it = interfaceC1006oM2700j2.mo3087B0(interfaceC1006oM2700j2.mo2970f(interfaceC1001jPop)).iterator();
                    while (it.hasNext()) {
                        InterfaceC1001j interfaceC1001jMo2710a = cVar.mo2710a(state, it.next());
                        if (f2250a.m2622c(state, interfaceC1001jMo2710a, end)) {
                            state.m2695e();
                            return true;
                        }
                        arrayDequeM2698h.add(interfaceC1001jMo2710a);
                    }
                }
            }
        }
        state.m2695e();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2622c(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1004m interfaceC1004m) {
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        if (interfaceC1006oM2700j.mo3120j(interfaceC1001j)) {
            return true;
        }
        if (interfaceC1006oM2700j.mo3123k0(interfaceC1001j)) {
            return false;
        }
        if (abstractTypeChecker3.m2704n() && interfaceC1006oM2700j.mo3119i(interfaceC1001j)) {
            return true;
        }
        return interfaceC1006oM2700j.mo3151z0(interfaceC1006oM2700j.mo2970f(interfaceC1001j), interfaceC1004m);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2623d(AbstractTypeChecker3 state, InterfaceC1001j subType, InterfaceC1001j superType) {
        Intrinsics.m19859f(state, "state");
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superType, "superType");
        return m2624e(state, subType, superType);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2624e(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        if (AbstractTypeChecker2.f2259b) {
            if (!interfaceC1006oM2700j.mo2969e(interfaceC1001j) && !interfaceC1006oM2700j.mo3141u0(interfaceC1006oM2700j.mo2970f(interfaceC1001j))) {
                abstractTypeChecker3.m2702l(interfaceC1001j);
            }
            if (!interfaceC1006oM2700j.mo2969e(interfaceC1001j2)) {
                abstractTypeChecker3.m2702l(interfaceC1001j2);
            }
        }
        if (interfaceC1006oM2700j.mo3123k0(interfaceC1001j2) || interfaceC1006oM2700j.mo3116g0(interfaceC1001j) || interfaceC1006oM2700j.mo3084A(interfaceC1001j)) {
            return true;
        }
        if ((interfaceC1001j instanceof InterfaceC0995d) && interfaceC1006oM2700j.mo3135r0((InterfaceC0995d) interfaceC1001j)) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = f2250a;
        if (abstractTypeChecker.m2620a(abstractTypeChecker3, interfaceC1001j, AbstractTypeChecker3.c.b.f2297a)) {
            return true;
        }
        if (interfaceC1006oM2700j.mo3116g0(interfaceC1001j2) || abstractTypeChecker.m2620a(abstractTypeChecker3, interfaceC1001j2, AbstractTypeChecker3.c.d.f2299a) || interfaceC1006oM2700j.mo3121j0(interfaceC1001j)) {
            return false;
        }
        return abstractTypeChecker.m2621b(abstractTypeChecker3, interfaceC1001j, interfaceC1006oM2700j.mo2970f(interfaceC1001j2));
    }
}
