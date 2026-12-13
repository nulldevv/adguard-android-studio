package com.adguard.android.management.protection;

import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PauseDuration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/management/protection/PauseDuration;", "", "Lx5/e;", "", "code", "", "millis", "<init>", "(Ljava/lang/String;IIJ)V", "I", "getCode", "()I", "J", "getMillis", "()J", "Companion", "Seconds_30", "Minutes_2", "Minutes_5", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum PauseDuration implements Countable {
    Seconds_30(0, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS),
    Minutes_2(1, 120000),
    Minutes_5(2, PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS);

    private final int code;
    private final long millis;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PauseDuration.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/management/protection/PauseDuration$Companion;", "Lx5/e$a;", "Lcom/adguard/android/management/protection/PauseDuration;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<PauseDuration> {

        /* JADX INFO: renamed from: com.adguard.android.management.protection.PauseDuration$Companion$a */
        /* JADX INFO: compiled from: PauseDuration.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4387a extends FunctionReferenceImpl implements InterfaceC10177a<PauseDuration[]> {

            /* JADX INFO: renamed from: e */
            public static final C4387a f15712e = new C4387a();

            public C4387a() {
                super(0, PauseDuration.class, "values", "values()[Lcom/adguard/android/management/protection/PauseDuration;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PauseDuration[] invoke() {
                return PauseDuration.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4387a.f15712e);
        }
    }

    PauseDuration(int i10, long j10) {
        this.code = i10;
        this.millis = j10;
    }

    public static EnumEntries<PauseDuration> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }

    public final long getMillis() {
        return this.millis;
    }
}
