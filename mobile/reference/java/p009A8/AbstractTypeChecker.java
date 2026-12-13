package p009A8;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import p049E8.InterfaceC0506d;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0512j;
import p049E8.InterfaceC0515m;
import p049E8.InterfaceC0517o;
import p334f7._Collections;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.c, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final AbstractTypeChecker f333a = new AbstractTypeChecker();

    /* JADX INFO: renamed from: a */
    public final boolean m391a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j type, AbstractTypeChecker3.c supertypesPolicy) {
        Intrinsics3.m34267g(abstractTypeChecker3, "<this>");
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(supertypesPolicy, "supertypesPolicy");
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        if ((interfaceC0517oM473j.mo957u0(type) && !interfaceC0517oM473j.mo942n(type)) || interfaceC0517oM473j.mo930e0(type)) {
            return true;
        }
        abstractTypeChecker3.m474k();
        ArrayDeque<InterfaceC0512j> arrayDequeM471h = abstractTypeChecker3.m471h();
        Intrinsics3.m34264d(arrayDequeM471h);
        Set<InterfaceC0512j> setM472i = abstractTypeChecker3.m472i();
        Intrinsics3.m34264d(setM472i);
        arrayDequeM471h.push(type);
        while (!arrayDequeM471h.isEmpty()) {
            if (setM472i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + _Collections.m28223u0(setM472i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC0512j interfaceC0512jPop = arrayDequeM471h.pop();
            Intrinsics3.m34264d(interfaceC0512jPop);
            if (setM472i.add(interfaceC0512jPop)) {
                AbstractTypeChecker3.c cVar = interfaceC0517oM473j.mo942n(interfaceC0512jPop) ? AbstractTypeChecker3.c.C10836c.f381a : supertypesPolicy;
                if (!(!Intrinsics3.m34262b(cVar, AbstractTypeChecker3.c.C10836c.f381a))) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC0517o interfaceC0517oM473j2 = abstractTypeChecker3.m473j();
                    Iterator<InterfaceC0511i> it = interfaceC0517oM473j2.mo903D(interfaceC0517oM473j2.mo780c(interfaceC0512jPop)).iterator();
                    while (it.hasNext()) {
                        InterfaceC0512j interfaceC0512jMo483a = cVar.mo483a(abstractTypeChecker3, it.next());
                        if ((interfaceC0517oM473j.mo957u0(interfaceC0512jMo483a) && !interfaceC0517oM473j.mo942n(interfaceC0512jMo483a)) || interfaceC0517oM473j.mo930e0(interfaceC0512jMo483a)) {
                            abstractTypeChecker3.m468e();
                            return true;
                        }
                        arrayDequeM471h.add(interfaceC0512jMo483a);
                    }
                }
            }
        }
        abstractTypeChecker3.m468e();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m392b(AbstractTypeChecker3 state, InterfaceC0512j start, InterfaceC0515m end) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(start, "start");
        Intrinsics3.m34267g(end, "end");
        InterfaceC0517o interfaceC0517oM473j = state.m473j();
        if (f333a.m393c(state, start, end)) {
            return true;
        }
        state.m474k();
        ArrayDeque<InterfaceC0512j> arrayDequeM471h = state.m471h();
        Intrinsics3.m34264d(arrayDequeM471h);
        Set<InterfaceC0512j> setM472i = state.m472i();
        Intrinsics3.m34264d(setM472i);
        arrayDequeM471h.push(start);
        while (!arrayDequeM471h.isEmpty()) {
            if (setM472i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + _Collections.m28223u0(setM472i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC0512j interfaceC0512jPop = arrayDequeM471h.pop();
            Intrinsics3.m34264d(interfaceC0512jPop);
            if (setM472i.add(interfaceC0512jPop)) {
                AbstractTypeChecker3.c cVar = interfaceC0517oM473j.mo942n(interfaceC0512jPop) ? AbstractTypeChecker3.c.C10836c.f381a : AbstractTypeChecker3.c.b.f380a;
                if (!(!Intrinsics3.m34262b(cVar, AbstractTypeChecker3.c.C10836c.f381a))) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC0517o interfaceC0517oM473j2 = state.m473j();
                    Iterator<InterfaceC0511i> it = interfaceC0517oM473j2.mo903D(interfaceC0517oM473j2.mo780c(interfaceC0512jPop)).iterator();
                    while (it.hasNext()) {
                        InterfaceC0512j interfaceC0512jMo483a = cVar.mo483a(state, it.next());
                        if (f333a.m393c(state, interfaceC0512jMo483a, end)) {
                            state.m468e();
                            return true;
                        }
                        arrayDequeM471h.add(interfaceC0512jMo483a);
                    }
                }
            }
        }
        state.m468e();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m393c(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0515m interfaceC0515m) {
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        if (interfaceC0517oM473j.mo908G(interfaceC0512j)) {
            return true;
        }
        if (interfaceC0517oM473j.mo942n(interfaceC0512j)) {
            return false;
        }
        if (abstractTypeChecker3.m477n() && interfaceC0517oM473j.mo910H(interfaceC0512j)) {
            return true;
        }
        return interfaceC0517oM473j.mo940m(interfaceC0517oM473j.mo780c(interfaceC0512j), interfaceC0515m);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m394d(AbstractTypeChecker3 state, InterfaceC0512j subType, InterfaceC0512j superType) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superType, "superType");
        return m395e(state, subType, superType);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m395e(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        if (AbstractTypeChecker2.f342b) {
            if (!interfaceC0517oM473j.mo781d(interfaceC0512j) && !interfaceC0517oM473j.mo918P(interfaceC0517oM473j.mo780c(interfaceC0512j))) {
                abstractTypeChecker3.m475l(interfaceC0512j);
            }
            if (!interfaceC0517oM473j.mo781d(interfaceC0512j2)) {
                abstractTypeChecker3.m475l(interfaceC0512j2);
            }
        }
        if (interfaceC0517oM473j.mo942n(interfaceC0512j2) || interfaceC0517oM473j.mo930e0(interfaceC0512j) || interfaceC0517oM473j.mo912J(interfaceC0512j)) {
            return true;
        }
        if ((interfaceC0512j instanceof InterfaceC0506d) && interfaceC0517oM473j.mo904D0((InterfaceC0506d) interfaceC0512j)) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = f333a;
        if (abstractTypeChecker.m391a(abstractTypeChecker3, interfaceC0512j, AbstractTypeChecker3.c.b.f380a)) {
            return true;
        }
        if (interfaceC0517oM473j.mo930e0(interfaceC0512j2) || abstractTypeChecker.m391a(abstractTypeChecker3, interfaceC0512j2, AbstractTypeChecker3.c.d.f382a) || interfaceC0517oM473j.mo957u0(interfaceC0512j)) {
            return false;
        }
        return abstractTypeChecker.m392b(abstractTypeChecker3, interfaceC0512j, interfaceC0517oM473j.mo780c(interfaceC0512j2));
    }
}
