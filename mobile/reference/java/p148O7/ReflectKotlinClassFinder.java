package p148O7;

import java.io.InputStream;
import p068G7.StandardNames;
import p258Z7.InterfaceC2681g;
import p284b8.KotlinClassFinder;
import p357h8.JvmMetadataVersion;
import p368i8.ClassId;
import p368i8.FqName;
import p533x8.BuiltInSerializerProtocol;
import p533x8.BuiltInsResourceLoader;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.g, reason: use source file name */
/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectKotlinClassFinder implements KotlinClassFinder {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f7968a;

    /* JADX INFO: renamed from: b */
    public final BuiltInsResourceLoader f7969b;

    public ReflectKotlinClassFinder(ClassLoader classLoader) {
        Intrinsics3.m34267g(classLoader, "classLoader");
        this.f7968a = classLoader;
        this.f7969b = new BuiltInsResourceLoader();
    }

    @Override // p284b8.KotlinClassFinder
    /* JADX INFO: renamed from: a */
    public KotlinClassFinder.a mo9311a(InterfaceC2681g javaClass, JvmMetadataVersion jvmMetadataVersion) {
        String strM29865b;
        Intrinsics3.m34267g(javaClass, "javaClass");
        Intrinsics3.m34267g(jvmMetadataVersion, "jvmMetadataVersion");
        FqName fqNameMo9769d = javaClass.mo9769d();
        if (fqNameMo9769d == null || (strM29865b = fqNameMo9769d.m29865b()) == null) {
            return null;
        }
        return m9314d(strM29865b);
    }

    @Override // p284b8.KotlinClassFinder
    /* JADX INFO: renamed from: b */
    public KotlinClassFinder.a mo9312b(ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics3.m34267g(classId, "classId");
        Intrinsics3.m34267g(jvmMetadataVersion, "jvmMetadataVersion");
        return m9314d(ReflectKotlinClassFinder2.m9316b(classId));
    }

    @Override // p522w8.KotlinMetadataFinder
    /* JADX INFO: renamed from: c */
    public InputStream mo9313c(FqName packageFqName) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        if (packageFqName.m29872i(StandardNames.f2751x)) {
            return this.f7969b.m40016a(BuiltInSerializerProtocol.f41837r.m40011r(packageFqName));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinClassFinder.a m9314d(String str) {
        ReflectKotlinClass2 reflectKotlinClass2M9310a;
        Class<?> clsM9304a = ReflectJavaClassFinder2.m9304a(this.f7968a, str);
        if (clsM9304a == null || (reflectKotlinClass2M9310a = ReflectKotlinClass2.f7965c.m9310a(clsM9304a)) == null) {
            return null;
        }
        return new KotlinClassFinder.a.b(reflectKotlinClass2M9310a, null, 2, null);
    }
}
