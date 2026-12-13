package p003A2;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: A2.d, reason: use source file name */
/* JADX INFO: compiled from: ByteArrayExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m19802d2 = {"", "c", "([B)[B", "", "b", "([B)Z", "a", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ByteArrayExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m75a(byte[] bArr) {
        return !m76b(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m76b(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m77c(byte[] bArr) {
        if (m75a(bArr)) {
            return bArr;
        }
        return null;
    }
}
