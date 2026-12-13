package p063H;

import java.io.Serializable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: H.m, reason: use source file name */
/* JADX INFO: compiled from: SecurityCertificateType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LH/m;", "", "Ljava/io/Serializable;", "<init>", "(Ljava/lang/String;I)V", "Personal", "Intermediate", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum SecurityCertificateType implements Serializable {
    Personal,
    Intermediate;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    public static EnumEntries<SecurityCertificateType> getEntries() {
        return $ENTRIES;
    }
}
