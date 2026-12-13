package p242a7;

import p007A6.JvmPlatformAnnotations;
import p152Q7.capitalizeDecapitalize;
import p197V7.StringsJVM;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.A, reason: use source file name */
/* JADX INFO: compiled from: JvmAbi.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmAbi {

    /* JADX INFO: renamed from: a */
    public static final JvmAbi f6965a = new JvmAbi();

    /* JADX INFO: renamed from: b */
    public static final FqName f6966b;

    /* JADX INFO: renamed from: c */
    public static final ClassId f6967c;

    /* JADX INFO: renamed from: d */
    public static final ClassId f6968d;

    /* JADX INFO: renamed from: e */
    public static final ClassId f6969e;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmField");
        f6966b = fqName;
        ClassId classIdM23550m = ClassId.m23550m(fqName);
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        f6967c = classIdM23550m;
        ClassId classIdM23550m2 = ClassId.m23550m(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        Intrinsics.m19858e(classIdM23550m2, "topLevel(...)");
        f6968d = classIdM23550m2;
        ClassId classIdM23548e = ClassId.m23548e("kotlin/jvm/internal/RepeatableContainer");
        Intrinsics.m19858e(classIdM23548e, "fromString(...)");
        f6969e = classIdM23548e;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m8713b(String propertyName) {
        Intrinsics.m19859f(propertyName, "propertyName");
        if (m8717f(propertyName)) {
            return propertyName;
        }
        return "get" + capitalizeDecapitalize.m5626a(propertyName);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: c */
    public static final boolean m8714c(String name) {
        Intrinsics.m19859f(name, "name");
        return StringsJVM.m7134K(name, "get", false, 2, null) || StringsJVM.m7134K(name, "is", false, 2, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final boolean m8715d(String name) {
        Intrinsics.m19859f(name, "name");
        return StringsJVM.m7134K(name, "set", false, 2, null);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: e */
    public static final String m8716e(String propertyName) {
        String strM5626a;
        Intrinsics.m19859f(propertyName, "propertyName");
        StringBuilder sb = new StringBuilder();
        sb.append("set");
        if (m8717f(propertyName)) {
            strM5626a = propertyName.substring(2);
            Intrinsics.m19858e(strM5626a, "substring(...)");
        } else {
            strM5626a = capitalizeDecapitalize.m5626a(propertyName);
        }
        sb.append(strM5626a);
        return sb.toString();
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: f */
    public static final boolean m8717f(String name) {
        Intrinsics.m19859f(name, "name");
        if (!StringsJVM.m7134K(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics.m19861h(97, cCharAt) > 0 || Intrinsics.m19861h(cCharAt, 122) > 0;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m8718a() {
        return f6969e;
    }
}
