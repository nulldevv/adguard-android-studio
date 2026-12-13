package p327h7;

import p386n6._Collections;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h7.p, reason: use source file name */
/* JADX INFO: compiled from: javaLoading.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class javaLoading {
    /* JADX INFO: renamed from: a */
    public static final boolean m15377a(InterfaceC5541r interfaceC5541r) {
        FqName fqNameMo7758d;
        InterfaceC5521B interfaceC5521B = (InterfaceC5521B) _Collections.m21889O0(interfaceC5541r.mo7796i());
        javaTypes6 type = interfaceC5521B != null ? interfaceC5521B.getType() : null;
        javaTypes4 javatypes4 = type instanceof javaTypes4 ? (javaTypes4) type : null;
        if (javatypes4 == null) {
            return false;
        }
        InterfaceC5532i interfaceC5532iMo7778e = javatypes4.mo7778e();
        return (interfaceC5532iMo7778e instanceof InterfaceC5530g) && (fqNameMo7758d = ((InterfaceC5530g) interfaceC5532iMo7778e).mo7758d()) != null && Intrinsics.m19854a(fqNameMo7758d.m23562b(), "java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r0.equals("hashCode") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (r0.equals("toString") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r3.mo7796i().isEmpty();
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m15378b(p327h7.InterfaceC5541r r3) {
        /*
            q7.f r0 = r3.getName()
            java.lang.String r0 = r0.m23597e()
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
            boolean r3 = m15377a(r3)
            goto L45
        L33:
            java.lang.String r1 = "toString"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L44
        L3b:
            java.util.List r3 = r3.mo7796i()
            boolean r3 = r3.isEmpty()
            goto L45
        L44:
            r3 = 0
        L45:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p327h7.javaLoading.m15378b(h7.r):boolean");
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15379c(InterfaceC5540q interfaceC5540q) {
        Intrinsics.m19859f(interfaceC5540q, "<this>");
        return interfaceC5540q.mo7790P().mo7744H() && (interfaceC5540q instanceof InterfaceC5541r) && m15378b((InterfaceC5541r) interfaceC5540q);
    }
}
