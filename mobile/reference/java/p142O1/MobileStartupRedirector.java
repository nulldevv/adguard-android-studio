package p142O1;

import android.app.Activity;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.activity.MigrationSplashActivity;
import com.adguard.android.p298ui.activity.OnboardingActivity;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: O1.b, reason: use source file name */
/* JADX INFO: compiled from: MobileStartupRedirector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0007¨\u0006\u000b"}, m34209d2 = {"LO1/b;", "LO1/c;", "<init>", "()V", "Ljava/lang/Class;", "Landroid/app/Activity;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "e", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MobileStartupRedirector extends StartupRedirector {
    @Override // p142O1.StartupRedirector
    /* JADX INFO: renamed from: a */
    public Class<? extends Activity> mo9116a() {
        return MainActivity.class;
    }

    @Override // p142O1.StartupRedirector
    /* JADX INFO: renamed from: b */
    public Class<? extends Activity> mo9117b() {
        return MainActivity.class;
    }

    @Override // p142O1.StartupRedirector
    /* JADX INFO: renamed from: d */
    public Class<? extends Activity> mo9118d() {
        return MigrationSplashActivity.class;
    }

    @Override // p142O1.StartupRedirector
    /* JADX INFO: renamed from: e */
    public Class<? extends Activity> mo9119e() {
        return OnboardingActivity.class;
    }
}
