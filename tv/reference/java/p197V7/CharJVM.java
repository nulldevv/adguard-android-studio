package p197V7;

import p070H6.PrimitiveRanges2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: V7.b, reason: use source file name */
/* JADX INFO: compiled from: CharJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"", "", "c", "(C)Z", "char", "", "radix", "b", "(CI)I", "a", "(I)I", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/CharsKt")
public class CharJVM {
    /* JADX INFO: renamed from: a */
    public static int m6993a(int i9) {
        if (new PrimitiveRanges2(2, 36).m2249h(i9)) {
            return i9;
        }
        throw new IllegalArgumentException("radix " + i9 + " was not in valid range " + new PrimitiveRanges2(2, 36));
    }

    /* JADX INFO: renamed from: b */
    public static final int m6994b(char c9, int i9) {
        return Character.digit((int) c9, i9);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6995c(char c9) {
        return Character.isWhitespace(c9) || Character.isSpaceChar(c9);
    }
}
