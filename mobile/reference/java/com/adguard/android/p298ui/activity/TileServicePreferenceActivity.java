package com.adguard.android.p298ui.activity;

import kotlin.Logger2;
import kotlin.LoggerFactory;
import p132N1.RoutingActivity;
import p262a1.SettingsManager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TileServicePreferenceActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/activity/TileServicePreferenceActivity;", "LN1/t;", "<init>", "()V", "Le7/E;", "N", "La1/a;", "v", "Le7/g;", "O", "()La1/a;", "settingsManager", "w", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TileServicePreferenceActivity extends RoutingActivity {

    /* JADX INFO: renamed from: x */
    public static final Logger2 f16289x = LoggerFactory.f756a.m1215b(Reflection.m34216b(TileServicePreferenceActivity.class));

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.TileServicePreferenceActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4613b extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16291e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4613b(String str) {
            super(0);
            this.f16291e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f16291e);
        }
    }

    public TileServicePreferenceActivity() {
        super("tile-routing-activity");
        DI di = DI.f41138a;
        this.settingsManager = LazyJVM.m27662b(new C4613b(null));
    }

    /* JADX INFO: renamed from: O */
    private final SettingsManager m17375O() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        if (m17375O().mo14294r7()) {
            Navigation2.m29032x(Navigation2.f32346a, this, MainActivity.class, null, null, null, 0, 60, null);
        } else {
            f16289x.info("The application is not configured, navigate to splash activity");
            Navigation2.m29032x(Navigation2.f32346a, this, SplashActivity.class, null, null, null, 0, 60, null);
        }
        finish();
    }
}
