package p176T4;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import p328h8.Buffer;
import p328h8.BufferedSink;
import p328h8.BufferedSource;
import p328h8.ByteString2;
import p328h8.Options;

/* JADX INFO: renamed from: T4.c, reason: use source file name */
/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: n */
    public static final String[] f5490n = new String[128];

    /* JADX INFO: renamed from: e */
    public int f5491e;

    /* JADX INFO: renamed from: i */
    public int[] f5492i = new int[32];

    /* JADX INFO: renamed from: j */
    public String[] f5493j = new String[32];

    /* JADX INFO: renamed from: k */
    public int[] f5494k = new int[32];

    /* JADX INFO: renamed from: l */
    public boolean f5495l;

    /* JADX INFO: renamed from: m */
    public boolean f5496m;

    /* JADX INFO: renamed from: T4.c$a */
    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String[] f5497a;

        /* JADX INFO: renamed from: b */
        public final Options f5498b;

        public a(String[] strArr, Options options) {
            this.f5497a = strArr;
            this.f5498b = options;
        }

        /* JADX INFO: renamed from: a */
        public static a m6366a(String... strArr) {
            try {
                ByteString2[] byteString2Arr = new ByteString2[strArr.length];
                Buffer buffer = new Buffer();
                for (int i9 = 0; i9 < strArr.length; i9++) {
                    JsonReader.m6348W(buffer, strArr[i9]);
                    buffer.readByte();
                    byteString2Arr[i9] = buffer.m15390D0();
                }
                return new a((String[]) strArr.clone(), Options.m15474j(byteString2Arr));
            } catch (IOException e9) {
                throw new AssertionError(e9);
            }
        }
    }

    /* JADX INFO: renamed from: T4.c$b */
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
        for (int i9 = 0; i9 <= 31; i9++) {
            f5490n[i9] = String.format("\\u%04x", Integer.valueOf(i9));
        }
        String[] strArr = f5490n;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX INFO: renamed from: B */
    public static JsonReader m6347B(BufferedSource bufferedSource) {
        return new JsonUtf8Reader(bufferedSource);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: W */
    public static void m6348W(BufferedSink bufferedSink, String str) {
        String str2;
        String[] strArr = f5490n;
        bufferedSink.mo15397I(34);
        int length = str.length();
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i9 < i10) {
                        bufferedSink.mo15426j0(str, i9, i10);
                    }
                    bufferedSink.mo15420b0(str2);
                    i9 = i10 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i9 < i10) {
                    bufferedSink.mo15426j0(str, i9, i10);
                }
                bufferedSink.mo15420b0(str2);
                i9 = i10 + 1;
            }
        }
        if (i9 < length) {
            bufferedSink.mo15426j0(str, i9, length);
        }
        bufferedSink.mo15397I(34);
    }

    /* JADX INFO: renamed from: J */
    public abstract b mo6350J();

    /* JADX INFO: renamed from: N */
    public final void m6351N(int i9) {
        int i10 = this.f5491e;
        int[] iArr = this.f5492i;
        if (i10 == iArr.length) {
            if (i10 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.f5492i = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f5493j;
            this.f5493j = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f5494k;
            this.f5494k = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f5492i;
        int i11 = this.f5491e;
        this.f5491e = i11 + 1;
        iArr3[i11] = i9;
    }

    /* JADX INFO: renamed from: O */
    public abstract double mo6352O();

    /* JADX INFO: renamed from: S */
    public abstract int mo6353S(a aVar);

    /* JADX INFO: renamed from: T */
    public abstract void mo6354T();

    /* JADX INFO: renamed from: Z */
    public abstract String mo6355Z();

    /* JADX INFO: renamed from: e0 */
    public abstract int mo6356e0();

    /* JADX INFO: renamed from: g0 */
    public final JsonEncodingException m6357g0(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }

    public final String getPath() {
        return JsonScope.m6367a(this.f5491e, this.f5492i, this.f5493j, this.f5494k);
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo6358i();

    /* JADX INFO: renamed from: j */
    public abstract void mo6359j();

    /* JADX INFO: renamed from: l */
    public abstract void mo6360l();

    /* JADX INFO: renamed from: m */
    public abstract void mo6361m();

    /* JADX INFO: renamed from: o */
    public abstract boolean mo6362o();

    /* JADX INFO: renamed from: q */
    public abstract String mo6363q();

    /* JADX INFO: renamed from: u */
    public abstract boolean mo6364u();

    /* JADX INFO: renamed from: w */
    public abstract void mo6365w();
}
