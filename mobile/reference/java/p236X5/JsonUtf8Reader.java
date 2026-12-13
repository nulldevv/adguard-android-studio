package p236X5;

import androidx.annotation.Nullable;
import ch.qos.logback.core.joran.action.ActionConst;
import java.io.EOFException;
import p259Z8.Buffer;
import p259Z8.BufferedSource;
import p259Z8.ByteString;

/* JADX INFO: renamed from: X5.e, reason: use source file name */
/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonUtf8Reader extends JsonReader {

    /* JADX INFO: renamed from: u */
    public static final ByteString f12208u = ByteString.m14164e("'\\");

    /* JADX INFO: renamed from: v */
    public static final ByteString f12209v = ByteString.m14164e("\"\\");

    /* JADX INFO: renamed from: w */
    public static final ByteString f12210w = ByteString.m14164e("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: x */
    public static final ByteString f12211x = ByteString.m14164e("\n\r");

    /* JADX INFO: renamed from: y */
    public static final ByteString f12212y = ByteString.m14164e("*/");

    /* JADX INFO: renamed from: o */
    public final BufferedSource f12213o;

    /* JADX INFO: renamed from: p */
    public final Buffer f12214p;

    /* JADX INFO: renamed from: q */
    public int f12215q = 0;

    /* JADX INFO: renamed from: r */
    public long f12216r;

    /* JADX INFO: renamed from: s */
    public int f12217s;

    /* JADX INFO: renamed from: t */
    @Nullable
    public String f12218t;

    public JsonUtf8Reader(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f12213o = bufferedSource;
        this.f12214p = bufferedSource.mo14155t();
        m13534N(6);
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m13551E0(int i10) throws JsonEncodingException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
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
        m13562p0();
        return false;
    }

    /* JADX INFO: renamed from: I0 */
    public final int m13552I0(boolean z9) throws JsonEncodingException, EOFException {
        byte bM14117K;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f12213o.mo14147l(i11)) {
                    if (z9) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM14117K = this.f12214p.m14117K(i10);
                if (bM14117K == 10 || bM14117K == 32 || bM14117K == 13 || bM14117K == 9) {
                    i10 = i11;
                }
            }
            this.f12214p.skip(i10);
            if (bM14117K == 47) {
                if (!this.f12213o.mo14147l(2L)) {
                    return bM14117K;
                }
                m13562p0();
                byte bM14117K2 = this.f12214p.m14117K(1L);
                if (bM14117K2 == 42) {
                    this.f12214p.readByte();
                    this.f12214p.readByte();
                    if (!m13559V0()) {
                        throw m13542l0("Unterminated comment");
                    }
                } else {
                    if (bM14117K2 != 47) {
                        return bM14117K;
                    }
                    this.f12214p.readByte();
                    this.f12214p.readByte();
                    m13560W0();
                }
            } else {
                if (bM14117K != 35) {
                    return bM14117K;
                }
                m13562p0();
                m13560W0();
            }
        }
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: K */
    public JsonReader.b mo13533K() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        switch (iM13563s0) {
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

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: O */
    public double mo13535O() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 16) {
            this.f12215q = 0;
            int[] iArr = this.f12203k;
            int i10 = this.f12200e - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f12216r;
        }
        if (iM13563s0 == 17) {
            this.f12218t = this.f12214p.mo14152r(this.f12217s);
        } else if (iM13563s0 == 9) {
            this.f12218t = m13553P0(f12209v);
        } else if (iM13563s0 == 8) {
            this.f12218t = m13553P0(f12208u);
        } else if (iM13563s0 == 10) {
            this.f12218t = m13554Q0();
        } else if (iM13563s0 != 11) {
            throw new JsonDataException("Expected a double but was " + mo13533K() + " at path " + getPath());
        }
        this.f12215q = 11;
        try {
            double d10 = Double.parseDouble(this.f12218t);
            if (this.f12204l || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f12218t = null;
                this.f12215q = 0;
                int[] iArr2 = this.f12203k;
                int i11 = this.f12200e - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f12218t + " at path " + getPath());
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final String m13553P0(ByteString byteString) throws JsonEncodingException {
        StringBuilder sb = null;
        while (true) {
            long jMo14128W = this.f12213o.mo14128W(byteString);
            if (jMo14128W == -1) {
                throw m13542l0("Unterminated string");
            }
            if (this.f12214p.m14117K(jMo14128W) != 92) {
                if (sb == null) {
                    String strMo14152r = this.f12214p.mo14152r(jMo14128W);
                    this.f12214p.readByte();
                    return strMo14152r;
                }
                sb.append(this.f12214p.mo14152r(jMo14128W));
                this.f12214p.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f12214p.mo14152r(jMo14128W));
            this.f12214p.readByte();
            sb.append(m13557T0());
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final String m13554Q0() {
        long jMo14128W = this.f12213o.mo14128W(f12210w);
        return jMo14128W != -1 ? this.f12214p.mo14152r(jMo14128W) : this.f12214p.m14125T0();
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: R */
    public int mo13536R(JsonReader.a aVar) throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 < 12 || iM13563s0 > 15) {
            return -1;
        }
        if (iM13563s0 == 15) {
            return m13564x0(this.f12218t, aVar);
        }
        int iMo14161y = this.f12213o.mo14161y(aVar.f12207b);
        if (iMo14161y != -1) {
            this.f12215q = 0;
            this.f12202j[this.f12200e - 1] = aVar.f12206a[iMo14161y];
            return iMo14161y;
        }
        String str = this.f12202j[this.f12200e - 1];
        String strMo13538a0 = mo13538a0();
        int iM13564x0 = m13564x0(strMo13538a0, aVar);
        if (iM13564x0 == -1) {
            this.f12215q = 15;
            this.f12218t = strMo13538a0;
            this.f12202j[this.f12200e - 1] = str;
        }
        return iM13564x0;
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
    /* JADX INFO: renamed from: R0 */
    public final int m13555R0() {
        String str;
        String str2;
        int i10;
        byte bM14117K = this.f12214p.m14117K(0L);
        if (bM14117K == 116 || bM14117K == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (bM14117K == 102 || bM14117K == 70) {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bM14117K != 110 && bM14117K != 78) {
                return 0;
            }
            str = "null";
            str2 = ActionConst.NULL;
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f12213o.mo14147l(i12)) {
                return 0;
            }
            byte bM14117K2 = this.f12214p.m14117K(i11);
            if (bM14117K2 != str.charAt(i11) && bM14117K2 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f12213o.mo14147l(length + 1) && m13551E0(this.f12214p.m14117K(length))) {
            return 0;
        }
        this.f12214p.skip(length);
        this.f12215q = i10;
        return i10;
    }

    /* JADX INFO: renamed from: S0 */
    public final int m13556S0() {
        char c10;
        boolean z9 = true;
        long j10 = 0;
        int i10 = 0;
        char c11 = 0;
        boolean z10 = false;
        boolean z11 = true;
        while (true) {
            int i11 = i10 + 1;
            if (!this.f12213o.mo14147l(i11)) {
                break;
            }
            byte bM14117K = this.f12214p.m14117K(i10);
            if (bM14117K != 43) {
                if (bM14117K == 69 || bM14117K == 101) {
                    if (c11 != 2 && c11 != 4) {
                        return 0;
                    }
                    c11 = 5;
                } else if (bM14117K == 45) {
                    c10 = 6;
                    if (c11 == 0) {
                        c11 = 1;
                        z10 = true;
                    } else if (c11 != 5) {
                        return 0;
                    }
                } else if (bM14117K != 46) {
                    if (bM14117K < 48 || bM14117K > 57) {
                        if (!m13551E0(bM14117K)) {
                            break;
                        }
                        return 0;
                    }
                    if (c11 == z9 || c11 == 0) {
                        j10 = -(bM14117K - 48);
                        c11 = 2;
                    } else if (c11 == 2) {
                        if (j10 == 0) {
                            return 0;
                        }
                        long j11 = (10 * j10) - ((long) (bM14117K - 48));
                        z11 &= j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10);
                        j10 = j11;
                    } else if (c11 == 3) {
                        c11 = 4;
                    } else if (c11 == 5 || c11 == 6) {
                        c11 = 7;
                    }
                } else {
                    if (c11 != 2) {
                        return 0;
                    }
                    c11 = 3;
                }
                i10 = i11;
                z9 = true;
            } else {
                c10 = 6;
                if (c11 != 5) {
                    return 0;
                }
            }
            c11 = c10;
            i10 = i11;
            z9 = true;
        }
        if (c11 == 2 && z11 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f12216r = j10;
            this.f12214p.skip(i10);
            this.f12215q = 16;
            return 16;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return 0;
        }
        this.f12217s = i10;
        this.f12215q = 17;
        return 17;
    }

    /* JADX INFO: renamed from: T0 */
    public final char m13557T0() throws JsonEncodingException, EOFException {
        int i10;
        if (!this.f12213o.mo14147l(1L)) {
            throw m13542l0("Unterminated escape sequence");
        }
        byte b10 = this.f12214p.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return '\r';
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            if (this.f12204l) {
                return (char) b10;
            }
            throw m13542l0("Invalid escape sequence: \\" + ((char) b10));
        }
        if (!this.f12213o.mo14147l(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bM14117K = this.f12214p.m14117K(i11);
            char c11 = (char) (c10 << 4);
            if (bM14117K >= 48 && bM14117K <= 57) {
                i10 = bM14117K - 48;
            } else if (bM14117K >= 97 && bM14117K <= 102) {
                i10 = bM14117K - 87;
            } else {
                if (bM14117K < 65 || bM14117K > 70) {
                    throw m13542l0("\\u" + this.f12214p.mo14152r(4L));
                }
                i10 = bM14117K - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.f12214p.skip(4L);
        return c10;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m13558U0(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jMo14128W = this.f12213o.mo14128W(byteString);
            if (jMo14128W == -1) {
                throw m13542l0("Unterminated string");
            }
            if (this.f12214p.m14117K(jMo14128W) != 92) {
                this.f12214p.skip(jMo14128W + 1);
                return;
            } else {
                this.f12214p.skip(jMo14128W + 1);
                m13557T0();
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m13559V0() {
        BufferedSource bufferedSource = this.f12213o;
        ByteString byteString = f12212y;
        long jMo14112G0 = bufferedSource.mo14112G0(byteString);
        boolean z9 = jMo14112G0 != -1;
        Buffer buffer = this.f12214p;
        buffer.skip(z9 ? jMo14112G0 + ((long) byteString.m14179u()) : buffer.getSize());
        return z9;
    }

    /* JADX INFO: renamed from: W0 */
    public final void m13560W0() {
        long jMo14128W = this.f12213o.mo14128W(f12211x);
        Buffer buffer = this.f12214p;
        buffer.skip(jMo14128W != -1 ? jMo14128W + 1 : buffer.getSize());
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: X */
    public void mo13537X() throws JsonEncodingException, EOFException {
        if (this.f12205m) {
            throw new JsonDataException("Cannot skip unexpected " + mo13533K() + " at " + getPath());
        }
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 14) {
            m13561X0();
        } else if (iM13563s0 == 13) {
            m13558U0(f12209v);
        } else if (iM13563s0 == 12) {
            m13558U0(f12208u);
        } else if (iM13563s0 != 15) {
            throw new JsonDataException("Expected a name but was " + mo13533K() + " at path " + getPath());
        }
        this.f12215q = 0;
        this.f12202j[this.f12200e - 1] = "null";
    }

    /* JADX INFO: renamed from: X0 */
    public final void m13561X0() {
        long jMo14128W = this.f12213o.mo14128W(f12210w);
        Buffer buffer = this.f12214p;
        if (jMo14128W == -1) {
            jMo14128W = buffer.getSize();
        }
        buffer.skip(jMo14128W);
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: a0 */
    public String mo13538a0() throws JsonEncodingException, EOFException {
        String strM13553P0;
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 14) {
            strM13553P0 = m13554Q0();
        } else if (iM13563s0 == 13) {
            strM13553P0 = m13553P0(f12209v);
        } else if (iM13563s0 == 12) {
            strM13553P0 = m13553P0(f12208u);
        } else {
            if (iM13563s0 != 15) {
                throw new JsonDataException("Expected a name but was " + mo13533K() + " at path " + getPath());
            }
            strM13553P0 = this.f12218t;
        }
        this.f12215q = 0;
        this.f12202j[this.f12200e - 1] = strM13553P0;
        return strM13553P0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12215q = 0;
        this.f12201i[0] = 8;
        this.f12200e = 1;
        this.f12214p.m14139f();
        this.f12213o.close();
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: e0 */
    public int mo13539e0() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 16) {
            long j10 = this.f12216r;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f12215q = 0;
                int[] iArr = this.f12203k;
                int i11 = this.f12200e - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new JsonDataException("Expected an int but was " + this.f12216r + " at path " + getPath());
        }
        if (iM13563s0 == 17) {
            this.f12218t = this.f12214p.mo14152r(this.f12217s);
        } else if (iM13563s0 == 9 || iM13563s0 == 8) {
            String strM13553P0 = iM13563s0 == 9 ? m13553P0(f12209v) : m13553P0(f12208u);
            this.f12218t = strM13553P0;
            try {
                int i12 = Integer.parseInt(strM13553P0);
                this.f12215q = 0;
                int[] iArr2 = this.f12203k;
                int i13 = this.f12200e - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iM13563s0 != 11) {
            throw new JsonDataException("Expected an int but was " + mo13533K() + " at path " + getPath());
        }
        this.f12215q = 11;
        try {
            double d10 = Double.parseDouble(this.f12218t);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.f12218t = null;
                this.f12215q = 0;
                int[] iArr3 = this.f12203k;
                int i15 = this.f12200e - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new JsonDataException("Expected an int but was " + this.f12218t + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f12218t + " at path " + getPath());
        }
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: i */
    public void mo13540i() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 3) {
            m13534N(1);
            this.f12203k[this.f12200e - 1] = 0;
            this.f12215q = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + mo13533K() + " at path " + getPath());
        }
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: k */
    public void mo13541k() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + mo13533K() + " at path " + getPath());
        }
        int i10 = this.f12200e;
        int i11 = i10 - 1;
        this.f12200e = i11;
        this.f12202j[i11] = null;
        int[] iArr = this.f12203k;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f12215q = 0;
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: m */
    public void mo13543m() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 1) {
            m13534N(3);
            this.f12215q = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + mo13533K() + " at path " + getPath());
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: n */
    public void mo13544n() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + mo13533K() + " at path " + getPath());
        }
        int i10 = this.f12200e;
        this.f12200e = i10 - 1;
        int[] iArr = this.f12203k;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f12215q = 0;
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: p */
    public boolean mo13545p() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        return (iM13563s0 == 2 || iM13563s0 == 4 || iM13563s0 == 18) ? false : true;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m13562p0() throws JsonEncodingException {
        if (!this.f12204l) {
            throw m13542l0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: s */
    public String mo13546s() throws JsonEncodingException, EOFException {
        String strMo14152r;
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 10) {
            strMo14152r = m13554Q0();
        } else if (iM13563s0 == 9) {
            strMo14152r = m13553P0(f12209v);
        } else if (iM13563s0 == 8) {
            strMo14152r = m13553P0(f12208u);
        } else if (iM13563s0 == 11) {
            strMo14152r = this.f12218t;
            this.f12218t = null;
        } else if (iM13563s0 == 16) {
            strMo14152r = Long.toString(this.f12216r);
        } else {
            if (iM13563s0 != 17) {
                throw new JsonDataException("Expected a string but was " + mo13533K() + " at path " + getPath());
            }
            strMo14152r = this.f12214p.mo14152r(this.f12217s);
        }
        this.f12215q = 0;
        int[] iArr = this.f12203k;
        int i10 = this.f12200e - 1;
        iArr[i10] = iArr[i10] + 1;
        return strMo14152r;
    }

    /* JADX INFO: renamed from: s0 */
    public final int m13563s0() throws JsonEncodingException, EOFException {
        int[] iArr = this.f12201i;
        int i10 = this.f12200e;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM13552I0 = m13552I0(true);
            this.f12214p.readByte();
            if (iM13552I0 != 44) {
                if (iM13552I0 != 59) {
                    if (iM13552I0 != 93) {
                        throw m13542l0("Unterminated array");
                    }
                    this.f12215q = 4;
                    return 4;
                }
                m13562p0();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iM13552I1 = m13552I0(true);
                    this.f12214p.readByte();
                    if (iM13552I1 != 44) {
                        if (iM13552I1 != 59) {
                            if (iM13552I1 != 125) {
                                throw m13542l0("Unterminated object");
                            }
                            this.f12215q = 2;
                            return 2;
                        }
                        m13562p0();
                    }
                }
                int iM13552I2 = m13552I0(true);
                if (iM13552I2 == 34) {
                    this.f12214p.readByte();
                    this.f12215q = 13;
                    return 13;
                }
                if (iM13552I2 == 39) {
                    this.f12214p.readByte();
                    m13562p0();
                    this.f12215q = 12;
                    return 12;
                }
                if (iM13552I2 != 125) {
                    m13562p0();
                    if (!m13551E0((char) iM13552I2)) {
                        throw m13542l0("Expected name");
                    }
                    this.f12215q = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw m13542l0("Expected name");
                }
                this.f12214p.readByte();
                this.f12215q = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM13552I3 = m13552I0(true);
                this.f12214p.readByte();
                if (iM13552I3 != 58) {
                    if (iM13552I3 != 61) {
                        throw m13542l0("Expected ':'");
                    }
                    m13562p0();
                    if (this.f12213o.mo14147l(1L) && this.f12214p.m14117K(0L) == 62) {
                        this.f12214p.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (m13552I0(false) == -1) {
                    this.f12215q = 18;
                    return 18;
                }
                m13562p0();
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM13552I4 = m13552I0(true);
        if (iM13552I4 == 34) {
            this.f12214p.readByte();
            this.f12215q = 9;
            return 9;
        }
        if (iM13552I4 == 39) {
            m13562p0();
            this.f12214p.readByte();
            this.f12215q = 8;
            return 8;
        }
        if (iM13552I4 != 44 && iM13552I4 != 59) {
            if (iM13552I4 == 91) {
                this.f12214p.readByte();
                this.f12215q = 3;
                return 3;
            }
            if (iM13552I4 != 93) {
                if (iM13552I4 == 123) {
                    this.f12214p.readByte();
                    this.f12215q = 1;
                    return 1;
                }
                int iM13555R0 = m13555R0();
                if (iM13555R0 != 0) {
                    return iM13555R0;
                }
                int iM13556S0 = m13556S0();
                if (iM13556S0 != 0) {
                    return iM13556S0;
                }
                if (!m13551E0(this.f12214p.m14117K(0L))) {
                    throw m13542l0("Expected value");
                }
                m13562p0();
                this.f12215q = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f12214p.readByte();
                this.f12215q = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m13542l0("Unexpected value");
        }
        m13562p0();
        this.f12215q = 7;
        return 7;
    }

    public String toString() {
        return "JsonReader(" + this.f12213o + ")";
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: v */
    public boolean mo13547v() throws JsonEncodingException, EOFException {
        int iM13563s0 = this.f12215q;
        if (iM13563s0 == 0) {
            iM13563s0 = m13563s0();
        }
        if (iM13563s0 == 5) {
            this.f12215q = 0;
            int[] iArr = this.f12203k;
            int i10 = this.f12200e - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM13563s0 == 6) {
            this.f12215q = 0;
            int[] iArr2 = this.f12203k;
            int i11 = this.f12200e - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + mo13533K() + " at path " + getPath());
    }

    @Override // p236X5.JsonReader
    /* JADX INFO: renamed from: x */
    public void mo13548x() throws JsonEncodingException, EOFException {
        if (this.f12205m) {
            throw new JsonDataException("Cannot skip unexpected " + mo13533K() + " at " + getPath());
        }
        int i10 = 0;
        do {
            int iM13563s0 = this.f12215q;
            if (iM13563s0 == 0) {
                iM13563s0 = m13563s0();
            }
            if (iM13563s0 == 3) {
                m13534N(1);
            } else {
                if (iM13563s0 == 1) {
                    m13534N(3);
                } else if (iM13563s0 == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo13533K() + " at path " + getPath());
                    }
                    this.f12200e--;
                } else if (iM13563s0 == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo13533K() + " at path " + getPath());
                    }
                    this.f12200e--;
                } else if (iM13563s0 == 14 || iM13563s0 == 10) {
                    m13561X0();
                } else if (iM13563s0 == 9 || iM13563s0 == 13) {
                    m13558U0(f12209v);
                } else if (iM13563s0 == 8 || iM13563s0 == 12) {
                    m13558U0(f12208u);
                } else if (iM13563s0 == 17) {
                    this.f12214p.skip(this.f12217s);
                } else if (iM13563s0 == 18) {
                    throw new JsonDataException("Expected a value but was " + mo13533K() + " at path " + getPath());
                }
                this.f12215q = 0;
            }
            i10++;
            this.f12215q = 0;
        } while (i10 != 0);
        int[] iArr = this.f12203k;
        int i11 = this.f12200e;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f12202j[i11 - 1] = "null";
    }

    /* JADX INFO: renamed from: x0 */
    public final int m13564x0(String str, JsonReader.a aVar) {
        int length = aVar.f12206a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f12206a[i10])) {
                this.f12215q = 0;
                this.f12202j[this.f12200e - 1] = str;
                return i10;
            }
        }
        return -1;
    }
}
