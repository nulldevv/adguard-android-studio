package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A, reason: use source file name */
/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Internal2 {

    /* JADX INFO: renamed from: a */
    public static final Charset f26121a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final Charset f26122b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    public static final Charset f26123c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d */
    public static final byte[] f26124d;

    /* JADX INFO: renamed from: e */
    public static final ByteBuffer f26125e;

    /* JADX INFO: renamed from: f */
    public static final CodedInputStream f26126f;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$a */
    /* JADX INFO: compiled from: Internal.java */
    public interface a extends i<Boolean> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$b */
    /* JADX INFO: compiled from: Internal.java */
    public interface b extends i<Double> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$c */
    /* JADX INFO: compiled from: Internal.java */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$d */
    /* JADX INFO: compiled from: Internal.java */
    public interface d<T extends c> {
        /* JADX INFO: renamed from: a */
        T mo24964a(int i10);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$e */
    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo24965a(int i10);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$f */
    /* JADX INFO: compiled from: Internal.java */
    public interface f extends i<Float> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$g */
    /* JADX INFO: compiled from: Internal.java */
    public interface g extends i<Integer> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$h */
    /* JADX INFO: compiled from: Internal.java */
    public interface h extends i<Long> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$i */
    /* JADX INFO: compiled from: Internal.java */
    public interface i<E> extends List<E>, RandomAccess {
        /* JADX INFO: renamed from: D */
        i<E> mo24966D(int i10);

        /* JADX INFO: renamed from: P0 */
        boolean mo24967P0();

        /* JADX INFO: renamed from: v */
        void mo24968v();
    }

    static {
        byte[] bArr = new byte[0];
        f26124d = bArr;
        f26125e = ByteBuffer.wrap(bArr);
        f26126f = CodedInputStream.m25329h(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m24954a(T t10) {
        t10.getClass();
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m24955b(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m24956c(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: d */
    public static int m24957d(byte[] bArr) {
        return m24958e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    public static int m24958e(byte[] bArr, int i10, int i11) {
        int iM24962i = m24962i(i11, bArr, i10, i11);
        if (iM24962i == 0) {
            return 1;
        }
        return iM24962i;
    }

    /* JADX INFO: renamed from: f */
    public static int m24959f(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m24960g(byte[] bArr) {
        return Utf83.m25805m(bArr);
    }

    /* JADX INFO: renamed from: h */
    public static Object m24961h(Object obj, Object obj2) {
        return ((MessageLite) obj).mo25058b().mo25066f0((MessageLite) obj2).mo25067p0();
    }

    /* JADX INFO: renamed from: i */
    public static int m24962i(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    /* JADX INFO: renamed from: j */
    public static String m24963j(byte[] bArr) {
        return new String(bArr, f26122b);
    }
}
