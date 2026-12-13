package com.adguard.android.storage;

import p016B6.InterfaceC0107a;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PromoNotification.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m19802d2 = {"Lcom/adguard/android/storage/PromoNotification;", "", "Lt4/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "getDaysAfterInstallation", "daysAfterInstallation", "Companion", "FirstDay", "SecondDay", "FifthDay", "EighthDay", "TenthDay", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum PromoNotification implements Countable {
    FirstDay(1),
    SecondDay(2),
    FifthDay(5),
    EighthDay(8),
    TenthDay(10);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PromoNotification.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/storage/PromoNotification$Companion;", "Lt4/e$a;", "Lcom/adguard/android/storage/PromoNotification;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Countable.a<PromoNotification> {

        /* JADX INFO: renamed from: com.adguard.android.storage.PromoNotification$Companion$a */
        /* JADX INFO: compiled from: PromoNotification.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C3677a extends FunctionReferenceImpl implements InterfaceC0107a<PromoNotification[]> {

            /* JADX INFO: renamed from: e */
            public static final C3677a f9607e = new C3677a();

            public C3677a() {
                super(0, PromoNotification.class, "values", "values()[Lcom/adguard/android/storage/PromoNotification;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final PromoNotification[] invoke() {
                return PromoNotification.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C3677a.f9607e);
        }
    }

    PromoNotification(int i9) {
        this.code = i9;
    }

    public static EnumEntries<PromoNotification> getEntries() {
        return $ENTRIES;
    }

    @Override // p444t4.Countable
    public int getCode() {
        return this.code;
    }

    public final int getDaysAfterInstallation() {
        return getCode();
    }
}
