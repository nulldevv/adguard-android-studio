package com.adguard.android.management;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.File;
import java.util.Set;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p081J.Category;
import p174T2.HttpClient;
import p174T2.HttpRequestBuilder;
import p174T2.HttpResponse;
import p181U0.SettingsManager;
import p360l0.LogDataManager;
import p376m6.Unit;
import p386n6.Sets2;
import p386n6._Collections;
import p401p1.SupportFeedbackStorage;
import p402p2.Bus;
import p402p2.Threading;
import p431s1.Configurations;
import p431s1.Links;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SupportManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 92\u00020\u0001:\u0003\"?&BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00104R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00105R(\u0010;\u001a\u0004\u0018\u00010\u00182\b\u00106\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010>\u001a\u0004\u0018\u00010\u00182\b\u00106\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00108\"\u0004\b=\u0010:¨\u0006@"}, m19802d2 = {"Lcom/adguard/android/management/SupportManager;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ls1/h;", "links", "Lp1/g;", "supportFeedback", "LU0/a;", "settingsManager", "Ll0/a;", "logDataManager", "Ls1/a;", "configurations", "LB4/f;", "localization", "Lp2/e;", "bus", "LT2/a;", "httpClient", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Ls1/h;Lp1/g;LU0/a;Ll0/a;Ls1/a;LB4/f;Lp2/e;LT2/a;Lp2/M;)V", "", NotificationCompat.CATEGORY_EMAIL, "message", "", "sendDebugInfo", "Lcom/adguard/android/management/SupportManager$FeedbackType;", "feedbackType", "Lm6/E;", "j", "(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V", "a", "Landroid/content/Context;", IntegerTokenConverter.CONVERTER_KEY, "()Landroid/content/Context;", "b", "Ls1/h;", "c", "Lp1/g;", DateTokenConverter.CONVERTER_KEY, "LU0/a;", "e", "Ll0/a;", "f", "Ls1/a;", "g", "LB4/f;", "h", "Lp2/e;", "LT2/a;", "Lp2/M;", "value", "getBugReport", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "bugReport", "getFeatureRequest", "l", "featureRequest", "FeedbackType", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SupportManager {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f9196l = LoggerFactory.f1319a.m1582b(Reflection.m19809b(SupportManager.class));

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
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m19802d2 = {"Lcom/adguard/android/management/SupportManager$FeedbackType;", "", "Lt4/e;", "", "code", "", "type", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getCode", "()I", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "BugReport", "FeatureRequest", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum FeedbackType implements Countable {
        BugReport(0, "BUG_REPORT"),
        FeatureRequest(1, "FEATURE_REQUEST");

        private final int code;
        private final String type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        FeedbackType(int i9, String str) {
            this.code = i9;
            this.type = str;
        }

        public static EnumEntries<FeedbackType> getEntries() {
            return $ENTRIES;
        }

        @Override // p444t4.Countable
        public int getCode() {
            return this.code;
        }

        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b */
    /* JADX INFO: compiled from: SupportManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lcom/adguard/android/management/SupportManager$b;", "", "a", "b", "c", "Lcom/adguard/android/management/SupportManager$b$a;", "Lcom/adguard/android/management/SupportManager$b$b;", "Lcom/adguard/android/management/SupportManager$b$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface InterfaceC3558b {

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b$a */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/management/SupportManager$b$a;", "Lcom/adguard/android/management/SupportManager$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements InterfaceC3558b {

            /* JADX INFO: renamed from: a */
            public static final a f9208a = new a();
        }

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b$b */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/management/SupportManager$b$b;", "Lcom/adguard/android/management/SupportManager$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements InterfaceC3558b {

            /* JADX INFO: renamed from: a */
            public static final b f9209a = new b();
        }

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$b$c */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/management/SupportManager$b$c;", "Lcom/adguard/android/management/SupportManager$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c implements InterfaceC3558b {

            /* JADX INFO: renamed from: a */
            public static final c f9210a = new c();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$c */
    /* JADX INFO: compiled from: SupportManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3559c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f9212i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<LogDataManager.e> f9213j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f9214k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ FeedbackType f9215l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f9216m;

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$c$a */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<HttpRequestBuilder, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SupportManager f9217e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f9218i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FeedbackType f9219j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f9220k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ File f9221l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SupportManager supportManager, String str, FeedbackType feedbackType, String str2, File file) {
                super(1);
                this.f9217e = supportManager;
                this.f9218i = str;
                this.f9219j = feedbackType;
                this.f9220k = str2;
                this.f9221l = file;
            }

            /* JADX INFO: renamed from: a */
            public final void m10469a(HttpRequestBuilder post) {
                Intrinsics.m19859f(post, "$this$post");
                post.m6255e(this.f9217e.links.mo15055C());
                post.m6257g("applicationId", this.f9217e.settingsManager.mo6427A0());
                post.m6257g("version", this.f9217e.configurations.getVersionTitle());
                post.m6257g(NotificationCompat.CATEGORY_EMAIL, this.f9218i);
                post.m6257g("language", this.f9217e.localization.m369a().m368c());
                post.m6257g("subject", this.f9219j.getType());
                post.m6257g("description", this.f9220k);
                File file = this.f9221l;
                if (file != null) {
                    String name = file.getName();
                    Intrinsics.m19858e(name, "getName(...)");
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
                    post.m6256f("app_logs", name, absolutePath);
                }
                post.m6254d();
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
                m10469a(httpRequestBuilder);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.SupportManager$c$b */
        /* JADX INFO: compiled from: SupportManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9222a;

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
                f9222a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3559c(boolean z9, Set<? extends LogDataManager.e> set, String str, FeedbackType feedbackType, String str2) {
            super(0);
            this.f9212i = z9;
            this.f9213j = set;
            this.f9214k = str;
            this.f9215l = feedbackType;
            this.f9216m = str2;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            File fileM19883e = SupportManager.this.logDataManager.m19883e(SupportManager.this.getContext(), this.f9212i ? "logs_and_settings" : "settings", this.f9213j);
            try {
                SupportManager.f9196l.info("Sending support message");
                HttpResponse httpResponseMo6221b = SupportManager.this.httpClient.mo6221b(SupportManager.this.links.mo15064e(), new a(SupportManager.this, this.f9214k, this.f9215l, this.f9216m, fileM19883e));
                FeedbackType feedbackType = this.f9215l;
                SupportManager supportManager = SupportManager.this;
                int i9 = b.f9222a[feedbackType.ordinal()];
                if (i9 == 1) {
                    supportManager.m10467l(null);
                } else if (i9 == 2) {
                    supportManager.m10466k(null);
                }
                SupportManager.f9196l.debug("Response code of sending support message is: " + httpResponseMo6221b.getStatusCode());
                int statusCode = httpResponseMo6221b.getStatusCode();
                if (statusCode == 200) {
                    supportManager.bus.mo23020b(Reflection.m19809b(InterfaceC3558b.class), InterfaceC3558b.c.f9210a);
                } else if (statusCode != 413) {
                    supportManager.bus.mo23020b(Reflection.m19809b(InterfaceC3558b.class), InterfaceC3558b.b.f9209a);
                } else {
                    supportManager.bus.mo23020b(Reflection.m19809b(InterfaceC3558b.class), InterfaceC3558b.a.f9208a);
                }
            } catch (Exception e9) {
                SupportManager.f9196l.error("Error requesting login", e9);
                SupportManager.this.bus.mo23020b(Reflection.m19809b(InterfaceC3558b.b.class), InterfaceC3558b.b.f9209a);
            } finally {
                if (fileM19883e != null) {
                    fileM19883e.delete();
                }
            }
        }
    }

    public SupportManager(Context context, Links links, SupportFeedbackStorage supportFeedback, SettingsManager settingsManager, LogDataManager logDataManager, Configurations configurations, Localization localization, Bus bus, HttpClient httpClient, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(supportFeedback, "supportFeedback");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(logDataManager, "logDataManager");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(threading, "threading");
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

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: j */
    public final void m10465j(String email, String message, boolean sendDebugInfo, FeedbackType feedbackType) {
        Intrinsics.m19859f(email, "email");
        Intrinsics.m19859f(message, "message");
        Intrinsics.m19859f(feedbackType, "feedbackType");
        Set setM21910d1 = _Collections.m21910d1(_Collections.m21879E0(_Collections.m21879E0(_Collections.m21902Z0(Category.getEntries()), Category.Filters), Category.LicenseInfo));
        this.threading.getBackground().mo22949a(new C3559c(sendDebugInfo, sendDebugInfo ? Sets2.m22034i(LogDataManager.e.C7821e.f16807a, LogDataManager.e.i.f16811a, LogDataManager.e.h.f16810a, LogDataManager.e.d.f16806a, LogDataManager.e.a.f16803a, new LogDataManager.e.g(setM21910d1)) : Sets2.m22034i(LogDataManager.e.i.f16811a, new LogDataManager.e.g(setM21910d1)), email, feedbackType, message));
    }

    /* JADX INFO: renamed from: k */
    public final void m10466k(String str) {
        this.supportFeedback.mo22944b(str);
    }

    /* JADX INFO: renamed from: l */
    public final void m10467l(String str) {
        this.supportFeedback.mo22943a(str);
    }
}
