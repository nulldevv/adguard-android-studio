package p004A3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.util.List;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p334f7._ArraysJvm;
import p334f7._Collections;
import p548z3.C10758c;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A3.c, reason: use source file name */
/* JADX INFO: compiled from: ReversedLinesFileReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010%\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0016\u0010&\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010#¨\u0006'"}, m34209d2 = {"LA3/c;", "LA3/b;", "Lz3/c;", Action.FILE_ATTRIBUTE, "", "upperBound", "lowerBound", "bufferSize", "<init>", "(Lz3/c;JJJ)V", "", "m", "()Ljava/lang/String;", "", "currentData", "n", "([B)Ljava/lang/String;", "o", "()[B", "bytes", "", "cursor", "l", "([BI)I", "Le7/E;", "k", "()V", IntegerTokenConverter.CONVERTER_KEY, "J", "", "j", "Ljava/util/List;", "controlCharacters", "I", "byteDecrement", "[B", "leftOver", "avoidControlCharactersSplitBufferSize", "currentLastBytePosition", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    public /* synthetic */ ReversedLinesFileReader(C10758c c10758c, long j10, long j11, long j12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c10758c, (i10 & 2) != 0 ? 0L : j10, (i10 & 4) != 0 ? c10758c.m40720b() : j11, j12);
    }

    /* JADX INFO: renamed from: k */
    public final void m118k() {
        int i10 = this.currentLastBytePosition + 1;
        if (i10 > 0) {
            byte[] bArr = this.currentData;
            this.leftOver = bArr != null ? _ArraysJvm.m28435k(bArr, 0, i10) : null;
        }
        this.currentLastBytePosition = -1;
    }

    /* JADX INFO: renamed from: l */
    public final int m119l(byte[] bytes, int cursor) {
        for (byte[] bArr : this.controlCharacters) {
            int length = bArr.length;
            boolean z9 = true;
            for (int i10 = 0; i10 < length; i10++) {
                byte b10 = bArr[i10];
                int length2 = (cursor + i10) - (bArr.length - 1);
                z9 = length2 >= 0 && bytes[length2] == b10 && z9;
            }
            if (z9) {
                return bArr.length;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public final String m120m() throws IOException {
        byte[] bArr = this.currentData;
        if (bArr == null) {
            return null;
        }
        String strM121n = m121n(bArr);
        while (strM121n == null && !m113f()) {
            byte[] bArrM122o = m122o();
            this.currentData = bArrM122o;
            if (bArrM122o == null) {
                break;
            }
            strM121n = m121n(bArrM122o);
        }
        return strM121n;
    }

    /* JADX INFO: renamed from: n */
    public final String m121n(byte[] currentData) {
        String strM8990r;
        byte[] bArr;
        int i10 = this.currentLastBytePosition;
        while (true) {
            if (i10 > -1) {
                if (m113f() || i10 >= this.avoidControlCharactersSplitBufferSize) {
                    int iM119l = m119l(currentData, i10);
                    if (iM119l > 0) {
                        int i11 = i10 + 1;
                        byte[] bArrM28435k = _ArraysJvm.m28435k(currentData, i11, (this.currentLastBytePosition - i11) + 1 + i11);
                        this.currentLastBytePosition = i10 - iM119l;
                        strM8990r = StringsJVM.m8990r(bArrM28435k);
                        break;
                    }
                    i10 -= this.byteDecrement;
                    if (i10 < 0) {
                        m118k();
                    }
                } else {
                    m118k();
                }
            }
            strM8990r = null;
            break;
        }
        if (m113f() && (bArr = this.leftOver) != null) {
            strM8990r = bArr != null ? StringsJVM.m8990r(bArr) : null;
            this.leftOver = null;
        }
        return strM8990r;
    }

    /* JADX INFO: renamed from: o */
    public final byte[] m122o() throws IOException {
        byte[] bArrM114g = m114g(this.bufferSize);
        if (bArrM114g == null) {
            this.currentLastBytePosition = -1;
            return null;
        }
        byte[] bArr = this.leftOver;
        if (bArr == null) {
            this.currentLastBytePosition = bArrM114g.length - 1;
            return bArrM114g;
        }
        byte[] bArrM28440p = _ArraysJvm.m28440p(bArrM114g, bArr);
        this.currentLastBytePosition = bArrM28440p.length - 1;
        this.leftOver = null;
        return bArrM28440p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReversedLinesFileReader(C10758c file, long j10, long j11, long j12) {
        super(j10, j11, file);
        Intrinsics3.m34267g(file, "file");
        this.bufferSize = j12;
        List<byte[]> listM28627p = Collections4.m28627p(StringsJVM.m8993u("\r\n"), StringsJVM.m8993u("\n"), StringsJVM.m8993u("\r"));
        this.controlCharacters = listM28627p;
        this.byteDecrement = 1;
        this.avoidControlCharactersSplitBufferSize = ((byte[]) _Collections.m28214l0(listM28627p)).length;
        this.currentLastBytePosition = -1;
        this.currentData = m122o();
    }
}
