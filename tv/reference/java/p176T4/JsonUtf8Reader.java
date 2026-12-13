package p176T4;

import androidx.annotation.Nullable;
import ch.qos.logback.core.joran.action.ActionConst;
import java.io.EOFException;
import p328h8.Buffer;
import p328h8.BufferedSource;
import p328h8.ByteString2;

/* JADX INFO: renamed from: T4.e, reason: use source file name */
/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonUtf8Reader extends JsonReader {

    /* JADX INFO: renamed from: u */
    public static final ByteString2 f5499u = ByteString2.m15444f("'\\");

    /* JADX INFO: renamed from: v */
    public static final ByteString2 f5500v = ByteString2.m15444f("\"\\");

    /* JADX INFO: renamed from: w */
    public static final ByteString2 f5501w = ByteString2.m15444f("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: x */
    public static final ByteString2 f5502x = ByteString2.m15444f("\n\r");

    /* JADX INFO: renamed from: y */
    public static final ByteString2 f5503y = ByteString2.m15444f("*/");

    /* JADX INFO: renamed from: o */
    public final BufferedSource f5504o;

    /* JADX INFO: renamed from: p */
    public final Buffer f5505p;

    /* JADX INFO: renamed from: q */
    public int f5506q = 0;

    /* JADX INFO: renamed from: r */
    public long f5507r;

    /* JADX INFO: renamed from: s */
    public int f5508s;

    /* JADX INFO: renamed from: t */
    @Nullable
    public String f5509t;

    public JsonUtf8Reader(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f5504o = bufferedSource;
        this.f5505p = bufferedSource.mo15434r();
        m6351N(6);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m6368A0(int i9) throws JsonEncodingException {
        if (i9 == 9 || i9 == 10 || i9 == 12 || i9 == 13 || i9 == 32) {
            return false;
        }
        if (i9 != 35) {
            if (i9 == 44) {
                return false;
            }
            if (i9 != 47 && i9 != 61) {
                if (i9 == 123 || i9 == 125 || i9 == 58) {
                    return false;
                }
                if (i9 != 59) {
                    switch (i9) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m6379o0();
        return false;
    }

    /* JADX INFO: renamed from: D0 */
    public final int m6369D0(boolean z9) throws JsonEncodingException, EOFException {
        byte bM15399J;
        while (true) {
            int i9 = 0;
            while (true) {
                int i10 = i9 + 1;
                if (!this.f5504o.mo15427k(i10)) {
                    if (z9) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM15399J = this.f5505p.m15399J(i9);
                if (bM15399J == 10 || bM15399J == 32 || bM15399J == 13 || bM15399J == 9) {
                    i9 = i10;
                }
            }
            this.f5505p.skip(i9);
            if (bM15399J == 47) {
                if (!this.f5504o.mo15427k(2L)) {
                    return bM15399J;
                }
                m6379o0();
                byte bM15399J2 = this.f5505p.m15399J(1L);
                if (bM15399J2 == 42) {
                    this.f5505p.readByte();
                    this.f5505p.readByte();
                    if (!m6376Q0()) {
                        throw m6357g0("Unterminated comment");
                    }
                } else {
                    if (bM15399J2 != 47) {
                        return bM15399J;
                    }
                    this.f5505p.readByte();
                    this.f5505p.readByte();
                    m6377R0();
                }
            } else {
                if (bM15399J != 35) {
                    return bM15399J;
                }
                m6379o0();
                m6377R0();
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final String m6370H0(ByteString2 byteString2) throws JsonEncodingException {
        StringBuilder sb = null;
        while (true) {
            long jMo15395H = this.f5504o.mo15395H(byteString2);
            if (jMo15395H == -1) {
                throw m6357g0("Unterminated string");
            }
            if (this.f5505p.m15399J(jMo15395H) != 92) {
                if (sb == null) {
                    String strMo15432p = this.f5505p.mo15432p(jMo15395H);
                    this.f5505p.readByte();
                    return strMo15432p;
                }
                sb.append(this.f5505p.mo15432p(jMo15395H));
                this.f5505p.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f5505p.mo15432p(jMo15395H));
            this.f5505p.readByte();
            sb.append(m6374O0());
        }
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: J */
    public JsonReader.b mo6350J() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        switch (iM6380s0) {
            case 1:
                return JsonReader.b.BEGIN_OBJECT;
            case 2:
                return JsonReader.b.END_OBJECT;
            case 3:
                return JsonReader.b.BEGIN_ARRAY;
            case 4:
                return JsonReader.b.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.b.BOOLEAN;
            case 7:
                return JsonReader.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.b.NAME;
            case 16:
            case 17:
                return JsonReader.b.NUMBER;
            case 18:
                return JsonReader.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final String m6371L0() {
        long jMo15395H = this.f5504o.mo15395H(f5501w);
        return jMo15395H != -1 ? this.f5505p.mo15432p(jMo15395H) : this.f5505p.m15405O0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: M0 */
    public final int m6372M0() {
        String str;
        String str2;
        int i9;
        byte bM15399J = this.f5505p.m15399J(0L);
        if (bM15399J == 116 || bM15399J == 84) {
            str = "true";
            str2 = "TRUE";
            i9 = 5;
        } else if (bM15399J == 102 || bM15399J == 70) {
            str = "false";
            str2 = "FALSE";
            i9 = 6;
        } else {
            if (bM15399J != 110 && bM15399J != 78) {
                return 0;
            }
            str = "null";
            str2 = ActionConst.NULL;
            i9 = 7;
        }
        int length = str.length();
        int i10 = 1;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (!this.f5504o.mo15427k(i11)) {
                return 0;
            }
            byte bM15399J2 = this.f5505p.m15399J(i10);
            if (bM15399J2 != str.charAt(i10) && bM15399J2 != str2.charAt(i10)) {
                return 0;
            }
            i10 = i11;
        }
        if (this.f5504o.mo15427k(length + 1) && m6368A0(this.f5505p.m15399J(length))) {
            return 0;
        }
        this.f5505p.skip(length);
        this.f5506q = i9;
        return i9;
    }

    /* JADX INFO: renamed from: N0 */
    public final int m6373N0() {
        char c9;
        boolean z9 = true;
        long j9 = 0;
        int i9 = 0;
        char c10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        while (true) {
            int i10 = i9 + 1;
            if (!this.f5504o.mo15427k(i10)) {
                break;
            }
            byte bM15399J = this.f5505p.m15399J(i9);
            if (bM15399J != 43) {
                if (bM15399J == 69 || bM15399J == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bM15399J == 45) {
                    c9 = 6;
                    if (c10 == 0) {
                        c10 = 1;
                        z10 = true;
                    } else if (c10 != 5) {
                        return 0;
                    }
                } else if (bM15399J != 46) {
                    if (bM15399J < 48 || bM15399J > 57) {
                        if (!m6368A0(bM15399J)) {
                            break;
                        }
                        return 0;
                    }
                    if (c10 == z9 || c10 == 0) {
                        j9 = -(bM15399J - 48);
                        c10 = 2;
                    } else if (c10 == 2) {
                        if (j9 == 0) {
                            return 0;
                        }
                        long j10 = (10 * j9) - ((long) (bM15399J - 48));
                        z11 &= j9 > -922337203685477580L || (j9 == -922337203685477580L && j10 < j9);
                        j9 = j10;
                    } else if (c10 == 3) {
                        c10 = 4;
                    } else if (c10 == 5 || c10 == 6) {
                        c10 = 7;
                    }
                } else {
                    if (c10 != 2) {
                        return 0;
                    }
                    c10 = 3;
                }
                i9 = i10;
                z9 = true;
            } else {
                c9 = 6;
                if (c10 != 5) {
                    return 0;
                }
            }
            c10 = c9;
            i9 = i10;
            z9 = true;
        }
        if (c10 == 2 && z11 && ((j9 != Long.MIN_VALUE || z10) && (j9 != 0 || !z10))) {
            if (!z10) {
                j9 = -j9;
            }
            this.f5507r = j9;
            this.f5505p.skip(i9);
            this.f5506q = 16;
            return 16;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return 0;
        }
        this.f5508s = i9;
        this.f5506q = 17;
        return 17;
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: O */
    public double mo6352O() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 16) {
            this.f5506q = 0;
            int[] iArr = this.f5494k;
            int i9 = this.f5491e - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f5507r;
        }
        if (iM6380s0 == 17) {
            this.f5509t = this.f5505p.mo15432p(this.f5508s);
        } else if (iM6380s0 == 9) {
            this.f5509t = m6370H0(f5500v);
        } else if (iM6380s0 == 8) {
            this.f5509t = m6370H0(f5499u);
        } else if (iM6380s0 == 10) {
            this.f5509t = m6371L0();
        } else if (iM6380s0 != 11) {
            throw new JsonDataException("Expected a double but was " + mo6350J() + " at path " + getPath());
        }
        this.f5506q = 11;
        try {
            double d9 = Double.parseDouble(this.f5509t);
            if (this.f5495l || !(Double.isNaN(d9) || Double.isInfinite(d9))) {
                this.f5509t = null;
                this.f5506q = 0;
                int[] iArr2 = this.f5494k;
                int i10 = this.f5491e - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return d9;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d9 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f5509t + " at path " + getPath());
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final char m6374O0() throws JsonEncodingException, EOFException {
        int i9;
        if (!this.f5504o.mo15427k(1L)) {
            throw m6357g0("Unterminated escape sequence");
        }
        byte b9 = this.f5505p.readByte();
        if (b9 == 10 || b9 == 34 || b9 == 39 || b9 == 47 || b9 == 92) {
            return (char) b9;
        }
        if (b9 == 98) {
            return '\b';
        }
        if (b9 == 102) {
            return '\f';
        }
        if (b9 == 110) {
            return '\n';
        }
        if (b9 == 114) {
            return '\r';
        }
        if (b9 == 116) {
            return '\t';
        }
        if (b9 != 117) {
            if (this.f5495l) {
                return (char) b9;
            }
            throw m6357g0("Invalid escape sequence: \\" + ((char) b9));
        }
        if (!this.f5504o.mo15427k(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c9 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            byte bM15399J = this.f5505p.m15399J(i10);
            char c10 = (char) (c9 << 4);
            if (bM15399J >= 48 && bM15399J <= 57) {
                i9 = bM15399J - 48;
            } else if (bM15399J >= 97 && bM15399J <= 102) {
                i9 = bM15399J - 87;
            } else {
                if (bM15399J < 65 || bM15399J > 70) {
                    throw m6357g0("\\u" + this.f5505p.mo15432p(4L));
                }
                i9 = bM15399J - 55;
            }
            c9 = (char) (c10 + i9);
        }
        this.f5505p.skip(4L);
        return c9;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m6375P0(ByteString2 byteString2) throws JsonEncodingException, EOFException {
        while (true) {
            long jMo15395H = this.f5504o.mo15395H(byteString2);
            if (jMo15395H == -1) {
                throw m6357g0("Unterminated string");
            }
            if (this.f5505p.m15399J(jMo15395H) != 92) {
                this.f5505p.skip(jMo15395H + 1);
                return;
            } else {
                this.f5505p.skip(jMo15395H + 1);
                m6374O0();
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final boolean m6376Q0() {
        BufferedSource bufferedSource = this.f5504o;
        ByteString2 byteString2 = f5503y;
        long jMo15430n = bufferedSource.mo15430n(byteString2);
        boolean z9 = jMo15430n != -1;
        Buffer buffer = this.f5505p;
        buffer.skip(z9 ? jMo15430n + ((long) byteString2.m15459u()) : buffer.getSize());
        return z9;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m6377R0() {
        long jMo15395H = this.f5504o.mo15395H(f5502x);
        Buffer buffer = this.f5505p;
        buffer.skip(jMo15395H != -1 ? jMo15395H + 1 : buffer.getSize());
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: S */
    public int mo6353S(JsonReader.a aVar) throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 < 12 || iM6380s0 > 15) {
            return -1;
        }
        if (iM6380s0 == 15) {
            return m6381v0(this.f5509t, aVar);
        }
        int iMo15440x = this.f5504o.mo15440x(aVar.f5498b);
        if (iMo15440x != -1) {
            this.f5506q = 0;
            this.f5493j[this.f5491e - 1] = aVar.f5497a[iMo15440x];
            return iMo15440x;
        }
        String str = this.f5493j[this.f5491e - 1];
        String strMo6355Z = mo6355Z();
        int iM6381v0 = m6381v0(strMo6355Z, aVar);
        if (iM6381v0 == -1) {
            this.f5506q = 15;
            this.f5509t = strMo6355Z;
            this.f5493j[this.f5491e - 1] = str;
        }
        return iM6381v0;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m6378S0() {
        long jMo15395H = this.f5504o.mo15395H(f5501w);
        Buffer buffer = this.f5505p;
        if (jMo15395H == -1) {
            jMo15395H = buffer.getSize();
        }
        buffer.skip(jMo15395H);
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: T */
    public void mo6354T() throws JsonEncodingException, EOFException {
        if (this.f5496m) {
            throw new JsonDataException("Cannot skip unexpected " + mo6350J() + " at " + getPath());
        }
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 14) {
            m6378S0();
        } else if (iM6380s0 == 13) {
            m6375P0(f5500v);
        } else if (iM6380s0 == 12) {
            m6375P0(f5499u);
        } else if (iM6380s0 != 15) {
            throw new JsonDataException("Expected a name but was " + mo6350J() + " at path " + getPath());
        }
        this.f5506q = 0;
        this.f5493j[this.f5491e - 1] = "null";
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: Z */
    public String mo6355Z() throws JsonEncodingException, EOFException {
        String strM6370H0;
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 14) {
            strM6370H0 = m6371L0();
        } else if (iM6380s0 == 13) {
            strM6370H0 = m6370H0(f5500v);
        } else if (iM6380s0 == 12) {
            strM6370H0 = m6370H0(f5499u);
        } else {
            if (iM6380s0 != 15) {
                throw new JsonDataException("Expected a name but was " + mo6350J() + " at path " + getPath());
            }
            strM6370H0 = this.f5509t;
        }
        this.f5506q = 0;
        this.f5493j[this.f5491e - 1] = strM6370H0;
        return strM6370H0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5506q = 0;
        this.f5492i[0] = 8;
        this.f5491e = 1;
        this.f5505p.m15424f();
        this.f5504o.close();
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: e0 */
    public int mo6356e0() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 16) {
            long j9 = this.f5507r;
            int i9 = (int) j9;
            if (j9 == i9) {
                this.f5506q = 0;
                int[] iArr = this.f5494k;
                int i10 = this.f5491e - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new JsonDataException("Expected an int but was " + this.f5507r + " at path " + getPath());
        }
        if (iM6380s0 == 17) {
            this.f5509t = this.f5505p.mo15432p(this.f5508s);
        } else if (iM6380s0 == 9 || iM6380s0 == 8) {
            String strM6370H0 = iM6380s0 == 9 ? m6370H0(f5500v) : m6370H0(f5499u);
            this.f5509t = strM6370H0;
            try {
                int i11 = Integer.parseInt(strM6370H0);
                this.f5506q = 0;
                int[] iArr2 = this.f5494k;
                int i12 = this.f5491e - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        } else if (iM6380s0 != 11) {
            throw new JsonDataException("Expected an int but was " + mo6350J() + " at path " + getPath());
        }
        this.f5506q = 11;
        try {
            double d9 = Double.parseDouble(this.f5509t);
            int i13 = (int) d9;
            if (i13 == d9) {
                this.f5509t = null;
                this.f5506q = 0;
                int[] iArr3 = this.f5494k;
                int i14 = this.f5491e - 1;
                iArr3[i14] = iArr3[i14] + 1;
                return i13;
            }
            throw new JsonDataException("Expected an int but was " + this.f5509t + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f5509t + " at path " + getPath());
        }
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: i */
    public void mo6358i() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 3) {
            m6351N(1);
            this.f5494k[this.f5491e - 1] = 0;
            this.f5506q = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + mo6350J() + " at path " + getPath());
        }
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: j */
    public void mo6359j() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + mo6350J() + " at path " + getPath());
        }
        int i9 = this.f5491e;
        int i10 = i9 - 1;
        this.f5491e = i10;
        this.f5493j[i10] = null;
        int[] iArr = this.f5494k;
        int i11 = i9 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f5506q = 0;
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: l */
    public void mo6360l() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 1) {
            m6351N(3);
            this.f5506q = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + mo6350J() + " at path " + getPath());
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: m */
    public void mo6361m() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + mo6350J() + " at path " + getPath());
        }
        int i9 = this.f5491e;
        this.f5491e = i9 - 1;
        int[] iArr = this.f5494k;
        int i10 = i9 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f5506q = 0;
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: o */
    public boolean mo6362o() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        return (iM6380s0 == 2 || iM6380s0 == 4 || iM6380s0 == 18) ? false : true;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m6379o0() throws JsonEncodingException {
        if (!this.f5495l) {
            throw m6357g0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: q */
    public String mo6363q() throws JsonEncodingException, EOFException {
        String strMo15432p;
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 10) {
            strMo15432p = m6371L0();
        } else if (iM6380s0 == 9) {
            strMo15432p = m6370H0(f5500v);
        } else if (iM6380s0 == 8) {
            strMo15432p = m6370H0(f5499u);
        } else if (iM6380s0 == 11) {
            strMo15432p = this.f5509t;
            this.f5509t = null;
        } else if (iM6380s0 == 16) {
            strMo15432p = Long.toString(this.f5507r);
        } else {
            if (iM6380s0 != 17) {
                throw new JsonDataException("Expected a string but was " + mo6350J() + " at path " + getPath());
            }
            strMo15432p = this.f5505p.mo15432p(this.f5508s);
        }
        this.f5506q = 0;
        int[] iArr = this.f5494k;
        int i9 = this.f5491e - 1;
        iArr[i9] = iArr[i9] + 1;
        return strMo15432p;
    }

    /* JADX INFO: renamed from: s0 */
    public final int m6380s0() throws JsonEncodingException, EOFException {
        int[] iArr = this.f5492i;
        int i9 = this.f5491e;
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            iArr[i9 - 1] = 2;
        } else if (i10 == 2) {
            int iM6369D0 = m6369D0(true);
            this.f5505p.readByte();
            if (iM6369D0 != 44) {
                if (iM6369D0 != 59) {
                    if (iM6369D0 != 93) {
                        throw m6357g0("Unterminated array");
                    }
                    this.f5506q = 4;
                    return 4;
                }
                m6379o0();
            }
        } else {
            if (i10 == 3 || i10 == 5) {
                iArr[i9 - 1] = 4;
                if (i10 == 5) {
                    int iM6369D1 = m6369D0(true);
                    this.f5505p.readByte();
                    if (iM6369D1 != 44) {
                        if (iM6369D1 != 59) {
                            if (iM6369D1 != 125) {
                                throw m6357g0("Unterminated object");
                            }
                            this.f5506q = 2;
                            return 2;
                        }
                        m6379o0();
                    }
                }
                int iM6369D2 = m6369D0(true);
                if (iM6369D2 == 34) {
                    this.f5505p.readByte();
                    this.f5506q = 13;
                    return 13;
                }
                if (iM6369D2 == 39) {
                    this.f5505p.readByte();
                    m6379o0();
                    this.f5506q = 12;
                    return 12;
                }
                if (iM6369D2 != 125) {
                    m6379o0();
                    if (!m6368A0((char) iM6369D2)) {
                        throw m6357g0("Expected name");
                    }
                    this.f5506q = 14;
                    return 14;
                }
                if (i10 == 5) {
                    throw m6357g0("Expected name");
                }
                this.f5505p.readByte();
                this.f5506q = 2;
                return 2;
            }
            if (i10 == 4) {
                iArr[i9 - 1] = 5;
                int iM6369D3 = m6369D0(true);
                this.f5505p.readByte();
                if (iM6369D3 != 58) {
                    if (iM6369D3 != 61) {
                        throw m6357g0("Expected ':'");
                    }
                    m6379o0();
                    if (this.f5504o.mo15427k(1L) && this.f5505p.m15399J(0L) == 62) {
                        this.f5505p.readByte();
                    }
                }
            } else if (i10 == 6) {
                iArr[i9 - 1] = 7;
            } else if (i10 == 7) {
                if (m6369D0(false) == -1) {
                    this.f5506q = 18;
                    return 18;
                }
                m6379o0();
            } else if (i10 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM6369D4 = m6369D0(true);
        if (iM6369D4 == 34) {
            this.f5505p.readByte();
            this.f5506q = 9;
            return 9;
        }
        if (iM6369D4 == 39) {
            m6379o0();
            this.f5505p.readByte();
            this.f5506q = 8;
            return 8;
        }
        if (iM6369D4 != 44 && iM6369D4 != 59) {
            if (iM6369D4 == 91) {
                this.f5505p.readByte();
                this.f5506q = 3;
                return 3;
            }
            if (iM6369D4 != 93) {
                if (iM6369D4 == 123) {
                    this.f5505p.readByte();
                    this.f5506q = 1;
                    return 1;
                }
                int iM6372M0 = m6372M0();
                if (iM6372M0 != 0) {
                    return iM6372M0;
                }
                int iM6373N0 = m6373N0();
                if (iM6373N0 != 0) {
                    return iM6373N0;
                }
                if (!m6368A0(this.f5505p.m15399J(0L))) {
                    throw m6357g0("Expected value");
                }
                m6379o0();
                this.f5506q = 10;
                return 10;
            }
            if (i10 == 1) {
                this.f5505p.readByte();
                this.f5506q = 4;
                return 4;
            }
        }
        if (i10 != 1 && i10 != 2) {
            throw m6357g0("Unexpected value");
        }
        m6379o0();
        this.f5506q = 7;
        return 7;
    }

    public String toString() {
        return "JsonReader(" + this.f5504o + ")";
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: u */
    public boolean mo6364u() throws JsonEncodingException, EOFException {
        int iM6380s0 = this.f5506q;
        if (iM6380s0 == 0) {
            iM6380s0 = m6380s0();
        }
        if (iM6380s0 == 5) {
            this.f5506q = 0;
            int[] iArr = this.f5494k;
            int i9 = this.f5491e - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        }
        if (iM6380s0 == 6) {
            this.f5506q = 0;
            int[] iArr2 = this.f5494k;
            int i10 = this.f5491e - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + mo6350J() + " at path " + getPath());
    }

    /* JADX INFO: renamed from: v0 */
    public final int m6381v0(String str, JsonReader.a aVar) {
        int length = aVar.f5497a.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (str.equals(aVar.f5497a[i9])) {
                this.f5506q = 0;
                this.f5493j[this.f5491e - 1] = str;
                return i9;
            }
        }
        return -1;
    }

    @Override // p176T4.JsonReader
    /* JADX INFO: renamed from: w */
    public void mo6365w() throws JsonEncodingException, EOFException {
        if (this.f5496m) {
            throw new JsonDataException("Cannot skip unexpected " + mo6350J() + " at " + getPath());
        }
        int i9 = 0;
        do {
            int iM6380s0 = this.f5506q;
            if (iM6380s0 == 0) {
                iM6380s0 = m6380s0();
            }
            if (iM6380s0 == 3) {
                m6351N(1);
            } else {
                if (iM6380s0 == 1) {
                    m6351N(3);
                } else if (iM6380s0 == 4) {
                    i9--;
                    if (i9 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo6350J() + " at path " + getPath());
                    }
                    this.f5491e--;
                } else if (iM6380s0 == 2) {
                    i9--;
                    if (i9 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo6350J() + " at path " + getPath());
                    }
                    this.f5491e--;
                } else if (iM6380s0 == 14 || iM6380s0 == 10) {
                    m6378S0();
                } else if (iM6380s0 == 9 || iM6380s0 == 13) {
                    m6375P0(f5500v);
                } else if (iM6380s0 == 8 || iM6380s0 == 12) {
                    m6375P0(f5499u);
                } else if (iM6380s0 == 17) {
                    this.f5505p.skip(this.f5508s);
                } else if (iM6380s0 == 18) {
                    throw new JsonDataException("Expected a value but was " + mo6350J() + " at path " + getPath());
                }
                this.f5506q = 0;
            }
            i9++;
            this.f5506q = 0;
        } while (i9 != 0);
        int[] iArr = this.f5494k;
        int i10 = this.f5491e;
        int i11 = i10 - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f5493j[i10 - 1] = "null";
    }
}
