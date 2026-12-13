package p017B7;

import java.util.Collection;
import java.util.Set;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p232Z6.LookupLocation2;
import p386n6.Sets2;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: B7.h, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface MemberScope3 extends ResolutionScope {

    /* JADX INFO: renamed from: a */
    public static final a f332a = a.f333a;

    /* JADX INFO: renamed from: B7.h$a */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f333a = new a();

        /* JADX INFO: renamed from: b */
        public static final Function1<Name2, Boolean> f334b = C7655a.f335e;

        /* JADX INFO: renamed from: B7.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MemberScope.kt */
        public static final class C7655a extends Lambda implements Function1<Name2, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final C7655a f335e = new C7655a();

            public C7655a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Name2 it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: a */
        public final Function1<Name2, Boolean> m430a() {
            return f334b;
        }
    }

    /* JADX INFO: renamed from: B7.h$b */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends MemberScopeImpl {

        /* JADX INFO: renamed from: b */
        public static final b f336b = new b();

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo383b() {
            return Sets2.m22029d();
        }

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo385d() {
            return Sets2.m22029d();
        }

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo387f() {
            return Sets2.m22029d();
        }
    }

    /* JADX INFO: renamed from: a */
    Collection<? extends SimpleFunctionDescriptor> mo382a(Name2 name2, LookupLocation2 lookupLocation2);

    /* JADX INFO: renamed from: b */
    Set<Name2> mo383b();

    /* JADX INFO: renamed from: c */
    Collection<? extends PropertyDescriptor2> mo384c(Name2 name2, LookupLocation2 lookupLocation2);

    /* JADX INFO: renamed from: d */
    Set<Name2> mo385d();

    /* JADX INFO: renamed from: f */
    Set<Name2> mo387f();
}
