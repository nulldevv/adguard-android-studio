package kotlinx.datetime.internal;

import p139N8.StringsJVM;
import p323e7.UByte;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: BinaryDataReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\nJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010!\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m34209d2 = {"Lkotlinx/datetime/internal/BinaryDataReader;", "", "", "bytes", "", "position", "<init>", "([BI)V", "", "readByte", "()B", "Le7/u;", "readUnsignedByte-w2LRezQ", "readUnsignedByte", "readInt", "()I", "", "readLong", "()J", "exactLength", "", "readUtf8String", "(I)Ljava/lang/String;", "fieldSize", "readNullTerminatedUtf8String", "", "readAsciiChar", "()C", "length", "Le7/E;", "skip", "(I)V", "[B", "I", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BinaryDataReader {
    private final byte[] bytes;
    private int position;

    public BinaryDataReader(byte[] bytes, int i10) {
        Intrinsics3.m34267g(bytes, "bytes");
        this.bytes = bytes;
        this.position = i10;
    }

    public final char readAsciiChar() {
        return (char) readByte();
    }

    public final byte readByte() {
        byte[] bArr = this.bytes;
        int i10 = this.position;
        this.position = i10 + 1;
        return bArr[i10];
    }

    public final int readInt() {
        byte[] bArr = this.bytes;
        int i10 = this.position;
        int i11 = ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int i12 = bArr[i10 + 3] & 255;
        this.position = i10 + 4;
        Unit unit = Unit.f31232a;
        return i12 | i11;
    }

    public final long readLong() {
        byte[] bArr = this.bytes;
        int i10 = this.position;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        long j11 = 255 & ((long) bArr[i10 + 7]);
        this.position = i10 + 8;
        Unit unit = Unit.f31232a;
        return j10 | j11;
    }

    public final String readNullTerminatedUtf8String(int fieldSize) {
        int i10;
        byte[] bArr;
        int i11 = 0;
        while (true) {
            i10 = this.position;
            int i12 = i10 + i11;
            bArr = this.bytes;
            if (i12 >= bArr.length || bArr[i10 + i11] == 0 || i11 >= fieldSize) {
                break;
            }
            i11++;
        }
        String strM8992t = StringsJVM.m8992t(bArr, i10, i11 + i10, false, 4, null);
        this.position += fieldSize;
        return strM8992t;
    }

    /* JADX INFO: renamed from: readUnsignedByte-w2LRezQ, reason: not valid java name */
    public final byte m41035readUnsignedBytew2LRezQ() {
        return UByte.m27682d(readByte());
    }

    public final String readUtf8String(int exactLength) {
        byte[] bArr = this.bytes;
        int i10 = this.position;
        String strM8992t = StringsJVM.m8992t(bArr, i10, i10 + exactLength, false, 4, null);
        this.position += exactLength;
        return strM8992t;
    }

    public final void skip(int length) {
        this.position += length;
    }

    public /* synthetic */ BinaryDataReader(byte[] bArr, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i11 & 2) != 0 ? 0 : i10);
    }
}
