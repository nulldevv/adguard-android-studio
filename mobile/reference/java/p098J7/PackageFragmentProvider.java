package p098J7;

import java.util.Collection;
import java.util.List;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: J7.M, reason: use source file name */
/* JADX INFO: compiled from: PackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PackageFragmentProvider {
    /* JADX INFO: renamed from: a */
    List<PackageFragmentDescriptor> mo6880a(FqName fqName);

    /* JADX INFO: renamed from: l */
    Collection<FqName> mo6881l(FqName fqName, Function1<? super Name2, Boolean> function1);
}
