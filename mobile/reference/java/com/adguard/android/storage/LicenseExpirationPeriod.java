package com.adguard.android.storage;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LicenseExpirationPeriod.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/storage/LicenseExpirationPeriod;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "getDaysBeforeExpiration", "daysBeforeExpiration", "Companion", "TwoWeeksBeforeLicenseExpiration", "OneDayBeforeLicenseExpiration", "LessThanADayBeforeLicenseExpiration", "AlreadyExpired", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum LicenseExpirationPeriod implements Countable {
    TwoWeeksBeforeLicenseExpiration(14),
    OneDayBeforeLicenseExpiration(1),
    LessThanADayBeforeLicenseExpiration(0),
    AlreadyExpired(-1);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: LicenseExpirationPeriod.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;", "Lx5/e$a;", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<LicenseExpirationPeriod> {

        /* JADX INFO: renamed from: com.adguard.android.storage.LicenseExpirationPeriod$Companion$a */
        /* JADX INFO: compiled from: LicenseExpirationPeriod.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4501a extends FunctionReferenceImpl implements InterfaceC10177a<LicenseExpirationPeriod[]> {

            /* JADX INFO: renamed from: e */
            public static final C4501a f15988e = new C4501a();

            public C4501a() {
                super(0, LicenseExpirationPeriod.class, "values", "values()[Lcom/adguard/android/storage/LicenseExpirationPeriod;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LicenseExpirationPeriod[] invoke() {
                return LicenseExpirationPeriod.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4501a.f15988e);
        }
    }

    LicenseExpirationPeriod(int i10) {
        this.code = i10;
    }

    public static EnumEntries<LicenseExpirationPeriod> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }

    public final int getDaysBeforeExpiration() {
        return getCode();
    }
}
