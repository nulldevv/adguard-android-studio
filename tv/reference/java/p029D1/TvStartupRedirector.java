package p029D1;

import android.app.Activity;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p269ui.activity.p270tv.TvAuthActivity;
import com.adguard.android.p269ui.activity.p270tv.TvMainActivity;
import com.adguard.android.p269ui.activity.p270tv.TvMigrationSplashActivity;
import com.adguard.android.p269ui.activity.p270tv.TvOnboardingActivity;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: D1.d, reason: use source file name */
/* JADX INFO: compiled from: TvStartupRedirector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0007J\u001b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LD1/d;", "LD1/b;", "<init>", "()V", "Ljava/lang/Class;", "Landroid/app/Activity;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "e", "a", "b", "Landroid/os/Bundle;", "mainExtras", "c", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvStartupRedirector extends StartupRedirector {
    @Override // p029D1.StartupRedirector
    /* JADX INFO: renamed from: a */
    public Class<? extends Activity> mo749a() {
        return TvAuthActivity.class;
    }

    @Override // p029D1.StartupRedirector
    /* JADX INFO: renamed from: b */
    public Class<? extends Activity> mo750b() {
        return TvMainActivity.class;
    }

    @Override // p029D1.StartupRedirector
    /* JADX INFO: renamed from: c */
    public Bundle mo751c(Bundle mainExtras) {
        return null;
    }

    @Override // p029D1.StartupRedirector
    /* JADX INFO: renamed from: d */
    public Class<? extends Activity> mo752d() {
        return TvMigrationSplashActivity.class;
    }

    @Override // p029D1.StartupRedirector
    /* JADX INFO: renamed from: e */
    public Class<? extends Activity> mo753e() {
        return TvOnboardingActivity.class;
    }
}
