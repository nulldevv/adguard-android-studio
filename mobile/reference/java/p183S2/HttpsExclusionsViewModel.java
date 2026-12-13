package p183S2;

import android.util.Patterns;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S2.a, reason: use source file name */
/* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00026\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J-\u0010$\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b*\u0010)J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\b¢\u0006\u0004\b,\u0010\fJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\fJ\u0017\u0010/\u001a\u00020.2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u00100J+\u00104\u001a\b\u0012\u0004\u0012\u000203012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0;0:8\u0006¢\u0006\f\n\u0004\b\u001b\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020.0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010C¨\u0006E"}, m34209d2 = {"LS2/a;", "Landroidx/lifecycle/ViewModel;", "LJ/i;", "httpsFilteringManager", "Lm3/N;", "threading", "<init>", "(LJ/i;Lm3/N;)V", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "mode", "Le7/E;", "l", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "o", "", "domain", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Z", "enabled", "p", "(ZLcom/adguard/android/management/https/HttpsFilteringMode;)V", "rule", "r", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V", "excludeSubdomains", "s", "b", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)V", "", "index", "c", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V", "oldRule", "newRule", "includeSubdomains", "f", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V", "n", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I", "j", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z", "k", "httpsFilteringMode", "q", "m", "LS2/a$a;", "e", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)LS2/a$a;", "", "rules", "LS2/a$b;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;Lcom/adguard/android/management/https/HttpsFilteringMode;)Ljava/util/List;", "a", "LJ/i;", "h", "()LJ/i;", "Lg5/l;", "LC5/b;", "Lg5/l;", "g", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsExclusionsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: S2.a$b, reason: from toString */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"LS2/a$b;", "", "", "rule", "", "enabled", "ruleIncludedSubdomains", "<init>", "(Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class PreparedRule {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String rule;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean ruleIncludedSubdomains;

        public PreparedRule(String rule, boolean z9, boolean z10) {
            Intrinsics3.m34267g(rule, "rule");
            this.rule = rule;
            this.enabled = z9;
            this.ruleIncludedSubdomains = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRule() {
            return this.rule;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getRuleIncludedSubdomains() {
            return this.ruleIncludedSubdomains;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreparedRule)) {
                return false;
            }
            PreparedRule preparedRule = (PreparedRule) other;
            return Intrinsics3.m34262b(this.rule, preparedRule.rule) && this.enabled == preparedRule.enabled && this.ruleIncludedSubdomains == preparedRule.ruleIncludedSubdomains;
        }

        public int hashCode() {
            return (((this.rule.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.ruleIncludedSubdomains);
        }

        public String toString() {
            return "PreparedRule(rule=" + this.rule + ", enabled=" + this.enabled + ", ruleIncludedSubdomains=" + this.ruleIncludedSubdomains + ")";
        }
    }

    /* JADX INFO: renamed from: S2.a$c */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8996a;

        static {
            int[] iArr = new int[HttpsFilteringMode.values().length];
            try {
                iArr[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8996a = iArr;
        }
    }

    /* JADX INFO: renamed from: S2.a$d */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f8998i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f8999j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(HttpsFilteringMode httpsFilteringMode, String str) {
            super(0);
            this.f8998i = httpsFilteringMode;
            this.f8999j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteringManager.b.m6596a(HttpsExclusionsViewModel.this.getHttpsFilteringManager(), this.f8998i, this.f8999j, 0, 4, null);
        }
    }

    /* JADX INFO: renamed from: S2.a$e */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9001i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f9002j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f9003k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(HttpsFilteringMode httpsFilteringMode, String str, int i10) {
            super(0);
            this.f9001i = httpsFilteringMode;
            this.f9002j = str;
            this.f9003k = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6557J7(this.f9001i, this.f9002j, this.f9003k);
        }
    }

    /* JADX INFO: renamed from: S2.a$f */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9005i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f9006j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f9007k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f9008l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(HttpsFilteringMode httpsFilteringMode, String str, String str2, boolean z9) {
            super(0);
            this.f9005i = httpsFilteringMode;
            this.f9006j = str;
            this.f9007k = str2;
            this.f9008l = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6593w4(this.f9005i, this.f9006j, this.f9007k, this.f9008l);
        }
    }

    /* JADX INFO: renamed from: S2.a$g */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9010i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f9011j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(HttpsFilteringMode httpsFilteringMode, String str) {
            super(0);
            this.f9010i = httpsFilteringMode;
            this.f9011j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6567Ua(this.f9010i, this.f9011j));
        }
    }

    /* JADX INFO: renamed from: S2.a$h */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9013i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f9014j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(HttpsFilteringMode httpsFilteringMode, String str) {
            super(0);
            this.f9013i = httpsFilteringMode;
            this.f9014j = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6574aa(this.f9013i, this.f9014j));
        }
    }

    /* JADX INFO: renamed from: S2.a$i */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9016i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(HttpsFilteringMode httpsFilteringMode) {
            super(0);
            this.f9016i = httpsFilteringMode;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.m10573m(this.f9016i);
        }
    }

    /* JADX INFO: renamed from: S2.a$j */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9018i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f9019j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(HttpsFilteringMode httpsFilteringMode, String str) {
            super(0);
            this.f9018i = httpsFilteringMode;
            this.f9019j = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6576c8(this.f9018i, this.f9019j));
        }
    }

    /* JADX INFO: renamed from: S2.a$k */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9021i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(HttpsFilteringMode httpsFilteringMode) {
            super(0);
            this.f9021i = httpsFilteringMode;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6590u7(this.f9021i);
            HttpsExclusionsViewModel.this.m10573m(this.f9021i);
        }
    }

    /* JADX INFO: renamed from: S2.a$l */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9023i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HttpsFilteringMode f9024j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z9, HttpsFilteringMode httpsFilteringMode) {
            super(0);
            this.f9023i = z9;
            this.f9024j = httpsFilteringMode;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6563R7(this.f9023i);
            HttpsExclusionsViewModel.this.m10573m(this.f9024j);
        }
    }

    /* JADX INFO: renamed from: S2.a$m */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9026i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(HttpsFilteringMode httpsFilteringMode) {
            super(0);
            this.f9026i = httpsFilteringMode;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6545A1(this.f9026i);
        }
    }

    /* JADX INFO: renamed from: S2.a$n */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9028i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f9029j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9030k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(HttpsFilteringMode httpsFilteringMode, String str, boolean z9) {
            super(0);
            this.f9028i = httpsFilteringMode;
            this.f9029j = str;
            this.f9030k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6569W7(this.f9028i, this.f9029j, this.f9030k);
        }
    }

    /* JADX INFO: renamed from: S2.a$o */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f9032i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f9033j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f9034k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(HttpsFilteringMode httpsFilteringMode, String str, boolean z9) {
            super(0);
            this.f9032i = httpsFilteringMode;
            this.f9033j = str;
            this.f9034k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsExclusionsViewModel.this.getHttpsFilteringManager().mo6586t4(this.f9032i, this.f9033j, this.f9034k);
        }
    }

    public HttpsExclusionsViewModel(HttpsFilteringManager httpsFilteringManager, Threading threading) {
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(threading, "threading");
        this.httpsFilteringManager = httpsFilteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("https-exclusions");
    }

    /* JADX INFO: renamed from: b */
    public final void m10562b(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new d(mode, rule));
    }

    /* JADX INFO: renamed from: c */
    public final void m10563c(HttpsFilteringMode mode, String rule, int index) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new e(mode, rule, index));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10564d(String domain) {
        Intrinsics3.m34267g(domain, "domain");
        int i10 = 0;
        for (int i11 = 0; i11 < domain.length(); i11++) {
            if (domain.charAt(i11) == '$') {
                i10++;
            }
        }
        if (i10 > 1) {
            return false;
        }
        if (i10 == 0) {
            return Patterns.DOMAIN_NAME.matcher(domain).matches();
        }
        String strM9035X0 = Strings2.m9035X0(domain, CoreConstants.DOLLAR, null, 2, null);
        String strM9019P0 = Strings2.m9019P0(domain, CoreConstants.DOLLAR, null, 2, null);
        return Patterns.DOMAIN_NAME.matcher(strM9035X0).matches() && (StringsJVM.m8988K(strM9019P0, "app=", false, 2, null) && !Strings2.m9016O(strM9019P0, CoreConstants.COMMA_CHAR, false, 2, null));
    }

    /* JADX INFO: renamed from: e */
    public final Configuration m10565e(HttpsFilteringMode mode) {
        HttpsFilteringState httpsFilteringStateMo6546B4 = this.httpsFilteringManager.mo6546B4();
        boolean httpsFilteringEnabled = httpsFilteringStateMo6546B4.getHttpsFilteringEnabled();
        boolean zM6683d = httpsFilteringStateMo6546B4.m6683d();
        int i10 = c.f8996a[mode.ordinal()];
        boolean z9 = false;
        if (i10 == 1) {
            HttpsFilteringMode httpsFilteringMode = HttpsFilteringMode.AllExceptDomainsFromList;
            List<PreparedRule> listM10569i = m10569i(_Collections.m28170D0(this.httpsFilteringManager.mo6577eb(), _Collections.m28202d1(this.httpsFilteringManager.mo6592w2())), mode);
            List<PreparedRule> listM10569i2 = m10569i(this.httpsFilteringManager.mo6551E(), mode);
            if (httpsFilteringEnabled && zM6683d) {
                z9 = true;
            }
            return new Configuration(httpsFilteringMode, listM10569i, listM10569i2, httpsFilteringEnabled, zM6683d, ViewColorStrategyExtensions.m13529j(z9));
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        HttpsFilteringMode httpsFilteringMode2 = HttpsFilteringMode.OnlyDomainsFromList;
        List<PreparedRule> listM10569i3 = m10569i(this.httpsFilteringManager.mo6573a8(), mode);
        if (httpsFilteringEnabled && zM6683d) {
            z9 = true;
        }
        return new Configuration(httpsFilteringMode2, listM10569i3, null, httpsFilteringEnabled, zM6683d, ViewColorStrategyExtensions.m13529j(z9), 4, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m10566f(HttpsFilteringMode mode, String oldRule, String newRule, boolean includeSubdomains) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(oldRule, "oldRule");
        Intrinsics3.m34267g(newRule, "newRule");
        this.singleThread.mo34931d(new f(mode, oldRule, newRule, includeSubdomains));
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m10567g() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final HttpsFilteringManager getHttpsFilteringManager() {
        return this.httpsFilteringManager;
    }

    /* JADX INFO: renamed from: i */
    public final List<PreparedRule> m10569i(List<String> rules, HttpsFilteringMode mode) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(rules, 10));
        for (String str : rules) {
            arrayList.add(new PreparedRule(str, this.httpsFilteringManager.mo6555H4(mode, str), !this.httpsFilteringManager.mo6567Ua(mode, str)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10570j(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new g(mode, rule)).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10571k(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new h(mode, rule)).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public final void m10572l(HttpsFilteringMode mode) {
        Intrinsics3.m34267g(mode, "mode");
        this.singleThread.mo34931d(new i(mode));
    }

    /* JADX INFO: renamed from: m */
    public final void m10573m(HttpsFilteringMode mode) {
        this.configurationHolder.m1367e(m10565e(mode));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: n */
    public final int m10574n(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        return ((Number) WorkExecutor2.m34992a(this.singleThread, new j(mode, rule)).m35048c()).intValue();
    }

    /* JADX INFO: renamed from: o */
    public final void m10575o(HttpsFilteringMode mode) {
        Intrinsics3.m34267g(mode, "mode");
        this.singleThread.mo34931d(new k(mode));
    }

    /* JADX INFO: renamed from: p */
    public final void m10576p(boolean enabled, HttpsFilteringMode mode) {
        Intrinsics3.m34267g(mode, "mode");
        this.singleThread.mo34931d(new l(enabled, mode));
    }

    /* JADX INFO: renamed from: q */
    public final void m10577q(HttpsFilteringMode httpsFilteringMode) {
        Intrinsics3.m34267g(httpsFilteringMode, "httpsFilteringMode");
        this.singleThread.mo34931d(new m(httpsFilteringMode));
    }

    /* JADX INFO: renamed from: r */
    public final void m10578r(HttpsFilteringMode mode, String rule, boolean enabled) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new n(mode, rule, enabled));
    }

    /* JADX INFO: renamed from: s */
    public final void m10579s(HttpsFilteringMode mode, String rule, boolean excludeSubdomains) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new o(mode, rule, excludeSubdomains));
    }

    /* JADX INFO: renamed from: S2.a$a, reason: from toString */
    /* JADX INFO: compiled from: HttpsExclusionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b \u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b\u0018\u0010%¨\u0006&"}, m34209d2 = {"LS2/a$a;", "", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "exclusionsMode", "", "LS2/a$b;", "rulesList", "customRulesList", "", "httpsFilteringEnabled", "httpsCertificateInstalled", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/util/List;Ljava/util/List;ZZLX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "c", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "b", "Ljava/util/List;", "f", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "Z", "e", "()Z", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final HttpsFilteringMode exclusionsMode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<PreparedRule> rulesList;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<PreparedRule> customRulesList;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean httpsFilteringEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean httpsCertificateInstalled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(HttpsFilteringMode exclusionsMode, List<PreparedRule> rulesList, List<PreparedRule> customRulesList, boolean z9, boolean z10, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(exclusionsMode, "exclusionsMode");
            Intrinsics3.m34267g(rulesList, "rulesList");
            Intrinsics3.m34267g(customRulesList, "customRulesList");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.exclusionsMode = exclusionsMode;
            this.rulesList = rulesList;
            this.customRulesList = customRulesList;
            this.httpsFilteringEnabled = z9;
            this.httpsCertificateInstalled = z10;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b */
        public final List<PreparedRule> m10581b() {
            return this.customRulesList;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final HttpsFilteringMode getExclusionsMode() {
            return this.exclusionsMode;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getHttpsCertificateInstalled() {
            return this.httpsCertificateInstalled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.exclusionsMode == configuration.exclusionsMode && Intrinsics3.m34262b(this.rulesList, configuration.rulesList) && Intrinsics3.m34262b(this.customRulesList, configuration.customRulesList) && this.httpsFilteringEnabled == configuration.httpsFilteringEnabled && this.httpsCertificateInstalled == configuration.httpsCertificateInstalled && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f */
        public final List<PreparedRule> m10585f() {
            return this.rulesList;
        }

        public int hashCode() {
            return (((((((((this.exclusionsMode.hashCode() * 31) + this.rulesList.hashCode()) * 31) + this.customRulesList.hashCode()) * 31) + Boolean.hashCode(this.httpsFilteringEnabled)) * 31) + Boolean.hashCode(this.httpsCertificateInstalled)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(exclusionsMode=" + this.exclusionsMode + ", rulesList=" + this.rulesList + ", customRulesList=" + this.customRulesList + ", httpsFilteringEnabled=" + this.httpsFilteringEnabled + ", httpsCertificateInstalled=" + this.httpsCertificateInstalled + ", colorStrategy=" + this.colorStrategy + ")";
        }

        public /* synthetic */ Configuration(HttpsFilteringMode httpsFilteringMode, List list, List list2, boolean z9, boolean z10, ColorStrategy colorStrategy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(httpsFilteringMode, list, (i10 & 4) != 0 ? Collections4.m28624m() : list2, z9, z10, colorStrategy);
        }
    }
}
