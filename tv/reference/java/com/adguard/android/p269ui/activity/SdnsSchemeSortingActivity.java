package com.adguard.android.p269ui.activity;

import android.net.Uri;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import p016B6.InterfaceC0107a;
import p020C1.RoutingActivity;
import p146Q1.DeepLinkAction;
import p146Q1.DeepLinkDispatcher;
import p146Q1.DeepLinkHandler;
import p181U0.SettingsManager;
import p197V7.StringsJVM;
import p263c4.Navigation2;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SdnsSchemeSortingActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;", "LC1/g;", "<init>", "()V", "Lm6/E;", "J", "F", "I", "LU0/a;", "v", "Lm6/g;", "H", "()LU0/a;", "settingsManager", "LQ1/f;", "w", "G", "()LQ1/f;", "deepLinkHandler", "x", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SdnsSchemeSortingActivity extends RoutingActivity {

    /* JADX INFO: renamed from: y */
    public static final AsyncLoggerDecorator f9668y = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(SdnsSchemeSortingActivity.class)));

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5 deepLinkHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.SdnsSchemeSortingActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3708b extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9671e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3708b(String str) {
            super(0);
            this.f9671e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9671e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.SdnsSchemeSortingActivity$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3709c extends Lambda implements InterfaceC0107a<DeepLinkHandler> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9672e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3709c(String str) {
            super(0);
            this.f9672e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Q1.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final DeepLinkHandler invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DeepLinkHandler.class), this.f9672e);
        }
    }

    public SdnsSchemeSortingActivity() {
        super("sdns-scheme-routing-activity");
        DI di = DI.f21784a;
        this.settingsManager = LazyJVM.m21605a(new C3708b(null));
        this.deepLinkHandler = LazyJVM.m21605a(new C3709c(null));
    }

    /* JADX INFO: renamed from: G */
    private final DeepLinkHandler m11020G() {
        return (DeepLinkHandler) this.deepLinkHandler.getValue();
    }

    /* JADX INFO: renamed from: H */
    private final SettingsManager m11021H() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: J */
    private final void m11022J() {
        f9668y.warn("Onboarding don't shown, navigate to splash activity");
        Navigation2.m10260i(Navigation2.f8517a, this, SplashActivity.class, null, null, getIntent().getData(), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, 8, null);
    }

    @Override // p463v3.RoutingActivity2
    /* JADX INFO: renamed from: F */
    public void mo10976F() {
        m11023I();
        finish();
    }

    /* JADX INFO: renamed from: I */
    public final void m11023I() {
        Uri data = getIntent().getData();
        if (data == null) {
            return;
        }
        if (!m11021H().mo6449e1()) {
            m11022J();
            return;
        }
        String string = data.toString();
        Intrinsics.m19858e(string, "toString(...)");
        if (StringsJVM.m7132I(string, "sdns://", true)) {
            DeepLinkDispatcher.m5364a(m11020G(), this, new DeepLinkAction.AddDnsServerStamp(string), data, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, f9668y);
            return;
        }
        f9668y.warn("Unknown data type received via intent: " + string);
    }
}
