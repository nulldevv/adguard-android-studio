package p297e7;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import p327h7.InterfaceC5537n;
import p327h7.InterfaceC5541r;
import p327h7.InterfaceC5546w;
import p386n6.Collections5;
import p386n6.Sets2;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e7.b, reason: use source file name */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface DeclaredMemberIndex2 {

    /* JADX INFO: renamed from: e7.b$a */
    /* JADX INFO: compiled from: DeclaredMemberIndex.kt */
    public static final class a implements DeclaredMemberIndex2 {

        /* JADX INFO: renamed from: a */
        public static final a f12936a = new a();

        @Override // p297e7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo14539b() {
            return Sets2.m22029d();
        }

        @Override // p297e7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: c */
        public InterfaceC5537n mo14540c(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return null;
        }

        @Override // p297e7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: d */
        public InterfaceC5546w mo14541d(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return null;
        }

        @Override // p297e7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: e */
        public Set<Name2> mo14542e() {
            return Sets2.m22029d();
        }

        @Override // p297e7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo14543f() {
            return Sets2.m22029d();
        }

        @Override // p297e7.DeclaredMemberIndex2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List<InterfaceC5541r> mo14538a(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: a */
    Collection<InterfaceC5541r> mo14538a(Name2 name2);

    /* JADX INFO: renamed from: b */
    Set<Name2> mo14539b();

    /* JADX INFO: renamed from: c */
    InterfaceC5537n mo14540c(Name2 name2);

    /* JADX INFO: renamed from: d */
    InterfaceC5546w mo14541d(Name2 name2);

    /* JADX INFO: renamed from: e */
    Set<Name2> mo14542e();

    /* JADX INFO: renamed from: f */
    Set<Name2> mo14543f();
}
