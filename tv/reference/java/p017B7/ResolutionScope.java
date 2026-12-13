package p017B7;

import java.util.Collection;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p232Z6.LookupLocation2;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: B7.k, reason: use source file name */
/* JADX INFO: compiled from: ResolutionScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ResolutionScope {

    /* JADX INFO: renamed from: B7.k$a */
    /* JADX INFO: compiled from: ResolutionScope.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Collection m433a(ResolutionScope resolutionScope, MemberScope2 memberScope2, Function1 function1, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i9 & 1) != 0) {
                memberScope2 = MemberScope2.f307o;
            }
            if ((i9 & 2) != 0) {
                function1 = MemberScope3.f332a.m430a();
            }
            return resolutionScope.mo388g(memberScope2, function1);
        }
    }

    /* JADX INFO: renamed from: e */
    ClassifierDescriptor mo386e(Name2 name2, LookupLocation2 lookupLocation2);

    /* JADX INFO: renamed from: g */
    Collection<DeclarationDescriptor> mo388g(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);
}
