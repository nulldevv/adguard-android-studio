package p284b8;

import java.util.List;
import p334f7.Collections4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.z, reason: use source file name */
/* JADX INFO: compiled from: PackagePartProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface PackagePartProvider {

    /* JADX INFO: renamed from: b8.z$a */
    /* JADX INFO: compiled from: PackagePartProvider.kt */
    public static final class a implements PackagePartProvider {

        /* JADX INFO: renamed from: a */
        public static final a f14437a = new a();

        @Override // p284b8.PackagePartProvider
        /* JADX INFO: renamed from: a */
        public List<String> mo15875a(String packageFqName) {
            Intrinsics3.m34267g(packageFqName, "packageFqName");
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: a */
    List<String> mo15875a(String str);
}
