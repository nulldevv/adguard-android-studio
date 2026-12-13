package p328h8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.Arrays;
import p007A6.JvmPlatformAnnotations;
import p197V7.StringsJVM;
import p338i8.ByteString3;
import p386n6._ArraysJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.e, reason: use source file name */
/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0016\u0018\u0000 \u00122\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001?B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0087\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010#J3\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u001f2\b\u0010\u001d\u001a\u0004\u0018\u00010+H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\u0013J\u0018\u0010/\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u00102\u001a\u0004\b3\u0010\u0015R\"\u0010.\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0013\"\u0004\b6\u00107R$\u0010<\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00108\u001a\u0004\b9\u0010\t\"\u0004\b:\u0010;R\u0011\u0010>\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b=\u0010\u0013¨\u0006@"}, m19802d2 = {"Lh8/e;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "w", "()Ljava/lang/String;", "m", "", "pos", "", "p", "(I)B", "index", "g", "k", "()I", "o", "()[B", "Lh8/b;", "buffer", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "Lm6/E;", "x", "(Lh8/b;II)V", "other", "otherOffset", "", "q", "(ILh8/e;II)Z", "r", "(I[BII)Z", TypedValues.Attributes.S_TARGET, "targetOffset", "e", "(I[BII)V", "prefix", "v", "(Lh8/e;)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", DateTokenConverter.CONVERTER_KEY, "(Lh8/e;)I", "toString", "[B", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "s", "(I)V", "Ljava/lang/String;", "l", "t", "(Ljava/lang/String;)V", "utf8", "u", "size", "a", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public class ByteString2 implements Serializable, Comparable<ByteString2> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final ByteString2 f13770l = new ByteString2(new byte[0]);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final byte[] data;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public transient int hashCode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public transient String utf8;

    /* JADX INFO: renamed from: h8.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ByteString.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lh8/e$a;", "", "<init>", "()V", "", "Lh8/e;", "a", "(Ljava/lang/String;)Lh8/e;", "EMPTY", "Lh8/e;", "", "serialVersionUID", "J", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final ByteString2 m15463a(String str) {
            Intrinsics.m19859f(str, "<this>");
            ByteString2 byteString2 = new ByteString2(C5571v.m15504a(str));
            byteString2.m15458t(str);
            return byteString2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ByteString2(byte[] data) {
        Intrinsics.m19859f(data, "data");
        this.data = data;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: f */
    public static final ByteString2 m15444f(String str) {
        return INSTANCE.m15463a(str);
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
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(p328h8.ByteString2 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            p522kotlin.jvm.internal.Intrinsics.m19859f(r10, r0)
            int r0 = r9.m15459u()
            int r1 = r10.m15459u()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.m15447g(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.m15447g(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: p328h8.ByteString2.compareTo(h8.e):int");
    }

    /* JADX INFO: renamed from: e */
    public void mo15446e(int offset, byte[] target, int targetOffset, int byteCount) {
        Intrinsics.m19859f(target, "target");
        _ArraysJvm.m22137g(getData(), target, targetOffset, offset, byteCount + offset);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof ByteString2) {
            ByteString2 byteString2 = (ByteString2) other;
            if (byteString2.m15459u() == getData().length && byteString2.mo15456r(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final byte m15447g(int index) {
        return mo15454p(index);
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        m15457s(iHashCode);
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
    public int mo15450k() {
        return getData().length;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    /* JADX INFO: renamed from: m */
    public String mo15452m() {
        char[] cArr = new char[getData().length * 2];
        int i9 = 0;
        for (byte b9 : getData()) {
            int i10 = i9 + 1;
            cArr[i9] = ByteString3.m15791d()[(b9 >> 4) & 15];
            i9 += 2;
            cArr[i10] = ByteString3.m15791d()[b9 & 15];
        }
        return StringsJVM.m7135q(cArr);
    }

    /* JADX INFO: renamed from: o */
    public byte[] mo15453o() {
        return getData();
    }

    /* JADX INFO: renamed from: p */
    public byte mo15454p(int pos) {
        return getData()[pos];
    }

    /* JADX INFO: renamed from: q */
    public boolean mo15455q(int offset, ByteString2 other, int otherOffset, int byteCount) {
        Intrinsics.m19859f(other, "other");
        return other.mo15456r(otherOffset, getData(), offset, byteCount);
    }

    /* JADX INFO: renamed from: r */
    public boolean mo15456r(int offset, byte[] other, int otherOffset, int byteCount) {
        Intrinsics.m19859f(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && Util4.m15380a(getData(), offset, other, otherOffset, byteCount);
    }

    /* JADX INFO: renamed from: s */
    public final void m15457s(int i9) {
        this.hashCode = i9;
    }

    /* JADX INFO: renamed from: t */
    public final void m15458t(String str) {
        this.utf8 = str;
    }

    public String toString() {
        String str;
        if (getData().length == 0) {
            str = "[size=0]";
        } else {
            int iM15789b = ByteString3.m15789b(getData(), 64);
            if (iM15789b != -1) {
                String strM15461w = m15461w();
                String strSubstring = strM15461w.substring(0, iM15789b);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                String strM7128E = StringsJVM.m7128E(StringsJVM.m7128E(StringsJVM.m7128E(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
                if (iM15789b >= strM15461w.length()) {
                    return "[text=" + strM7128E + ']';
                }
                return "[size=" + getData().length + " text=" + strM7128E + "…]";
            }
            if (getData().length > 64) {
                StringBuilder sb = new StringBuilder();
                sb.append("[size=");
                sb.append(getData().length);
                sb.append(" hex=");
                int iM15382c = Util4.m15382c(this, 64);
                if (iM15382c <= getData().length) {
                    if (iM15382c < 0) {
                        throw new IllegalArgumentException("endIndex < beginIndex".toString());
                    }
                    sb.append((iM15382c == getData().length ? this : new ByteString2(_ArraysJvm.m22141k(getData(), 0, iM15382c))).mo15452m());
                    sb.append("…]");
                    return sb.toString();
                }
                throw new IllegalArgumentException(("endIndex > length(" + getData().length + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
            }
            str = "[hex=" + mo15452m() + ']';
        }
        return str;
    }

    /* JADX INFO: renamed from: u */
    public final int m15459u() {
        return mo15450k();
    }

    /* JADX INFO: renamed from: v */
    public final boolean m15460v(ByteString2 prefix) {
        Intrinsics.m19859f(prefix, "prefix");
        return mo15455q(0, prefix, 0, prefix.m15459u());
    }

    /* JADX INFO: renamed from: w */
    public String m15461w() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String strM15505b = C5571v.m15505b(mo15453o());
        m15458t(strM15505b);
        return strM15505b;
    }

    /* JADX INFO: renamed from: x */
    public void mo15462x(Buffer buffer, int offset, int byteCount) {
        Intrinsics.m19859f(buffer, "buffer");
        ByteString3.m15790c(this, buffer, offset, byteCount);
    }
}
