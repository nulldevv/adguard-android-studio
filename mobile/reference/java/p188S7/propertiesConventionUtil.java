package p188S7;

import java.util.List;
import p089I8.capitalizeDecapitalize;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.F, reason: use source file name */
/* JADX INFO: compiled from: propertiesConventionUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class propertiesConventionUtil {
    /* JADX INFO: renamed from: a */
    public static final List<Name2> m10868a(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        String strM29900d = name.m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        if (JvmAbi.m10843c(strM29900d)) {
            return Collections4.m28628q(m10869b(name));
        }
        return JvmAbi.m10844d(strM29900d) ? m10873f(name) : BuiltinSpecialProperties.f9494a.m10959b(name);
    }

    /* JADX INFO: renamed from: b */
    public static final Name2 m10869b(Name2 methodName) {
        Intrinsics3.m34267g(methodName, "methodName");
        Name2 name2M10872e = m10872e(methodName, "get", false, null, 12, null);
        return name2M10872e == null ? m10872e(methodName, "is", false, null, 8, null) : name2M10872e;
    }

    /* JADX INFO: renamed from: c */
    public static final Name2 m10870c(Name2 methodName, boolean z9) {
        Intrinsics3.m34267g(methodName, "methodName");
        return m10872e(methodName, "set", false, z9 ? "is" : null, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public static final Name2 m10871d(Name2 name2, String str, boolean z9, String str2) {
        if (name2.m29903k()) {
            return null;
        }
        String strM29902f = name2.m29902f();
        Intrinsics3.m34266f(strM29902f, "getIdentifier(...)");
        if (!StringsJVM.m8988K(strM29902f, str, false, 2, null) || strM29902f.length() == str.length()) {
            return null;
        }
        char cCharAt = strM29902f.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return Name2.m29897j(str2 + Strings2.m9065s0(strM29902f, str));
        }
        if (!z9) {
            return name2;
        }
        String strM6479c = capitalizeDecapitalize.m6479c(Strings2.m9065s0(strM29902f, str), true);
        if (Name2.m29898l(strM6479c)) {
            return Name2.m29897j(strM6479c);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Name2 m10872e(Name2 name2, String str, boolean z9, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = true;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return m10871d(name2, str, z9, str2);
    }

    /* JADX INFO: renamed from: f */
    public static final List<Name2> m10873f(Name2 methodName) {
        Intrinsics3.m34267g(methodName, "methodName");
        return Collections4.m28629r(m10870c(methodName, false), m10870c(methodName, true));
    }
}
