package p139N8;

import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: N8.b, reason: use source file name */
/* JADX INFO: compiled from: CharJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"", "", "c", "(C)Z", "char", "", "radix", "b", "(CI)I", "a", "(I)I", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/text/CharsKt")
public class CharJVM {
    /* JADX INFO: renamed from: a */
    public static int m8842a(int i10) {
        if (new PrimitiveRanges2(2, 36).m40787h(i10)) {
            return i10;
        }
        throw new IllegalArgumentException("radix " + i10 + " was not in valid range " + new PrimitiveRanges2(2, 36));
    }

    /* JADX INFO: renamed from: b */
    public static final int m8843b(char c10, int i10) {
        return Character.digit((int) c10, i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8844c(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }
}
