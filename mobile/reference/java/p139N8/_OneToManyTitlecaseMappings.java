package p139N8;

import java.util.Locale;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N8.C, reason: use source file name */
/* JADX INFO: compiled from: _OneToManyTitlecaseMappings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\f\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"", "", "a", "(C)Ljava/lang/String;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class _OneToManyTitlecaseMappings {
    /* JADX INFO: renamed from: a */
    public static final String m8838a(char c10) {
        String strValueOf = String.valueOf(c10);
        Intrinsics3.m34265e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics3.m34266f(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c10));
        }
        if (c10 == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        Intrinsics3.m34265e(upperCase, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = upperCase.substring(1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        Intrinsics3.m34265e(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }
}
