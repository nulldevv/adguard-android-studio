package p236X5;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import p259Z8.Buffer;
import p259Z8.BufferedSink;
import p259Z8.BufferedSource;
import p259Z8.ByteString;
import p259Z8.Options;

/* JADX INFO: renamed from: X5.c, reason: use source file name */
/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: n */
    public static final String[] f12199n = new String[128];

    /* JADX INFO: renamed from: e */
    public int f12200e;

    /* JADX INFO: renamed from: i */
    public int[] f12201i = new int[32];

    /* JADX INFO: renamed from: j */
    public String[] f12202j = new String[32];

    /* JADX INFO: renamed from: k */
    public int[] f12203k = new int[32];

    /* JADX INFO: renamed from: l */
    public boolean f12204l;

    /* JADX INFO: renamed from: m */
    public boolean f12205m;

    /* JADX INFO: renamed from: X5.c$a */
    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String[] f12206a;

        /* JADX INFO: renamed from: b */
        public final Options f12207b;

        public a(String[] strArr, Options options) {
            this.f12206a = strArr;
            this.f12207b = options;
        }

        /* JADX INFO: renamed from: a */
        public static a m13549a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    JsonReader.m13532f0(buffer, strArr[i10]);
                    buffer.readByte();
                    byteStringArr[i10] = buffer.m14115I0();
                }
                return new a((String[]) strArr.clone(), Options.m14194j(byteStringArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: renamed from: X5.c$b */
    /* JADX INFO: compiled from: JsonReader.java */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f12199n[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f12199n;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX INFO: renamed from: D */
    public static JsonReader m13530D(BufferedSource bufferedSource) {
        return new JsonUtf8Reader(bufferedSource);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: f0 */
    public static void m13532f0(BufferedSink bufferedSink, String str) {
        String str2;
        String[] strArr = f12199n;
        bufferedSink.mo14116J(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        bufferedSink.mo14144i0(str, i10, i11);
                    }
                    bufferedSink.mo14134b0(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    bufferedSink.mo14144i0(str, i10, i11);
                }
                bufferedSink.mo14134b0(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            bufferedSink.mo14144i0(str, i10, length);
        }
        bufferedSink.mo14116J(34);
    }

    /* JADX INFO: renamed from: K */
    public abstract b mo13533K();

    /* JADX INFO: renamed from: N */
    public final void m13534N(int i10) {
        int i11 = this.f12200e;
        int[] iArr = this.f12201i;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f12201i = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f12202j;
            this.f12202j = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f12203k;
            this.f12203k = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f12201i;
        int i12 = this.f12200e;
        this.f12200e = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: O */
    public abstract double mo13535O();

    /* JADX INFO: renamed from: R */
    public abstract int mo13536R(a aVar);

    /* JADX INFO: renamed from: X */
    public abstract void mo13537X();

    /* JADX INFO: renamed from: a0 */
    public abstract String mo13538a0();

    /* JADX INFO: renamed from: e0 */
    public abstract int mo13539e0();

    public final String getPath() {
        return JsonScope.m13550a(this.f12200e, this.f12201i, this.f12202j, this.f12203k);
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo13540i();

    /* JADX INFO: renamed from: k */
    public abstract void mo13541k();

    /* JADX INFO: renamed from: l0 */
    public final JsonEncodingException m13542l0(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo13543m();

    /* JADX INFO: renamed from: n */
    public abstract void mo13544n();

    /* JADX INFO: renamed from: p */
    public abstract boolean mo13545p();

    /* JADX INFO: renamed from: s */
    public abstract String mo13546s();

    /* JADX INFO: renamed from: v */
    public abstract boolean mo13547v();

    /* JADX INFO: renamed from: x */
    public abstract void mo13548x();
}
