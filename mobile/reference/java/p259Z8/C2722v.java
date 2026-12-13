package p259Z8;

import p139N8.Charsets;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.v */
/* JADX INFO: compiled from: -JvmPlatform.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005*\n\u0010\u0007\"\u00020\u00062\u00020\u0006*\n\u0010\t\"\u00020\b2\u00020\b*\n\u0010\u000b\"\u00020\n2\u00020\n*\n\u0010\r\"\u00020\f2\u00020\f*\n\u0010\u000f\"\u00020\u000e2\u00020\u000e*\n\u0010\u0011\"\u00020\u00102\u00020\u0010*\n\u0010\u0013\"\u00020\u00122\u00020\u0012¨\u0006\u0014"}, m34209d2 = {"", "", "b", "([B)Ljava/lang/String;", "a", "(Ljava/lang/String;)[B", "Ljava/lang/ArrayIndexOutOfBoundsException;", "ArrayIndexOutOfBoundsException", "Ljava/io/Closeable;", "Closeable", "Ljava/io/EOFException;", "EOFException", "Ljava/io/FileNotFoundException;", "FileNotFoundException", "Ljava/io/IOException;", "IOException", "Ljava/util/concurrent/locks/ReentrantLock;", "Lock", "Ljava/net/ProtocolException;", "ProtocolException", "okio"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C2722v {
    /* JADX INFO: renamed from: a */
    public static final byte[] m14224a(String str) {
        Intrinsics3.m34267g(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: b */
    public static final String m14225b(byte[] bArr) {
        Intrinsics3.m34267g(bArr, "<this>");
        return new String(bArr, Charsets.UTF_8);
    }
}
