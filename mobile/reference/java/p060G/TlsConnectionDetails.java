package p060G;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.r, reason: use source file name and from toString */
/* JADX INFO: compiled from: TlsConnectionDetails.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"LG/r;", "", "", "protocol", "cipher", "", "ech", "quic", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Z", "()Z", DateTokenConverter.CONVERTER_KEY, "getQuic", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class TlsConnectionDetails {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String protocol;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String cipher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean ech;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean quic;

    public TlsConnectionDetails(String protocol, String cipher, boolean z9, boolean z10) {
        Intrinsics3.m34267g(protocol, "protocol");
        Intrinsics3.m34267g(cipher, "cipher");
        this.protocol = protocol;
        this.cipher = cipher;
        this.ech = z9;
        this.quic = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCipher() {
        return this.cipher;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEch() {
        return this.ech;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProtocol() {
        return this.protocol;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TlsConnectionDetails)) {
            return false;
        }
        TlsConnectionDetails tlsConnectionDetails = (TlsConnectionDetails) other;
        return Intrinsics3.m34262b(this.protocol, tlsConnectionDetails.protocol) && Intrinsics3.m34262b(this.cipher, tlsConnectionDetails.cipher) && this.ech == tlsConnectionDetails.ech && this.quic == tlsConnectionDetails.quic;
    }

    public int hashCode() {
        return (((((this.protocol.hashCode() * 31) + this.cipher.hashCode()) * 31) + Boolean.hashCode(this.ech)) * 31) + Boolean.hashCode(this.quic);
    }

    public String toString() {
        return "TlsConnectionDetails(protocol=" + this.protocol + ", cipher=" + this.cipher + ", ech=" + this.ech + ", quic=" + this.quic + ")";
    }
}
