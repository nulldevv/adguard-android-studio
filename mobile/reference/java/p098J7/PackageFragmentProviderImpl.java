package p098J7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p129M8._Sequences;
import p334f7._Collections;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: J7.N, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PackageFragmentProviderImpl implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final Collection<PackageFragmentDescriptor> f5845a;

    /* JADX INFO: renamed from: J7.N$a */
    /* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
    public static final class a extends Lambda implements Function1<PackageFragmentDescriptor, FqName> {

        /* JADX INFO: renamed from: e */
        public static final a f5846e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke(PackageFragmentDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo6879d();
        }
    }

    /* JADX INFO: renamed from: J7.N$b */
    /* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
    public static final class b extends Lambda implements Function1<FqName, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FqName f5847e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FqName fqName) {
            super(1);
            this.f5847e = fqName;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FqName it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(!it.m29867d() && Intrinsics3.m34262b(it.m29868e(), this.f5847e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackageFragmentProviderImpl(Collection<? extends PackageFragmentDescriptor> packageFragments) {
        Intrinsics3.m34267g(packageFragments, "packageFragments");
        this.f5845a = packageFragments;
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List<PackageFragmentDescriptor> mo6880a(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        Collection<PackageFragmentDescriptor> collection = this.f5845a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (Intrinsics3.m34262b(((PackageFragmentDescriptor) obj).mo6879d(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: b */
    public void mo6882b(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(packageFragments, "packageFragments");
        for (Object obj : this.f5845a) {
            if (Intrinsics3.m34262b(((PackageFragmentDescriptor) obj).mo6879d(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // p098J7.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo6883c(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        Collection<PackageFragmentDescriptor> collection = this.f5845a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (Intrinsics3.m34262b(((PackageFragmentDescriptor) it.next()).mo6879d(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p098J7.PackageFragmentProvider
    /* JADX INFO: renamed from: l */
    public Collection<FqName> mo6881l(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return _Sequences.m8222F(_Sequences.m8229o(_Sequences.m8239y(_Collections.m28193Z(this.f5845a), a.f5846e), new b(fqName)));
    }
}
