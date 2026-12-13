package p193T2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.proxy.FilteringLogAction;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T2.i, reason: use source file name */
/* JADX INFO: compiled from: RuleModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\t\f\u0011\u0012\u0013B\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m34209d2 = {"LT2/i;", "", "", "enabled", "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;", "Lcom/adguard/android/ui/viewmodel/request_details/CoreLibsRuleOption;", "coreLibsOption", "<init>", "(ZLcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;)V", "a", "Z", "()Z", "b", "(Z)V", "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;", "getCoreLibsOption", "()Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;", "c", DateTokenConverter.CONVERTER_KEY, "e", "LT2/i$a;", "LT2/i$b;", "LT2/i$c;", "LT2/i$d;", "LT2/i$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class RuleModifier {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringLogAction.RuleTemplate.Option coreLibsOption;

    /* JADX INFO: renamed from: T2.i$a */
    /* JADX INFO: compiled from: RuleModifier.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m34209d2 = {"LT2/i$a;", "LT2/i;", "", "enabled", "", "domain", "<init>", "(ZLjava/lang/String;)V", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends RuleModifier {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String domain;

        public a(boolean z9, String str) {
            super(z9, FilteringLogAction.RuleTemplate.Option.ALL_DOMAINS, null);
            this.domain = str;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }
    }

    /* JADX INFO: renamed from: T2.i$b */
    /* JADX INFO: compiled from: RuleModifier.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m34209d2 = {"LT2/i$b;", "LT2/i;", "", "enabled", "", "appName", "<init>", "(ZLjava/lang/String;)V", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends RuleModifier {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String appName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z9, String appName) {
            super(z9, FilteringLogAction.RuleTemplate.Option.APPNAME, null);
            Intrinsics3.m34267g(appName, "appName");
            this.appName = appName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getAppName() {
            return this.appName;
        }
    }

    /* JADX INFO: renamed from: T2.i$c */
    /* JADX INFO: compiled from: RuleModifier.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LT2/i$c;", "LT2/i;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends RuleModifier {
        public c(boolean z9) {
            super(z9, FilteringLogAction.RuleTemplate.Option.IMPORTANT, null);
        }
    }

    /* JADX INFO: renamed from: T2.i$d */
    /* JADX INFO: compiled from: RuleModifier.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LT2/i$d;", "LT2/i;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends RuleModifier {
        public d(boolean z9) {
            super(z9, FilteringLogAction.RuleTemplate.Option.REMOVEPARAM, null);
        }
    }

    /* JADX INFO: renamed from: T2.i$e */
    /* JADX INFO: compiled from: RuleModifier.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LT2/i$e;", "LT2/i;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends RuleModifier {
        public e(boolean z9) {
            super(z9, FilteringLogAction.RuleTemplate.Option.THIRDPARTY, null);
        }
    }

    public /* synthetic */ RuleModifier(boolean z9, FilteringLogAction.RuleTemplate.Option option, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, option);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b */
    public final void m11474b(boolean z9) {
        this.enabled = z9;
    }

    public RuleModifier(boolean z9, FilteringLogAction.RuleTemplate.Option option) {
        this.enabled = z9;
        this.coreLibsOption = option;
    }
}
