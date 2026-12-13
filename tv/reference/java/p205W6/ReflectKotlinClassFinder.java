package p205W6;

import java.io.InputStream;
import p053F7.BuiltInSerializerProtocol;
import p053F7.BuiltInsResourceLoader;
import p133O6.StandardNames;
import p327h7.InterfaceC5530g;
import p347j7.KotlinClassFinder;
import p407p7.JvmMetadataVersion;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.g, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClassFinder implements KotlinClassFinder {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f6138a;

    /* JADX INFO: renamed from: b */
    public final BuiltInsResourceLoader f6139b;

    public ReflectKotlinClassFinder(ClassLoader classLoader) {
        Intrinsics.m19859f(classLoader, "classLoader");
        this.f6138a = classLoader;
        this.f6139b = new BuiltInsResourceLoader();
    }

    @Override // p347j7.KotlinClassFinder
    /* JADX INFO: renamed from: a */
    public KotlinClassFinder.a mo7380a(ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m19859f(classId, "classId");
        Intrinsics.m19859f(jvmMetadataVersion, "jvmMetadataVersion");
        return m7382d(ReflectKotlinClassFinder2.m7384b(classId));
    }

    @Override // p347j7.KotlinClassFinder
    /* JADX INFO: renamed from: b */
    public KotlinClassFinder.a mo7381b(InterfaceC5530g javaClass, JvmMetadataVersion jvmMetadataVersion) {
        String strM23562b;
        Intrinsics.m19859f(javaClass, "javaClass");
        Intrinsics.m19859f(jvmMetadataVersion, "jvmMetadataVersion");
        FqName fqNameMo7758d = javaClass.mo7758d();
        if (fqNameMo7758d == null || (strM23562b = fqNameMo7758d.m23562b()) == null) {
            return null;
        }
        return m7382d(strM23562b);
    }

    @Override // p044E7.KotlinMetadataFinder
    /* JADX INFO: renamed from: c */
    public InputStream mo1335c(FqName packageFqName) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        if (packageFqName.m23569i(StandardNames.f4085x)) {
            return this.f6139b.m1667a(BuiltInSerializerProtocol.f1354r.m1661r(packageFqName));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinClassFinder.a m7382d(String str) {
        ReflectKotlinClass2 reflectKotlinClass2M7379a;
        Class<?> clsM7373a = ReflectJavaClassFinder2.m7373a(this.f6138a, str);
        if (clsM7373a == null || (reflectKotlinClass2M7379a = ReflectKotlinClass2.f6135c.m7379a(clsM7373a)) == null) {
            return null;
        }
        return new KotlinClassFinder.a.b(reflectKotlinClass2M7379a, null, 2, null);
    }
}
