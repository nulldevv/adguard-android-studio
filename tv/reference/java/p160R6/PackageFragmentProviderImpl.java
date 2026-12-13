package p160R6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p188U7._Sequences;
import p386n6._Collections;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: R6.N, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PackageFragmentProviderImpl implements PackageFragmentProvider3 {

    /* JADX INFO: renamed from: a */
    public final Collection<PackageFragmentDescriptor> f5082a;

    /* JADX INFO: renamed from: R6.N$a */
    /* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
    public static final class a extends Lambda implements Function1<PackageFragmentDescriptor, FqName> {

        /* JADX INFO: renamed from: e */
        public static final a f5083e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke(PackageFragmentDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return it.mo5767d();
        }
    }

    /* JADX INFO: renamed from: R6.N$b */
    /* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
    public static final class b extends Lambda implements Function1<FqName, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FqName f5084e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FqName fqName) {
            super(1);
            this.f5084e = fqName;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FqName it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(!it.m23564d() && Intrinsics.m19854a(it.m23565e(), this.f5084e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackageFragmentProviderImpl(Collection<? extends PackageFragmentDescriptor> packageFragments) {
        Intrinsics.m19859f(packageFragments, "packageFragments");
        this.f5082a = packageFragments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: a */
    public void mo1235a(FqName fqName, Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(packageFragments, "packageFragments");
        for (Object obj : this.f5082a) {
            if (Intrinsics.m19854a(((PackageFragmentDescriptor) obj).mo5767d(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: b */
    public List<PackageFragmentDescriptor> mo1236b(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        Collection<PackageFragmentDescriptor> collection = this.f5082a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (Intrinsics.m19854a(((PackageFragmentDescriptor) obj).mo5767d(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p160R6.PackageFragmentProvider3
    /* JADX INFO: renamed from: c */
    public boolean mo1237c(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        Collection<PackageFragmentDescriptor> collection = this.f5082a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m19854a(((PackageFragmentDescriptor) it.next()).mo5767d(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p160R6.PackageFragmentProvider
    /* JADX INFO: renamed from: q */
    public Collection<FqName> mo1244q(FqName fqName, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return _Sequences.m6910E(_Sequences.m6917o(_Sequences.m6927y(_Collections.m21901Z(this.f5082a), a.f5083e), new b(fqName)));
    }
}
