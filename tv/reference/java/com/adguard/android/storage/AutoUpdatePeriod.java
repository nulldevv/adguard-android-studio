package com.adguard.android.storage;

import p016B6.InterfaceC0107a;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AutoUpdatePeriod.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m19802d2 = {"Lcom/adguard/android/storage/AutoUpdatePeriod;", "", "Lt4/e;", "", "code", "hours", "<init>", "(Ljava/lang/String;III)V", "I", "getCode", "()I", "getHours", "Companion", "Hour", "ThreeHours", "SixHours", "TwelveHours", "Day", "TwoDays", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum AutoUpdatePeriod implements Countable {
    Hour(0, 1),
    ThreeHours(1, 3),
    SixHours(2, 6),
    TwelveHours(3, 12),
    Day(4, 24),
    TwoDays(5, 48);

    private final int code;
    private final int hours;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AutoUpdatePeriod.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/storage/AutoUpdatePeriod$Companion;", "Lt4/e$a;", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<AutoUpdatePeriod> {

        /* JADX INFO: renamed from: com.adguard.android.storage.AutoUpdatePeriod$Companion$a */
        /* JADX INFO: compiled from: AutoUpdatePeriod.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C3668a extends FunctionReferenceImpl implements InterfaceC0107a<AutoUpdatePeriod[]> {

            /* JADX INFO: renamed from: e */
            public static final C3668a f9598e = new C3668a();

            public C3668a() {
                super(0, AutoUpdatePeriod.class, "values", "values()[Lcom/adguard/android/storage/AutoUpdatePeriod;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final AutoUpdatePeriod[] invoke() {
                return AutoUpdatePeriod.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C3668a.f9598e);
        }
    }

    AutoUpdatePeriod(int i9, int i10) {
        this.code = i9;
        this.hours = i10;
    }

    public static EnumEntries<AutoUpdatePeriod> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }

    public final int getHours() {
        return this.hours;
    }
}
