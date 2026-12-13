package com.adguard.android.management;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.File;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p002A1.SupportFeedbackStorage;
import p032D1.Configurations;
import p032D1.Links;
import p056F5.Localization;
import p110L.Category;
import p164Q3.HttpClient;
import p164Q3.HttpRequestBuilder;
import p164Q3.HttpResponse;
import p262a1.SettingsManager;
import p323e7.Unit;
import p334f7.Sets2;
import p334f7._Collections;
import p407m3.Bus;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p448q0.LogDataManager;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SupportManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 <2\u00020\u0001:\u0003\"?&BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00106R(\u0010;\u001a\u0004\u0018\u00010\u00182\b\u00107\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00108\"\u0004\b9\u0010:R(\u0010>\u001a\u0004\u0018\u00010\u00182\b\u00107\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00108\"\u0004\b=\u0010:¨\u0006@"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LD1/h;", "links", "LA1/g;", "supportFeedback", "La1/a;", "settingsManager", "Lq0/a;", "logDataManager", "LD1/a;", "configurations", "LF5/f;", "localization", "Lm3/e;", "bus", "LQ3/a;", "httpClient", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LD1/h;LA1/g;La1/a;Lq0/a;LD1/a;LF5/f;Lm3/e;LQ3/a;Lm3/N;)V", "", NotificationCompat.CATEGORY_EMAIL, "message", "", "sendDebugInfo", "Lcom/adguard/android/management/SupportManager$FeedbackType;", "feedbackType", "Le7/E;", "l", "(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V", "a", "Landroid/content/Context;", "j", "()Landroid/content/Context;", "b", "LD1/h;", "c", "LA1/g;", DateTokenConverter.CONVERTER_KEY, "La1/a;", "e", "Lq0/a;", "f", "LD1/a;", "g", "LF5/f;", "h", "Lm3/e;", IntegerTokenConverter.CONVERTER_KEY, "LQ3/a;", "Lm3/N;", "value", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "bugReport", "k", "n", "featureRequest", "FeedbackType", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SupportManager {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f15509l = LoggerFactory.f756a.m1215b(Reflection.m34216b(SupportManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SupportFeedbackStorage supportFeedback;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final LogDataManager logDataManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: compiled from: SupportManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager$FeedbackType;", "", "Lx5/e;", "", "code", "", "type", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getCode", "()I", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "BugReport", "FeatureRequest", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum FeedbackType implements Countable {
        BugReport(0, "BUG_REPORT"),
        FeatureRequest(1, "FEATURE_REQUEST");

        private final int code;
        private final String type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager$FeedbackType$Companion;", "Lx5/e$a;", "Lcom/adguard/android/management/SupportManager$FeedbackType;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion extends Countable.a<FeedbackType> {

            /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$FeedbackType$Companion$a */
            /* JADX INFO: compiled from: SupportManager.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C4370a extends FunctionReferenceImpl implements InterfaceC10177a<FeedbackType[]> {

                /* JADX INFO: renamed from: e */
                public static final C4370a f15520e = new C4370a();

                public C4370a() {
                    super(0, FeedbackType.class, "values", "values()[Lcom/adguard/android/management/SupportManager$FeedbackType;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final FeedbackType[] invoke() {
                    return FeedbackType.values();
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(C4370a.f15520e);
            }
        }

        FeedbackType(int i10, String str) {
            this.code = i10;
            this.type = str;
        }

        public static EnumEntries<FeedbackType> getEntries() {
            return $ENTRIES;
        }

        @Override // p530x5.Countable
        public int getCode() {
            return this.code;
        }

        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b */
    /* JADX INFO: compiled from: SupportManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager$b;", "", "a", "b", "c", "Lcom/adguard/android/management/SupportManager$b$a;", "Lcom/adguard/android/management/SupportManager$b$b;", "Lcom/adguard/android/management/SupportManager$b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC4372b {

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b$a */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager$b$a;", "Lcom/adguard/android/management/SupportManager$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements InterfaceC4372b {

            /* JADX INFO: renamed from: a */
            public static final a f15521a = new a();
        }

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b$b */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager$b$b;", "Lcom/adguard/android/management/SupportManager$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements InterfaceC4372b {

            /* JADX INFO: renamed from: a */
            public static final b f15522a = new b();
        }

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b$c */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/management/SupportManager$b$c;", "Lcom/adguard/android/management/SupportManager$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements InterfaceC4372b {

            /* JADX INFO: renamed from: a */
            public static final c f15523a = new c();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$c */
    /* JADX INFO: compiled from: SupportManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4373c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f15525i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<LogDataManager.h> f15526j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f15527k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ FeedbackType f15528l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f15529m;

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$c$a */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<HttpRequestBuilder, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SupportManager f15530e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f15531i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FeedbackType f15532j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f15533k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ File f15534l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SupportManager supportManager, String str, FeedbackType feedbackType, String str2, File file) {
                super(1);
                this.f15530e = supportManager;
                this.f15531i = str;
                this.f15532j = feedbackType;
                this.f15533k = str2;
                this.f15534l = file;
            }

            /* JADX INFO: renamed from: a */
            public final void m16457a(HttpRequestBuilder post) {
                Intrinsics3.m34267g(post, "$this$post");
                post.m10192e(this.f15530e.links.mo1635Y());
                post.m10194g("applicationId", this.f15530e.settingsManager.mo14248I4());
                post.m10194g("version", this.f15530e.configurations.getVersionTitle());
                post.m10194g(NotificationCompat.CATEGORY_EMAIL, this.f15531i);
                post.m10194g("language", this.f15530e.localization.m3187a().m3185c());
                post.m10194g("subject", this.f15532j.getType());
                post.m10194g("description", this.f15533k);
                File file = this.f15534l;
                if (file != null) {
                    String name = file.getName();
                    Intrinsics3.m34266f(name, "getName(...)");
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
                    post.m10193f("app_logs", name, absolutePath);
                }
                post.m10191d();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
                m16457a(httpRequestBuilder);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$c$b */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15535a;

            static {
                int[] iArr = new int[FeedbackType.values().length];
                try {
                    iArr[FeedbackType.FeatureRequest.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FeedbackType.BugReport.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15535a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4373c(boolean z9, Set<? extends LogDataManager.h> set, String str, FeedbackType feedbackType, String str2) {
            super(0);
            this.f15525i = z9;
            this.f15526j = set;
            this.f15527k = str;
            this.f15528l = feedbackType;
            this.f15529m = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            File fileM37340i = SupportManager.this.logDataManager.m37340i(SupportManager.this.getContext(), this.f15525i ? "logs_and_settings" : "settings", this.f15526j);
            try {
                SupportManager.f15509l.info("Sending support message");
                HttpResponse httpResponseMo10158b = SupportManager.this.httpClient.mo10158b(SupportManager.this.links.mo1654k(), new a(SupportManager.this, this.f15527k, this.f15528l, this.f15529m, fileM37340i));
                FeedbackType feedbackType = this.f15528l;
                SupportManager supportManager = SupportManager.this;
                int i10 = b.f15535a[feedbackType.ordinal()];
                if (i10 == 1) {
                    supportManager.m16455n(null);
                } else if (i10 == 2) {
                    supportManager.m16454m(null);
                }
                SupportManager.f15509l.debug("Response code of sending support message is: " + httpResponseMo10158b.getStatusCode());
                int statusCode = httpResponseMo10158b.getStatusCode();
                if (statusCode == 200) {
                    supportManager.bus.mo35001a(Reflection.m34216b(InterfaceC4372b.class), InterfaceC4372b.c.f15523a);
                } else if (statusCode != 413) {
                    supportManager.bus.mo35001a(Reflection.m34216b(InterfaceC4372b.class), InterfaceC4372b.b.f15522a);
                } else {
                    supportManager.bus.mo35001a(Reflection.m34216b(InterfaceC4372b.class), InterfaceC4372b.a.f15521a);
                }
            } catch (Exception e10) {
                SupportManager.f15509l.error("Error requesting login", e10);
                SupportManager.this.bus.mo35001a(Reflection.m34216b(InterfaceC4372b.b.class), InterfaceC4372b.b.f15522a);
            } finally {
                if (fileM37340i != null) {
                    fileM37340i.delete();
                }
            }
        }
    }

    public SupportManager(Context context, Links links, SupportFeedbackStorage supportFeedback, SettingsManager settingsManager, LogDataManager logDataManager, Configurations configurations, Localization localization, Bus bus, HttpClient httpClient, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(supportFeedback, "supportFeedback");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(logDataManager, "logDataManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.links = links;
        this.supportFeedback = supportFeedback;
        this.settingsManager = settingsManager;
        this.logDataManager = logDataManager;
        this.configurations = configurations;
        this.localization = localization;
        this.bus = bus;
        this.httpClient = httpClient;
        this.threading = threading;
    }

    /* JADX INFO: renamed from: i */
    public final String m16450i() {
        return this.supportFeedback.getBugReport();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: k */
    public final String m16452k() {
        return this.supportFeedback.getFeatureRequest();
    }

    /* JADX INFO: renamed from: l */
    public final void m16453l(String email, String message, boolean sendDebugInfo, FeedbackType feedbackType) {
        Intrinsics3.m34267g(email, "email");
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(feedbackType, "feedbackType");
        Set setM28202d1 = _Collections.m28202d1(_Collections.m28171E0(_Collections.m28171E0(_Collections.m28194Z0(Category.getEntries()), Category.Filters), Category.LicenseInfo));
        this.threading.getBackground().mo34931d(new C4373c(sendDebugInfo, sendDebugInfo ? Sets2.m28326i(LogDataManager.h.e.f39209a, LogDataManager.h.i.f39213a, LogDataManager.h.C11676h.f39212a, LogDataManager.h.d.f39208a, LogDataManager.h.a.f39205a, new LogDataManager.h.g(setM28202d1)) : Sets2.m28326i(LogDataManager.h.i.f39213a, new LogDataManager.h.g(setM28202d1)), email, feedbackType, message));
    }

    /* JADX INFO: renamed from: m */
    public final void m16454m(String str) {
        this.supportFeedback.mo90d(str);
    }

    /* JADX INFO: renamed from: n */
    public final void m16455n(String str) {
        this.supportFeedback.mo89c(str);
    }
}
