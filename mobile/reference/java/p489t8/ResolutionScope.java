package p489t8;

import java.util.Collection;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p178R7.LookupLocation2;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: t8.k, reason: use source file name */
/* JADX INFO: compiled from: ResolutionScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ResolutionScope {

    /* JADX INFO: renamed from: t8.k$a */
    /* JADX INFO: compiled from: ResolutionScope.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Collection m38221a(ResolutionScope resolutionScope, MemberScope2 memberScope2, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i10 & 1) != 0) {
                memberScope2 = MemberScope2.f40024o;
            }
            if ((i10 & 2) != 0) {
                function1 = MemberScope3.f40049a.m38218a();
            }
            return resolutionScope.mo1458g(memberScope2, function1);
        }
    }

    /* JADX INFO: renamed from: e */
    ClassifierDescriptor mo1456e(Name2 name2, LookupLocation2 lookupLocation2);

    /* JADX INFO: renamed from: g */
    Collection<DeclarationDescriptor> mo1458g(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1);
}
