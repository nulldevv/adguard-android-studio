package p328h8;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.u, reason: use source file name */
/* JADX INFO: compiled from: Utf8.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "", "beginIndex", "endIndex", "", "a", "(Ljava/lang/String;II)J", "okio"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Utf83 {
    /* JADX INFO: renamed from: a */
    public static final long m15502a(String str, int i9, int i10) {
        int i11;
        Intrinsics.m19859f(str, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i9).toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i10 + " < " + i9).toString());
        }
        if (i10 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i10 + " > " + str.length()).toString());
        }
        long j9 = 0;
        while (i9 < i10) {
            char cCharAt = str.charAt(i9);
            if (cCharAt < 128) {
                j9++;
            } else {
                if (cCharAt < 2048) {
                    i11 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i11 = 3;
                } else {
                    int i12 = i9 + 1;
                    char cCharAt2 = i12 < i10 ? str.charAt(i12) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j9++;
                        i9 = i12;
                    } else {
                        j9 += (long) 4;
                        i9 += 2;
                    }
                }
                j9 += (long) i11;
            }
            i9++;
        }
        return j9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m15503b(String str, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        return m15502a(str, i9, i10);
    }
}
