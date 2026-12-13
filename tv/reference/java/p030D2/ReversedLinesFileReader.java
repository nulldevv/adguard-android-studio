package p030D2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.util.List;
import p021C2.C0163c;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p386n6._ArraysJvm;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D2.c, reason: use source file name */
/* JADX INFO: compiled from: ReversedLinesFileReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010%\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0016\u0010&\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010#¨\u0006'"}, m19802d2 = {"LD2/c;", "LD2/b;", "LC2/c;", Action.FILE_ATTRIBUTE, "", "upperBound", "lowerBound", "bufferSize", "<init>", "(LC2/c;JJJ)V", "", "m", "()Ljava/lang/String;", "", "currentData", "n", "([B)Ljava/lang/String;", "o", "()[B", "bytes", "", "cursor", "l", "([BI)I", "Lm6/E;", "k", "()V", IntegerTokenConverter.CONVERTER_KEY, "J", "", "j", "Ljava/util/List;", "controlCharacters", "I", "byteDecrement", "[B", "leftOver", "avoidControlCharactersSplitBufferSize", "currentLastBytePosition", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ReversedLinesFileReader extends FileChunkReaderWithBounds {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final long bufferSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final List<byte[]> controlCharacters;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int byteDecrement;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public byte[] leftOver;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int avoidControlCharactersSplitBufferSize;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int currentLastBytePosition;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public byte[] currentData;

    public /* synthetic */ ReversedLinesFileReader(C0163c c0163c, long j9, long j10, long j11, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0163c, (i9 & 2) != 0 ? 0L : j9, (i9 & 4) != 0 ? c0163c.m604b() : j10, j11);
    }

    /* JADX INFO: renamed from: k */
    public final void m766k() {
        int i9 = this.currentLastBytePosition + 1;
        if (i9 > 0) {
            byte[] bArr = this.currentData;
            this.leftOver = bArr != null ? _ArraysJvm.m22141k(bArr, 0, i9) : null;
        }
        this.currentLastBytePosition = -1;
    }

    /* JADX INFO: renamed from: l */
    public final int m767l(byte[] bytes, int cursor) {
        for (byte[] bArr : this.controlCharacters) {
            int length = bArr.length;
            boolean z9 = true;
            for (int i9 = 0; i9 < length; i9++) {
                byte b9 = bArr[i9];
                int length2 = (cursor + i9) - (bArr.length - 1);
                z9 = length2 >= 0 && bytes[length2] == b9 && z9;
            }
            if (z9) {
                return bArr.length;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public final String m768m() throws IOException {
        byte[] bArr = this.currentData;
        if (bArr == null) {
            return null;
        }
        String strM769n = m769n(bArr);
        while (strM769n == null && !m761f()) {
            byte[] bArrM770o = m770o();
            this.currentData = bArrM770o;
            if (bArrM770o == null) {
                break;
            }
            strM769n = m769n(bArrM770o);
        }
        return strM769n;
    }

    /* JADX INFO: renamed from: n */
    public final String m769n(byte[] currentData) {
        String strM7136r;
        byte[] bArr;
        int i9 = this.currentLastBytePosition;
        while (true) {
            if (i9 > -1) {
                if (m761f() || i9 >= this.avoidControlCharactersSplitBufferSize) {
                    int iM767l = m767l(currentData, i9);
                    if (iM767l > 0) {
                        int i10 = i9 + 1;
                        byte[] bArrM22141k = _ArraysJvm.m22141k(currentData, i10, (this.currentLastBytePosition - i10) + 1 + i10);
                        this.currentLastBytePosition = i9 - iM767l;
                        strM7136r = StringsJVM.m7136r(bArrM22141k);
                        break;
                    }
                    i9 -= this.byteDecrement;
                    if (i9 < 0) {
                        m766k();
                    }
                } else {
                    m766k();
                }
            }
            strM7136r = null;
            break;
        }
        if (m761f() && (bArr = this.leftOver) != null) {
            strM7136r = bArr != null ? StringsJVM.m7136r(bArr) : null;
            this.leftOver = null;
        }
        return strM7136r;
    }

    /* JADX INFO: renamed from: o */
    public final byte[] m770o() throws IOException {
        byte[] bArrM762g = m762g(this.bufferSize);
        if (bArrM762g == null) {
            this.currentLastBytePosition = -1;
            return null;
        }
        byte[] bArr = this.leftOver;
        if (bArr == null) {
            this.currentLastBytePosition = bArrM762g.length - 1;
            return bArrM762g;
        }
        byte[] bArrM22146p = _ArraysJvm.m22146p(bArrM762g, bArr);
        this.currentLastBytePosition = bArrM22146p.length - 1;
        this.leftOver = null;
        return bArrM22146p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReversedLinesFileReader(C0163c file, long j9, long j10, long j11) {
        super(j9, j10, file);
        Intrinsics.m19859f(file, "file");
        this.bufferSize = j11;
        List<byte[]> listM22328p = Collections5.m22328p(StringsJVM.m7139u("\r\n"), StringsJVM.m7139u("\n"), StringsJVM.m7139u("\r"));
        this.controlCharacters = listM22328p;
        this.byteDecrement = 1;
        this.avoidControlCharactersSplitBufferSize = ((byte[]) _Collections.m21923m0(listM22328p)).length;
        this.currentLastBytePosition = -1;
        this.currentData = m770o();
    }
}
