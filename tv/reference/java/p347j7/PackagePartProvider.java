package p347j7;

import java.util.List;
import p386n6.Collections5;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.z, reason: use source file name */
/* JADX INFO: compiled from: PackagePartProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PackagePartProvider {

    /* JADX INFO: renamed from: j7.z$a */
    /* JADX INFO: compiled from: PackagePartProvider.kt */
    public static final class a implements PackagePartProvider {

        /* JADX INFO: renamed from: a */
        public static final a f16402a = new a();

        @Override // p347j7.PackagePartProvider
        /* JADX INFO: renamed from: a */
        public List<String> mo19032a(String packageFqName) {
            Intrinsics.m19859f(packageFqName, "packageFqName");
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: a */
    List<String> mo19032a(String str);
}
