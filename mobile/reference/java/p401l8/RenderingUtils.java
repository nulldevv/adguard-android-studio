package p401l8;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p139N8.StringsJVM;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l8.n, reason: use source file name */
/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RenderingUtils {
    /* JADX INFO: renamed from: a */
    public static final String m34648a(FqNameUnsafe fqNameUnsafe) {
        Intrinsics3.m34267g(fqNameUnsafe, "<this>");
        List<Name2> listM29882h = fqNameUnsafe.m29882h();
        Intrinsics3.m34266f(listM29882h, "pathSegments(...)");
        return m34650c(listM29882h);
    }

    /* JADX INFO: renamed from: b */
    public static final String m34649b(Name2 name2) {
        Intrinsics3.m34267g(name2, "<this>");
        if (!m34652e(name2)) {
            String strM29900d = name2.m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            return strM29900d;
        }
        StringBuilder sb = new StringBuilder();
        String strM29900d2 = name2.m29900d();
        Intrinsics3.m34266f(strM29900d2, "asString(...)");
        sb.append('`' + strM29900d2);
        sb.append('`');
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final String m34650c(List<Name2> pathSegments) {
        Intrinsics3.m34267g(pathSegments, "pathSegments");
        StringBuilder sb = new StringBuilder();
        for (Name2 name2 : pathSegments) {
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(m34649b(name2));
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static final String m34651d(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics3.m34267g(lowerRendered, "lowerRendered");
        Intrinsics3.m34267g(lowerPrefix, "lowerPrefix");
        Intrinsics3.m34267g(upperRendered, "upperRendered");
        Intrinsics3.m34267g(upperPrefix, "upperPrefix");
        Intrinsics3.m34267g(foldedPrefix, "foldedPrefix");
        if (StringsJVM.m8988K(lowerRendered, lowerPrefix, false, 2, null) && StringsJVM.m8988K(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            Intrinsics3.m34266f(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (Intrinsics3.m34262b(strSubstring, strSubstring2)) {
                return str;
            }
            if (m34653f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m34652e(Name2 name2) {
        String strM29900d = name2.m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        if (!KeywordStringsGenerated.f37111a.contains(strM29900d)) {
            for (int i10 = 0; i10 < strM29900d.length(); i10++) {
                char cCharAt = strM29900d.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strM29900d.length() != 0 && Character.isJavaIdentifierStart(strM29900d.codePointAt(0))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003e  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x003e, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public static final boolean m34653f(String lower, String upper) {
        Intrinsics3.m34267g(lower, "lower");
        Intrinsics3.m34267g(upper, "upper");
        if (!Intrinsics3.m34262b(lower, StringsJVM.m8982E(upper, CallerData.f14938NA, "", false, 4, null))) {
            if (StringsJVM.m8995w(upper, CallerData.f14938NA, false, 2, null)) {
                if (!Intrinsics3.m34262b(lower + '?', upper)) {
                    if (Intrinsics3.m34262b(CoreConstants.LEFT_PARENTHESIS_CHAR + lower + ")?", upper)) {
                        return false;
                    }
                }
            } else {
                if (Intrinsics3.m34262b(CoreConstants.LEFT_PARENTHESIS_CHAR + lower + ")?", upper)) {
                    return false;
                }
            }
        }
        return true;
    }
}
