package com.adguard.android.model.statistics.generated;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CompanyCategory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "AUDIO_VIDEO_PLAYER", "COMMENTS", "CUSTOMER_INTERACTION", "PORNVERTISING", "ADVERTISING", "ESSENTIAL", "SITE_ANALYTICS", "SOCIAL_MEDIA", "MISC", "CDN", "HOSTING", "UNKNOWN", "EXTENSIONS", "EMAIL", "CONSENT", "TELEMETRY", "MOBILE_ANALYTICS", "OTHER", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum CompanyCategory implements Countable {
    AUDIO_VIDEO_PLAYER(0),
    COMMENTS(1),
    CUSTOMER_INTERACTION(2),
    PORNVERTISING(3),
    ADVERTISING(4),
    ESSENTIAL(5),
    SITE_ANALYTICS(6),
    SOCIAL_MEDIA(7),
    MISC(8),
    CDN(9),
    HOSTING(10),
    UNKNOWN(11),
    EXTENSIONS(12),
    EMAIL(13),
    CONSENT(14),
    TELEMETRY(15),
    MOBILE_ANALYTICS(TypedValues.TYPE_TARGET),
    OTHER(-1);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CompanyCategory.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/model/statistics/generated/CompanyCategory$Companion;", "Lx5/e$a;", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<CompanyCategory> {

        /* JADX INFO: renamed from: com.adguard.android.model.statistics.generated.CompanyCategory$Companion$a */
        /* JADX INFO: compiled from: CompanyCategory.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C4392a extends FunctionReferenceImpl implements InterfaceC10177a<CompanyCategory[]> {

            /* JADX INFO: renamed from: e */
            public static final C4392a f15718e = new C4392a();

            public C4392a() {
                super(0, CompanyCategory.class, "values", "values()[Lcom/adguard/android/model/statistics/generated/CompanyCategory;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CompanyCategory[] invoke() {
                return CompanyCategory.values();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C4392a.f15718e);
        }
    }

    CompanyCategory(int i10) {
        this.code = i10;
    }

    public static EnumEntries<CompanyCategory> getEntries() {
        return $ENTRIES;
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }
}
