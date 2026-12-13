package p188S7;

import p089I8.capitalizeDecapitalize;
import p139N8.StringsJVM;
import p368i8.ClassId;
import p368i8.FqName;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.A, reason: use source file name */
/* JADX INFO: compiled from: JvmAbi.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmAbi {

    /* JADX INFO: renamed from: a */
    public static final JvmAbi f9401a = new JvmAbi();

    /* JADX INFO: renamed from: b */
    public static final FqName f9402b;

    /* JADX INFO: renamed from: c */
    public static final ClassId f9403c;

    /* JADX INFO: renamed from: d */
    public static final ClassId f9404d;

    /* JADX INFO: renamed from: e */
    public static final ClassId f9405e;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmField");
        f9402b = fqName;
        ClassId classIdM29853m = ClassId.m29853m(fqName);
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        f9403c = classIdM29853m;
        ClassId classIdM29853m2 = ClassId.m29853m(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        Intrinsics3.m34266f(classIdM29853m2, "topLevel(...)");
        f9404d = classIdM29853m2;
        ClassId classIdM29851e = ClassId.m29851e("kotlin/jvm/internal/RepeatableContainer");
        Intrinsics3.m34266f(classIdM29851e, "fromString(...)");
        f9405e = classIdM29851e;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m10842b(String propertyName) {
        Intrinsics3.m34267g(propertyName, "propertyName");
        if (m10846f(propertyName)) {
            return propertyName;
        }
        return "get" + capitalizeDecapitalize.m6477a(propertyName);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: c */
    public static final boolean m10843c(String name) {
        Intrinsics3.m34267g(name, "name");
        return StringsJVM.m8988K(name, "get", false, 2, null) || StringsJVM.m8988K(name, "is", false, 2, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final boolean m10844d(String name) {
        Intrinsics3.m34267g(name, "name");
        return StringsJVM.m8988K(name, "set", false, 2, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: e */
    public static final String m10845e(String propertyName) {
        String strM6477a;
        Intrinsics3.m34267g(propertyName, "propertyName");
        StringBuilder sb = new StringBuilder();
        sb.append("set");
        if (m10846f(propertyName)) {
            strM6477a = propertyName.substring(2);
            Intrinsics3.m34266f(strM6477a, "substring(...)");
        } else {
            strM6477a = capitalizeDecapitalize.m6477a(propertyName);
        }
        sb.append(strM6477a);
        return sb.toString();
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: f */
    public static final boolean m10846f(String name) {
        Intrinsics3.m34267g(name, "name");
        if (!StringsJVM.m8988K(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics3.m34269i(97, cCharAt) > 0 || Intrinsics3.m34269i(cCharAt, 122) > 0;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m10847a() {
        return f9405e;
    }
}
