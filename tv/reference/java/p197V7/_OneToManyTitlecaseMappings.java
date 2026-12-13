package p197V7;

import java.util.Locale;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.C, reason: use source file name */
/* JADX INFO: compiled from: _OneToManyTitlecaseMappings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\f\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"", "", "a", "(C)Ljava/lang/String;", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class _OneToManyTitlecaseMappings {
    /* JADX INFO: renamed from: a */
    public static final String m6989a(char c9) {
        String strValueOf = String.valueOf(c9);
        Intrinsics.m19857d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics.m19858e(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c9));
        }
        if (c9 == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        Intrinsics.m19857d(upperCase, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = upperCase.substring(1);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        Intrinsics.m19857d(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }
}
