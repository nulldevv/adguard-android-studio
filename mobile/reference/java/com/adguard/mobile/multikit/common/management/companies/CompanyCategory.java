package com.adguard.mobile.multikit.common.management.companies;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Locale;
import p139N8.StringsJVM;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v17 com.adguard.mobile.multikit.common.management.companies.CompanyCategory, still in use, count: 1, list:
  (r0v17 com.adguard.mobile.multikit.common.management.companies.CompanyCategory) from 0x00d5: SPUT (r0v17 com.adguard.mobile.multikit.common.management.companies.CompanyCategory) (LINE:214) com.adguard.mobile.multikit.common.management.companies.CompanyCategory.default com.adguard.mobile.multikit.common.management.companies.CompanyCategory
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: CompanyCategory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;", "", "Lx5/e;", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "", "getDisplayName", "()Ljava/lang/String;", "displayName", "Companion", "AUDIO_VIDEO_PLAYER", "COMMENTS", "CUSTOMER_INTERACTION", "PORNVERTISING", "ADVERTISING", "ESSENTIAL", "SITE_ANALYTICS", "SOCIAL_MEDIA", "MISC", "CDN", "HOSTING", "UNKNOWN", "EXTENSIONS", "EMAIL", "CONSENT", "TELEMETRY", "MOBILE_ANALYTICS", "OTHER", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CompanyCategory implements Countable {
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

    /* JADX INFO: renamed from: default, reason: not valid java name */
    private static final CompanyCategory f42549default = new CompanyCategory(-1);

    /* JADX INFO: compiled from: CompanyCategory.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory$Companion;", "Lx5/e$a;", "Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;", "<init>", "()V", "default", "Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;", "getDefault", "()Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Countable.a<CompanyCategory> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.companies.CompanyCategory$Companion$a */
        /* JADX INFO: compiled from: CompanyCategory.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C6781a extends FunctionReferenceImpl implements InterfaceC10177a<CompanyCategory[]> {

            /* JADX INFO: renamed from: e */
            public static final C6781a f25037e = new C6781a();

            public C6781a() {
                super(0, CompanyCategory.class, "values", "values()[Lcom/adguard/mobile/multikit/common/management/companies/CompanyCategory;", 0);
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

        public final CompanyCategory getDefault() {
            return CompanyCategory.f42549default;
        }

        private Companion() {
            super(C6781a.f25037e);
        }
    }

    static {
    }

    private CompanyCategory(int i10) {
        super(str, i);
        this.code = i10;
    }

    public static EnumEntries<CompanyCategory> getEntries() {
        return $ENTRIES;
    }

    public static CompanyCategory valueOf(String str) {
        return (CompanyCategory) Enum.valueOf(CompanyCategory.class, str);
    }

    public static CompanyCategory[] values() {
        return (CompanyCategory[]) $VALUES.clone();
    }

    @Override // p530x5.Countable
    public int getCode() {
        return this.code;
    }

    public final String getDisplayName() {
        String strM8981D = StringsJVM.m8981D(name(), '_', ' ', false, 4, null);
        Locale locale = Locale.ROOT;
        String lowerCase = strM8981D.toLowerCase(locale);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(lowerCase.charAt(0));
        Intrinsics3.m34265e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics3.m34266f(upperCase, "toUpperCase(...)");
        sb.append((Object) upperCase);
        String strSubstring = lowerCase.substring(1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }
}
