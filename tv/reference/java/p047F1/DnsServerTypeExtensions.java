package p047F1;

import androidx.annotation.StringRes;
import p102L2.DnsServerType;
import p289e.C5315j;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F1.c, reason: use source file name */
/* JADX INFO: compiled from: DnsServerTypeExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m19802d2 = {"LL2/c;", "", "a", "(LL2/c;)I", "nameId", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DnsServerTypeExtensions {

    /* JADX INFO: renamed from: F1.c$a */
    /* JADX INFO: compiled from: DnsServerTypeExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1266a;

        static {
            int[] iArr = new int[DnsServerType.values().length];
            try {
                iArr[DnsServerType.Regular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DnsServerType.Encrypted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DnsServerType.DoH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DnsServerType.DoT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DnsServerType.DoQ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DnsServerType.Multitypes.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f1266a = iArr;
        }
    }

    @StringRes
    /* JADX INFO: renamed from: a */
    public static final int m1486a(DnsServerType dnsServerType) {
        Intrinsics.m19859f(dnsServerType, "<this>");
        switch (a.f1266a[dnsServerType.ordinal()]) {
            case 1:
                return C5315j.f12588M1;
            case 2:
                return C5315j.f12598O;
            case 3:
                return C5315j.f12604P;
            case 4:
                return C5315j.f12616R;
            case 5:
                return C5315j.f12610Q;
            case 6:
                return C5315j.f12582L1;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
