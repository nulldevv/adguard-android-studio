package p259Z8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.Arrays;
import p139N8.StringsJVM;
import p270a9.ByteString2;
import p334f7._ArraysJvm;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.e, reason: use source file name */
/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0016\u0018\u0000 \u00122\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001@B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0087\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010#J3\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u001f2\b\u0010\u001d\u001a\u0004\u0018\u00010+H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\u0013J\u0018\u0010/\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0015R\"\u0010.\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0013\"\u0004\b7\u00108R$\u0010=\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00109\u001a\u0004\b:\u0010\t\"\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b>\u0010\u0013¨\u0006A"}, m34209d2 = {"LZ8/e;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "w", "()Ljava/lang/String;", "m", "", "pos", "", "o", "(I)B", "index", "f", "k", "()I", "n", "()[B", "LZ8/b;", "buffer", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "Le7/E;", "x", "(LZ8/b;II)V", "other", "otherOffset", "", "p", "(ILZ8/e;II)Z", "q", "(I[BII)Z", TypedValues.Attributes.S_TARGET, "targetOffset", DateTokenConverter.CONVERTER_KEY, "(I[BII)V", "prefix", "v", "(LZ8/e;)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "c", "(LZ8/e;)I", "toString", "e", "[B", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "r", "(I)V", "Ljava/lang/String;", "l", "t", "(Ljava/lang/String;)V", "utf8", "u", "size", "a", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ByteString implements Serializable, Comparable<ByteString> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final ByteString f12757l = new ByteString(new byte[0]);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final byte[] data;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public transient int hashCode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public transient String utf8;

    /* JADX INFO: renamed from: Z8.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ByteString.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LZ8/e$a;", "", "<init>", "()V", "", "LZ8/e;", "a", "(Ljava/lang/String;)LZ8/e;", "EMPTY", "LZ8/e;", "", "serialVersionUID", "J", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final ByteString m14183a(String str) {
            Intrinsics3.m34267g(str, "<this>");
            ByteString byteString = new ByteString(C2722v.m14224a(str));
            byteString.m14178t(str);
            return byteString;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ByteString(byte[] data) {
        Intrinsics3.m34267g(data, "data");
        this.data = data;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: e */
    public static final ByteString m14164e(String str) {
        return INSTANCE.m14183a(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(p259Z8.ByteString r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            p568kotlin.jvm.internal.Intrinsics3.m34267g(r10, r0)
            int r0 = r9.m14179u()
            int r1 = r10.m14179u()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.m14167f(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.m14167f(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p259Z8.ByteString.compareTo(Z8.e):int");
    }

    /* JADX INFO: renamed from: d */
    public void mo14166d(int offset, byte[] target, int targetOffset, int byteCount) {
        Intrinsics3.m34267g(target, "target");
        _ArraysJvm.m28431g(getData(), target, targetOffset, offset, byteCount + offset);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof ByteString) {
            ByteString byteString = (ByteString) other;
            if (byteString.m14179u() == getData().length && byteString.mo14176q(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final byte m14167f(int index) {
        return mo14174o(index);
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        m14177r(iHashCode);
        return iHashCode;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    /* JADX INFO: renamed from: k */
    public int mo14170k() {
        return getData().length;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    /* JADX INFO: renamed from: m */
    public String mo14172m() {
        char[] cArr = new char[getData().length * 2];
        int i10 = 0;
        for (byte b10 : getData()) {
            int i11 = i10 + 1;
            cArr[i10] = ByteString2.m14556d()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = ByteString2.m14556d()[b10 & 15];
        }
        return StringsJVM.m8989q(cArr);
    }

    /* JADX INFO: renamed from: n */
    public byte[] mo14173n() {
        return getData();
    }

    /* JADX INFO: renamed from: o */
    public byte mo14174o(int pos) {
        return getData()[pos];
    }

    /* JADX INFO: renamed from: p */
    public boolean mo14175p(int offset, ByteString other, int otherOffset, int byteCount) {
        Intrinsics3.m34267g(other, "other");
        return other.mo14176q(otherOffset, getData(), offset, byteCount);
    }

    /* JADX INFO: renamed from: q */
    public boolean mo14176q(int offset, byte[] other, int otherOffset, int byteCount) {
        Intrinsics3.m34267g(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && Util2.m14100a(getData(), offset, other, otherOffset, byteCount);
    }

    /* JADX INFO: renamed from: r */
    public final void m14177r(int i10) {
        this.hashCode = i10;
    }

    /* JADX INFO: renamed from: t */
    public final void m14178t(String str) {
        this.utf8 = str;
    }

    public String toString() {
        String str;
        if (getData().length == 0) {
            str = "[size=0]";
        } else {
            int iM14554b = ByteString2.m14554b(getData(), 64);
            if (iM14554b != -1) {
                String strM14181w = m14181w();
                String strSubstring = strM14181w.substring(0, iM14554b);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                String strM8982E = StringsJVM.m8982E(StringsJVM.m8982E(StringsJVM.m8982E(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
                if (iM14554b >= strM14181w.length()) {
                    return "[text=" + strM8982E + ']';
                }
                return "[size=" + getData().length + " text=" + strM8982E + "…]";
            }
            if (getData().length > 64) {
                StringBuilder sb = new StringBuilder();
                sb.append("[size=");
                sb.append(getData().length);
                sb.append(" hex=");
                int iM14102c = Util2.m14102c(this, 64);
                if (iM14102c <= getData().length) {
                    if (iM14102c < 0) {
                        throw new IllegalArgumentException("endIndex < beginIndex".toString());
                    }
                    sb.append((iM14102c == getData().length ? this : new ByteString(_ArraysJvm.m28435k(getData(), 0, iM14102c))).mo14172m());
                    sb.append("…]");
                    return sb.toString();
                }
                throw new IllegalArgumentException(("endIndex > length(" + getData().length + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
            }
            str = "[hex=" + mo14172m() + ']';
        }
        return str;
    }

    /* JADX INFO: renamed from: u */
    public final int m14179u() {
        return mo14170k();
    }

    /* JADX INFO: renamed from: v */
    public final boolean m14180v(ByteString prefix) {
        Intrinsics3.m34267g(prefix, "prefix");
        return mo14175p(0, prefix, 0, prefix.m14179u());
    }

    /* JADX INFO: renamed from: w */
    public String m14181w() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String strM14225b = C2722v.m14225b(mo14173n());
        m14178t(strM14225b);
        return strM14225b;
    }

    /* JADX INFO: renamed from: x */
    public void mo14182x(Buffer buffer, int offset, int byteCount) {
        Intrinsics3.m34267g(buffer, "buffer");
        ByteString2.m14555c(this, buffer, offset, byteCount);
    }
}
