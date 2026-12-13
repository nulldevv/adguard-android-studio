package p228W7;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import p258Z7.InterfaceC2688n;
import p258Z7.InterfaceC2692r;
import p258Z7.InterfaceC2697w;
import p334f7.Collections4;
import p334f7.Sets2;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W7.b, reason: use source file name */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface DeclaredMemberIndex2 {

    /* JADX INFO: renamed from: W7.b$a */
    /* JADX INFO: compiled from: DeclaredMemberIndex.kt */
    public static final class a implements DeclaredMemberIndex2 {

        /* JADX INFO: renamed from: a */
        public static final a f11834a = new a();

        @Override // p228W7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: a */
        public Set<Name2> mo13130a() {
            return Sets2.m28321d();
        }

        @Override // p228W7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: b */
        public InterfaceC2688n mo13131b(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return null;
        }

        @Override // p228W7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: d */
        public InterfaceC2697w mo13133d(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return null;
        }

        @Override // p228W7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: e */
        public Set<Name2> mo13134e() {
            return Sets2.m28321d();
        }

        @Override // p228W7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo13135f() {
            return Sets2.m28321d();
        }

        @Override // p228W7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List<InterfaceC2692r> mo13132c(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: a */
    Set<Name2> mo13130a();

    /* JADX INFO: renamed from: b */
    InterfaceC2688n mo13131b(Name2 name2);

    /* JADX INFO: renamed from: c */
    Collection<InterfaceC2692r> mo13132c(Name2 name2);

    /* JADX INFO: renamed from: d */
    InterfaceC2697w mo13133d(Name2 name2);

    /* JADX INFO: renamed from: e */
    Set<Name2> mo13134e();

    /* JADX INFO: renamed from: f */
    Set<Name2> mo13135f();
}
