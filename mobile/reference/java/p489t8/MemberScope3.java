package p489t8;

import java.util.Collection;
import java.util.Set;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p178R7.LookupLocation2;
import p334f7.Sets2;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t8.h, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface MemberScope3 extends ResolutionScope {

    /* JADX INFO: renamed from: a */
    public static final a f40049a = a.f40050a;

    /* JADX INFO: renamed from: t8.h$a */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f40050a = new a();

        /* JADX INFO: renamed from: b */
        public static final Function1<Name2, Boolean> f40051b = C11690a.f40052e;

        /* JADX INFO: renamed from: t8.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MemberScope.kt */
        public static final class C11690a extends Lambda implements Function1<Name2, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final C11690a f40052e = new C11690a();

            public C11690a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Name2 it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: a */
        public final Function1<Name2, Boolean> m38218a() {
            return f40051b;
        }
    }

    /* JADX INFO: renamed from: t8.h$b */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends MemberScopeImpl {

        /* JADX INFO: renamed from: b */
        public static final b f40053b = new b();

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo1453b() {
            return Sets2.m28321d();
        }

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo1455d() {
            return Sets2.m28321d();
        }

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo1457f() {
            return Sets2.m28321d();
        }
    }

    /* JADX INFO: renamed from: a */
    Collection<? extends PropertyDescriptor2> mo1452a(Name2 name2, LookupLocation2 lookupLocation2);

    /* JADX INFO: renamed from: b */
    Set<Name2> mo1453b();

    /* JADX INFO: renamed from: c */
    Collection<? extends SimpleFunctionDescriptor> mo1454c(Name2 name2, LookupLocation2 lookupLocation2);

    /* JADX INFO: renamed from: d */
    Set<Name2> mo1455d();

    /* JADX INFO: renamed from: f */
    Set<Name2> mo1457f();
}
