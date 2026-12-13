package p258Z7;

import p334f7._Collections;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z7.p, reason: use source file name */
/* JADX INFO: compiled from: javaLoading.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class javaLoading {
    /* JADX INFO: renamed from: a */
    public static final boolean m14097a(InterfaceC2692r interfaceC2692r) {
        FqName fqNameMo9769d;
        InterfaceC2672B interfaceC2672B = (InterfaceC2672B) _Collections.m28181O0(interfaceC2692r.mo9807i());
        javaTypes6 type = interfaceC2672B != null ? interfaceC2672B.getType() : null;
        javaTypes4 javatypes4 = type instanceof javaTypes4 ? (javaTypes4) type : null;
        if (javatypes4 == null) {
            return false;
        }
        InterfaceC2683i interfaceC2683iMo9789e = javatypes4.mo9789e();
        return (interfaceC2683iMo9789e instanceof InterfaceC2681g) && (fqNameMo9769d = ((InterfaceC2681g) interfaceC2683iMo9789e).mo9769d()) != null && Intrinsics3.m34262b(fqNameMo9769d.m29865b(), "java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r0.equals("hashCode") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (r0.equals("toString") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r3.mo9807i().isEmpty();
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m14098b(p258Z7.InterfaceC2692r r3) {
        /*
            i8.f r0 = r3.getName()
            java.lang.String r0 = r0.m29900d()
            int r1 = r0.hashCode()
            r2 = -1776922004(0xffffffff9616526c, float:-1.2142911E-25)
            if (r1 == r2) goto L33
            r2 = -1295482945(0xffffffffb2c87fbf, float:-2.3341157E-8)
            if (r1 == r2) goto L25
            r2 = 147696667(0x8cdac1b, float:1.23784505E-33)
            if (r1 == r2) goto L1c
            goto L44
        L1c:
            java.lang.String r1 = "hashCode"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3b
            goto L44
        L25:
            java.lang.String r1 = "equals"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2e
            goto L44
        L2e:
            boolean r3 = m14097a(r3)
            goto L45
        L33:
            java.lang.String r1 = "toString"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L44
        L3b:
            java.util.List r3 = r3.mo9807i()
            boolean r3 = r3.isEmpty()
            goto L45
        L44:
            r3 = 0
        L45:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p258Z7.javaLoading.m14098b(Z7.r):boolean");
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m14099c(InterfaceC2691q interfaceC2691q) {
        Intrinsics3.m34267g(interfaceC2691q, "<this>");
        return interfaceC2691q.mo9801P().mo9755H() && (interfaceC2691q instanceof InterfaceC2692r) && m14098b((InterfaceC2692r) interfaceC2691q);
    }
}
