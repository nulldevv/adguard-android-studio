package com.adguard.android.storage;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AutoUpdatePeriod.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/storage/AutoUpdatePeriod;", "", "Lx5/e;", "", "code", "hours", "<init>", "(Ljava/lang/String;III)V", "I", "getCode", "()I", "getHours", "Companion", "Hour", "ThreeHours", "SixHours", "TwelveHours", "Day", "TwoDays", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum AutoUpdatePeriod implements Countable {
    Hour(0, 1),
    ThreeHours(1, 3),
    SixHours(2, 6),
    TwelveHours(3, 12),
    Day(4, 24),
    TwoDays(5, 48);

    private final int code;
    private final int hours;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AutoUpdatePeriod.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/storage/AutoUpdatePeriod$Companion;", "Lx5/e$a;", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<AutoUpdatePeriod> {

        /* JADX INFO: renamed from: com.adguard.android.storage.AutoUpdatePeriod$Companion$a */
        /* JADX INFO: compiled from: AutoUpdatePeriod.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4494a extends FunctionReferenceImpl implements InterfaceC10177a<AutoUpdatePeriod[]> {

            /* JADX INFO: renamed from: e */
            public static final C4494a f15981e = new C4494a();

            public C4494a() {
                super(0, AutoUpdatePeriod.class, "values", "values()[Lcom/adguard/android/storage/AutoUpdatePeriod;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AutoUpdatePeriod[] invoke() {
                return AutoUpdatePeriod.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4494a.f15981e);
        }
    }

    AutoUpdatePeriod(int i10, int i11) {
        this.code = i10;
        this.hours = i11;
    }

    public static EnumEntries<AutoUpdatePeriod> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }

    public final int getHours() {
        return this.hours;
    }
}
