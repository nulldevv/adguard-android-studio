package p036E;

import android.util.Base64;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.p, reason: use source file name and from toString */
/* JADX INFO: compiled from: TlsInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001*B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b\u001a\u0010'¨\u0006+"}, m19802d2 = {"LE/p;", "La3/b;", "", "cert", "", "tlsVersion", "", "cipher", "", "ech", "quic", "<init>", "([BILjava/lang/String;ZZ)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "[B", "b", "()[B", IntegerTokenConverter.CONVERTER_KEY, "I", "f", "j", "Ljava/lang/String;", "c", "k", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "l", "m", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class TlsInfo implements JsonSerializable2 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n */
    public static final byte[] f916n = new byte[0];

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final byte[] cert;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final int tlsVersion;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String cipher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean ech;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean quic;

    /* JADX INFO: renamed from: E.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TlsInfo.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LE/p$a;", "La3/a;", "LE/p;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LE/p;", "", "cert_empty", "[B", "c", "()[B", "", "cipher_empty", "Ljava/lang/String;", "", "tlsVersion_empty", "I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<TlsInfo> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TlsInfo mo7a(DeserializedJsonView view) {
            byte[] bArrM1105c;
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o("cert");
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            if (strMo10221o.length() == 0) {
                bArrM1105c = m1105c();
            } else {
                try {
                    bArrM1105c = Base64.decode(strMo10221o, 2);
                } catch (Exception unused) {
                    bArrM1105c = m1105c();
                }
            }
            byte[] bArr = bArrM1105c;
            Intrinsics.m19856c(bArr);
            Integer numMo10208b = view.mo10208b("tlsVersion");
            int iIntValue = numMo10208b != null ? numMo10208b.intValue() : -1;
            String strMo10221o2 = view.mo10221o("cipher");
            String str = strMo10221o2 == null ? "" : strMo10221o2;
            Boolean boolMo10213g = view.mo10213g("ech");
            boolean zBooleanValue = boolMo10213g != null ? boolMo10213g.booleanValue() : false;
            Boolean boolMo10213g2 = view.mo10213g("quic");
            return new TlsInfo(bArr, iIntValue, str, zBooleanValue, boolMo10213g2 != null ? boolMo10213g2.booleanValue() : false);
        }

        /* JADX INFO: renamed from: c */
        public final byte[] m1105c() {
            return TlsInfo.f916n;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TlsInfo(byte[] cert, int i9, String cipher, boolean z9, boolean z10) {
        Intrinsics.m19859f(cert, "cert");
        Intrinsics.m19859f(cipher, "cipher");
        this.cert = cert;
        this.tlsVersion = i9;
        this.cipher = cipher;
        this.ech = z9;
        this.quic = z10;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getCert() {
        return this.cert;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCipher() {
        return this.cipher;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getEch() {
        return this.ech;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getQuic() {
        return this.quic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TlsInfo)) {
            return false;
        }
        TlsInfo tlsInfo = (TlsInfo) other;
        return Intrinsics.m19854a(this.cert, tlsInfo.cert) && this.tlsVersion == tlsInfo.tlsVersion && Intrinsics.m19854a(this.cipher, tlsInfo.cipher) && this.ech == tlsInfo.ech && this.quic == tlsInfo.quic;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTlsVersion() {
        return this.tlsVersion;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(this.cert) * 31) + Integer.hashCode(this.tlsVersion)) * 31) + this.cipher.hashCode()) * 31) + Boolean.hashCode(this.ech)) * 31) + Boolean.hashCode(this.quic);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        byte[] bArr = this.cert;
        view.mo10236b("cert", (bArr.length == 0) ^ true ? Base64.encodeToString(bArr, 2) : "");
        view.mo10241g("tlsVersion", Integer.valueOf(this.tlsVersion));
        view.mo10236b("cipher", this.cipher);
        view.mo10246l("ech", Boolean.valueOf(this.ech));
        view.mo10246l("quic", Boolean.valueOf(this.quic));
    }

    public String toString() {
        return "TlsInfo(cert=" + Arrays.toString(this.cert) + ", tlsVersion=" + this.tlsVersion + ", cipher=" + this.cipher + ", ech=" + this.ech + ", quic=" + this.quic + ")";
    }
}
