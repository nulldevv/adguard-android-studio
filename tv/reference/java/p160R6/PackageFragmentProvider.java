package p160R6;

import java.util.Collection;
import java.util.List;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: R6.M, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PackageFragmentProvider {
    /* JADX INFO: renamed from: b */
    List<PackageFragmentDescriptor> mo1236b(FqName fqName);

    /* JADX INFO: renamed from: q */
    Collection<FqName> mo1244q(FqName fqName, Function1<? super Name2, Boolean> function1);
}
