package com.adguard.android.p298ui.activity;

import android.net.Uri;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p132N1.RoutingActivity;
import p139N8.StringsJVM;
import p262a1.SettingsManager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p537y2.DeepLinkAction;
import p537y2.DeepLinkDispatcher;
import p537y2.DeepLinkHandler;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SdnsSchemeSortingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/activity/SdnsSchemeSortingActivity;", "LN1/t;", "<init>", "()V", "Le7/E;", "Q", "R", "N", "La1/a;", "v", "Le7/g;", "P", "()La1/a;", "settingsManager", "Ly2/f;", "w", "O", "()Ly2/f;", "deepLinkHandler", "x", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SdnsSchemeSortingActivity extends RoutingActivity {

    /* JADX INFO: renamed from: y */
    public static final AsyncLoggerDecorator f16281y = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(SdnsSchemeSortingActivity.class)));

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5 deepLinkHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.SdnsSchemeSortingActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4610b extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16284e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4610b(String str) {
            super(0);
            this.f16284e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f16284e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.SdnsSchemeSortingActivity$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4611c extends Lambda implements InterfaceC10177a<DeepLinkHandler> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16285e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4611c(String str) {
            super(0);
            this.f16285e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y2.f] */
        @Override // p488t7.InterfaceC10177a
        public final DeepLinkHandler invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DeepLinkHandler.class), this.f16285e);
        }
    }

    public SdnsSchemeSortingActivity() {
        super("sdns-scheme-routing-activity");
        DI di = DI.f41138a;
        this.settingsManager = LazyJVM.m27662b(new C4610b(null));
        this.deepLinkHandler = LazyJVM.m27662b(new C4611c(null));
    }

    /* JADX INFO: renamed from: O */
    private final DeepLinkHandler m17370O() {
        return (DeepLinkHandler) this.deepLinkHandler.getValue();
    }

    /* JADX INFO: renamed from: P */
    private final SettingsManager m17371P() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: Q */
    private final void m17372Q() {
        Uri data = getIntent().getData();
        if (data == null) {
            return;
        }
        if (!m17371P().mo14294r7()) {
            m17373R();
            return;
        }
        String string = data.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        if (StringsJVM.m8986I(string, "sdns://", true)) {
            DeepLinkDispatcher.m40355a(m17370O(), this, new DeepLinkAction.AddDnsServerStamp(string), data, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, f16281y);
            return;
        }
        f16281y.warn("Unknown data type received via intent: " + string);
    }

    /* JADX INFO: renamed from: R */
    private final void m17373R() {
        f16281y.warn("Onboarding don't shown, navigate to splash activity");
        Navigation2.m29032x(Navigation2.f32346a, this, SplashActivity.class, null, null, getIntent().getData(), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, 8, null);
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        m17372Q();
        finish();
    }
}
