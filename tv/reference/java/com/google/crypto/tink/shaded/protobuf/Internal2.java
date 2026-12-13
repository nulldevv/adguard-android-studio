package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A, reason: use source file name */
/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Internal2 {

    /* JADX INFO: renamed from: a */
    public static final Charset f11734a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final Charset f11735b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    public static final Charset f11736c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d */
    public static final byte[] f11737d;

    /* JADX INFO: renamed from: e */
    public static final ByteBuffer f11738e;

    /* JADX INFO: renamed from: f */
    public static final CodedInputStream f11739f;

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
        T mo12985a(int i9);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.A$e */
    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo12986a(int i9);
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
        /* JADX INFO: renamed from: B */
        i<E> mo12987B(int i9);

        /* JADX INFO: renamed from: H0 */
        boolean mo12988H0();

        /* JADX INFO: renamed from: u */
        void mo12989u();
    }

    static {
        byte[] bArr = new byte[0];
        f11737d = bArr;
        f11738e = ByteBuffer.wrap(bArr);
        f11739f = CodedInputStream.m13350h(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m12975a(T t9) {
        t9.getClass();
        return t9;
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m12976b(T t9, String str) {
        if (t9 != null) {
            return t9;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m12977c(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: d */
    public static int m12978d(byte[] bArr) {
        return m12979e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    public static int m12979e(byte[] bArr, int i9, int i10) {
        int iM12983i = m12983i(i10, bArr, i9, i10);
        if (iM12983i == 0) {
            return 1;
        }
        return iM12983i;
    }

    /* JADX INFO: renamed from: f */
    public static int m12980f(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m12981g(byte[] bArr) {
        return Utf82.m13826m(bArr);
    }

    /* JADX INFO: renamed from: h */
    public static Object m12982h(Object obj, Object obj2) {
        return ((MessageLite) obj).mo13079b().mo13087g0((MessageLite) obj2).mo13088o0();
    }

    /* JADX INFO: renamed from: i */
    public static int m12983i(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    /* JADX INFO: renamed from: j */
    public static String m12984j(byte[] bArr) {
        return new String(bArr, f11735b);
    }
}
