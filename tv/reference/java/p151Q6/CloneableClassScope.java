package p151Q6;

import java.util.List;
import p017B7.GivenFunctionsMemberScope;
import p071H7.StorageManager;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.SimpleFunctionDescriptorImpl;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q6.a, reason: use source file name */
/* JADX INFO: compiled from: CloneableClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CloneableClassScope extends GivenFunctionsMemberScope {

    /* JADX INFO: renamed from: e */
    public static final a f4877e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final Name2 f4878f;

    /* JADX INFO: renamed from: Q6.a$a */
    /* JADX INFO: compiled from: CloneableClassScope.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final Name2 m5524a() {
            return CloneableClassScope.f4878f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Name2 name2M23594j = Name2.m23594j("clone");
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        f4878f = name2M23594j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneableClassScope(StorageManager storageManager, ClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(containingClass, "containingClass");
    }

    @Override // p017B7.GivenFunctionsMemberScope
    /* JADX INFO: renamed from: i */
    public List<FunctionDescriptor> mo422i() {
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM6654i1 = SimpleFunctionDescriptorImpl.m6654i1(m425l(), Annotations3.f5341b.m6144b(), f4878f, CallableMemberDescriptor.a.DECLARATION, SourceElement.f5097a);
        simpleFunctionDescriptorImplM6654i1.mo6655O0(null, m425l().mo5798F0(), Collections5.m22325m(), Collections5.m22325m(), Collections5.m22325m(), DescriptorUtils2.m26262j(m425l()).m4926i(), Modality.OPEN, DescriptorVisibilities.f5124c);
        return CollectionsJVM.m22317e(simpleFunctionDescriptorImplM6654i1);
    }
}
