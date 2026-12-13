package com.adguard.android.storage;

import p016B6.InterfaceC0107a;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LicenseExpirationPeriod.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m19802d2 = {"Lcom/adguard/android/storage/LicenseExpirationPeriod;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "getDaysBeforeExpiration", "daysBeforeExpiration", "Companion", "TwoWeeksBeforeLicenseExpiration", "OneDayBeforeLicenseExpiration", "LessThanADayBeforeLicenseExpiration", "AlreadyExpired", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum LicenseExpirationPeriod implements Countable {
    TwoWeeksBeforeLicenseExpiration(14),
    OneDayBeforeLicenseExpiration(1),
    LessThanADayBeforeLicenseExpiration(0),
    AlreadyExpired(-1);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: LicenseExpirationPeriod.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;", "Lt4/e$a;", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<LicenseExpirationPeriod> {

        /* JADX INFO: renamed from: com.adguard.android.storage.LicenseExpirationPeriod$Companion$a */
        /* JADX INFO: compiled from: LicenseExpirationPeriod.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C3675a extends FunctionReferenceImpl implements InterfaceC0107a<LicenseExpirationPeriod[]> {

            /* JADX INFO: renamed from: e */
            public static final C3675a f9605e = new C3675a();

            public C3675a() {
                super(0, LicenseExpirationPeriod.class, "values", "values()[Lcom/adguard/android/storage/LicenseExpirationPeriod;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final LicenseExpirationPeriod[] invoke() {
                return LicenseExpirationPeriod.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C3675a.f9605e);
        }
    }

    LicenseExpirationPeriod(int i9) {
        this.code = i9;
    }

    public static EnumEntries<LicenseExpirationPeriod> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }

    public final int getDaysBeforeExpiration() {
        return getCode();
    }
}
