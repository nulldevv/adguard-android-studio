package p060G;

import android.util.Base64;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.s, reason: use source file name and from toString */
/* JADX INFO: compiled from: TlsInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001*B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b\u001a\u0010'¨\u0006+"}, m34209d2 = {"LG/s;", "LX3/b;", "", "cert", "", "tlsVersion", "", "cipher", "", "ech", "quic", "<init>", "([BILjava/lang/String;ZZ)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "[B", "b", "()[B", IntegerTokenConverter.CONVERTER_KEY, "I", "f", "j", "Ljava/lang/String;", "c", "k", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "l", "m", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class TlsInfo implements JsonSerializable2 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n */
    public static final byte[] f2434n = new byte[0];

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

    /* JADX INFO: renamed from: G.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TlsInfo.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LG/s$a;", "LX3/a;", "LG/s;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LG/s;", "", "cert_empty", "[B", "c", "()[B", "", "cipher_empty", "Ljava/lang/String;", "", "tlsVersion_empty", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<TlsInfo> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TlsInfo mo0a(DeserializedJsonView view) {
            byte[] bArrM3658c;
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("cert");
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            if (strMo13978p.length() == 0) {
                bArrM3658c = m3658c();
            } else {
                try {
                    bArrM3658c = Base64.decode(strMo13978p, 2);
                } catch (Exception unused) {
                    bArrM3658c = m3658c();
                }
            }
            byte[] bArr = bArrM3658c;
            Intrinsics3.m34264d(bArr);
            Integer numMo13964b = view.mo13964b("tlsVersion");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : -1;
            String strMo13978p2 = view.mo13978p("cipher");
            String str = strMo13978p2 == null ? "" : strMo13978p2;
            Boolean boolMo13969g = view.mo13969g("ech");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            Boolean boolMo13969g2 = view.mo13969g("quic");
            return new TlsInfo(bArr, iIntValue, str, zBooleanValue, boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false);
        }

        /* JADX INFO: renamed from: c */
        public final byte[] m3658c() {
            return TlsInfo.f2434n;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TlsInfo(byte[] cert, int i10, String cipher, boolean z9, boolean z10) {
        Intrinsics3.m34267g(cert, "cert");
        Intrinsics3.m34267g(cipher, "cipher");
        this.cert = cert;
        this.tlsVersion = i10;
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
        return Intrinsics3.m34262b(this.cert, tlsInfo.cert) && this.tlsVersion == tlsInfo.tlsVersion && Intrinsics3.m34262b(this.cipher, tlsInfo.cipher) && this.ech == tlsInfo.ech && this.quic == tlsInfo.quic;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTlsVersion() {
        return this.tlsVersion;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(this.cert) * 31) + Integer.hashCode(this.tlsVersion)) * 31) + this.cipher.hashCode()) * 31) + Boolean.hashCode(this.ech)) * 31) + Boolean.hashCode(this.quic);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        byte[] bArr = this.cert;
        view.mo13997e("cert", (bArr.length == 0) ^ true ? Base64.encodeToString(bArr, 2) : "");
        view.mo14002j("tlsVersion", Integer.valueOf(this.tlsVersion));
        view.mo13997e("cipher", this.cipher);
        view.mo14007o("ech", Boolean.valueOf(this.ech));
        view.mo14007o("quic", Boolean.valueOf(this.quic));
    }

    public String toString() {
        return "TlsInfo(cert=" + Arrays.toString(this.cert) + ", tlsVersion=" + this.tlsVersion + ", cipher=" + this.cipher + ", ech=" + this.ech + ", quic=" + this.quic + ")";
    }
}
