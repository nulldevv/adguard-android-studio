package p351h2;

import androidx.annotation.StringRes;
import p084I3.DnsServerType;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h2.J, reason: use source file name */
/* JADX INFO: compiled from: DnsServerTypeExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m34209d2 = {"LI3/c;", "", "a", "(LI3/c;)I", "nameId", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DnsServerTypeExtensions {

    /* JADX INFO: renamed from: h2.J$a */
    /* JADX INFO: compiled from: DnsServerTypeExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32673a;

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
            f32673a = iArr;
        }
    }

    @StringRes
    /* JADX INFO: renamed from: a */
    public static final int m29512a(DnsServerType dnsServerType) {
        Intrinsics3.m34267g(dnsServerType, "<this>");
        switch (a.f32673a[dnsServerType.ordinal()]) {
            case 1:
                return C7996l.f30014iv;
            case 2:
                return C7996l.f28799G5;
            case 3:
                return C7996l.f28842H5;
            case 4:
                return C7996l.f29262R5;
            case 5:
                return C7996l.f29220Q5;
            case 6:
                return C7996l.f29972hv;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
