package p088I7;

import java.util.List;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.SimpleFunctionDescriptorImpl;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p489t8.GivenFunctionsMemberScope;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I7.a, reason: use source file name */
/* JADX INFO: compiled from: CloneableClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CloneableClassScope extends GivenFunctionsMemberScope {

    /* JADX INFO: renamed from: e */
    public static final a f5446e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final Name2 f5447f;

    /* JADX INFO: renamed from: I7.a$a */
    /* JADX INFO: compiled from: CloneableClassScope.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final Name2 m6373a() {
            return CloneableClassScope.f5447f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Name2 name2M29897j = Name2.m29897j("clone");
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        f5447f = name2M29897j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneableClassScope(StorageManager storageManager, ClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(containingClass, "containingClass");
    }

    @Override // p489t8.GivenFunctionsMemberScope
    /* JADX INFO: renamed from: i */
    public List<FunctionDescriptor> mo2049i() {
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM7956i1 = SimpleFunctionDescriptorImpl.m7956i1(m38215l(), Annotations3.f6132a.m7218b(), f5447f, CallableMemberDescriptor.a.DECLARATION, SourceElement.f5860a);
        simpleFunctionDescriptorImplM7956i1.mo7957O0(null, m38215l().mo6914F0(), Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), DescriptorUtils2.m37637j(m38215l()).m3985i(), Modality.OPEN, DescriptorVisibilities.f5887c);
        return CollectionsJVM.m28616e(simpleFunctionDescriptorImplM7956i1);
    }
}
