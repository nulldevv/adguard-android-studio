package p447t7;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p197V7.StringsJVM;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t7.n, reason: use source file name */
/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RenderingUtils {
    /* JADX INFO: renamed from: a */
    public static final String m25046a(FqNameUnsafe fqNameUnsafe) {
        Intrinsics.m19859f(fqNameUnsafe, "<this>");
        List<Name2> listM23579h = fqNameUnsafe.m23579h();
        Intrinsics.m19858e(listM23579h, "pathSegments(...)");
        return m25048c(listM23579h);
    }

    /* JADX INFO: renamed from: b */
    public static final String m25047b(Name2 name2) {
        Intrinsics.m19859f(name2, "<this>");
        if (!m25050e(name2)) {
            String strM23597e = name2.m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            return strM23597e;
        }
        StringBuilder sb = new StringBuilder();
        String strM23597e2 = name2.m23597e();
        Intrinsics.m19858e(strM23597e2, "asString(...)");
        sb.append('`' + strM23597e2);
        sb.append('`');
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final String m25048c(List<Name2> pathSegments) {
        Intrinsics.m19859f(pathSegments, "pathSegments");
        StringBuilder sb = new StringBuilder();
        for (Name2 name2 : pathSegments) {
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(m25047b(name2));
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static final String m25049d(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics.m19859f(lowerRendered, "lowerRendered");
        Intrinsics.m19859f(lowerPrefix, "lowerPrefix");
        Intrinsics.m19859f(upperRendered, "upperRendered");
        Intrinsics.m19859f(upperPrefix, "upperPrefix");
        Intrinsics.m19859f(foldedPrefix, "foldedPrefix");
        if (StringsJVM.m7134K(lowerRendered, lowerPrefix, false, 2, null) && StringsJVM.m7134K(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            Intrinsics.m19858e(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            Intrinsics.m19858e(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (Intrinsics.m19854a(strSubstring, strSubstring2)) {
                return str;
            }
            if (m25051f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m25050e(Name2 name2) {
        String strM23597e = name2.m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        if (!KeywordStringsGenerated.f20905a.contains(strM23597e)) {
            for (int i9 = 0; i9 < strM23597e.length(); i9++) {
                char cCharAt = strM23597e.charAt(i9);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strM23597e.length() != 0 && Character.isJavaIdentifierStart(strM23597e.codePointAt(0))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003e  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x003e, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public static final boolean m25051f(String lower, String upper) {
        Intrinsics.m19859f(lower, "lower");
        Intrinsics.m19859f(upper, "upper");
        if (!Intrinsics.m19854a(lower, StringsJVM.m7128E(upper, CallerData.f8635NA, "", false, 4, null))) {
            if (StringsJVM.m7141w(upper, CallerData.f8635NA, false, 2, null)) {
                if (!Intrinsics.m19854a(lower + '?', upper)) {
                    if (Intrinsics.m19854a(CoreConstants.LEFT_PARENTHESIS_CHAR + lower + ")?", upper)) {
                        return false;
                    }
                }
            } else {
                if (Intrinsics.m19854a(CoreConstants.LEFT_PARENTHESIS_CHAR + lower + ")?", upper)) {
                    return false;
                }
            }
        }
        return true;
    }
}
