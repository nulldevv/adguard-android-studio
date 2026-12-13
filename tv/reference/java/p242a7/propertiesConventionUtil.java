package p242a7;

import java.util.List;
import p152Q7.capitalizeDecapitalize;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.F, reason: use source file name */
/* JADX INFO: compiled from: propertiesConventionUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class propertiesConventionUtil {
    /* JADX INFO: renamed from: a */
    public static final List<Name2> m8739a(Name2 name) {
        Intrinsics.m19859f(name, "name");
        String strM23597e = name.m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        if (JvmAbi.m8714c(strM23597e)) {
            return Collections5.m22329q(m8740b(name));
        }
        return JvmAbi.m8715d(strM23597e) ? m8744f(name) : BuiltinSpecialProperties.f7058a.m8830b(name);
    }

    /* JADX INFO: renamed from: b */
    public static final Name2 m8740b(Name2 methodName) {
        Intrinsics.m19859f(methodName, "methodName");
        Name2 name2M8743e = m8743e(methodName, "get", false, null, 12, null);
        return name2M8743e == null ? m8743e(methodName, "is", false, null, 8, null) : name2M8743e;
    }

    /* JADX INFO: renamed from: c */
    public static final Name2 m8741c(Name2 methodName, boolean z9) {
        Intrinsics.m19859f(methodName, "methodName");
        return m8743e(methodName, "set", false, z9 ? "is" : null, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public static final Name2 m8742d(Name2 name2, String str, boolean z9, String str2) {
        if (name2.m23600k()) {
            return null;
        }
        String strM23599g = name2.m23599g();
        Intrinsics.m19858e(strM23599g, "getIdentifier(...)");
        if (!StringsJVM.m7134K(strM23599g, str, false, 2, null) || strM23599g.length() == str.length()) {
            return null;
        }
        char cCharAt = strM23599g.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return Name2.m23594j(str2 + Strings2.m7211s0(strM23599g, str));
        }
        if (!z9) {
            return name2;
        }
        String strM5628c = capitalizeDecapitalize.m5628c(Strings2.m7211s0(strM23599g, str), true);
        if (Name2.m23595l(strM5628c)) {
            return Name2.m23594j(strM5628c);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Name2 m8743e(Name2 name2, String str, boolean z9, String str2, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z9 = true;
        }
        if ((i9 & 8) != 0) {
            str2 = null;
        }
        return m8742d(name2, str, z9, str2);
    }

    /* JADX INFO: renamed from: f */
    public static final List<Name2> m8744f(Name2 methodName) {
        Intrinsics.m19859f(methodName, "methodName");
        return Collections5.m22330r(m8741c(methodName, false), m8741c(methodName, true));
    }
}
