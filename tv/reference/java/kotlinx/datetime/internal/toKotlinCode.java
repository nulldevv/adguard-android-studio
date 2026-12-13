package kotlinx.datetime.internal;

import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.ToKotlinCodeKt, reason: use source file name */
/* JADX INFO: compiled from: toKotlinCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\f\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000¨\u0006\u0003"}, m19802d2 = {"toKotlinCode", "", "", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class toKotlinCode {
    public static final String toKotlinCode(String str) {
        Intrinsics.m19859f(str, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append('\"');
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\b') {
                sb.append("\\b");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    public static final String toKotlinCode(char c9) {
        if (c9 == '\'') {
            return "'\\''";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(CoreConstants.SINGLE_QUOTE_CHAR);
        sb.append(c9);
        sb.append(CoreConstants.SINGLE_QUOTE_CHAR);
        return sb.toString();
    }
}
