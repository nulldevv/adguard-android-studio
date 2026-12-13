package p142O1;

import android.app.Activity;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p203U2.StartupStep;
import p343g5.Navigation2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O1.c, reason: use source file name */
/* JADX INFO: compiled from: StartupRedirector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u0012\u0010\u000fJ\u001b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LO1/c;", "", "<init>", "()V", "Landroid/app/Activity;", "from", "LU2/a;", "step", "Landroid/os/Bundle;", "mainExtras", "Le7/E;", "f", "(Landroid/app/Activity;LU2/a;Landroid/os/Bundle;)V", "Ljava/lang/Class;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "e", "a", "b", "c", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class StartupRedirector {

    /* JADX INFO: renamed from: b */
    public static final Logger2 f7661b = LoggerFactory.f756a.m1215b(Reflection.m34216b(StartupRedirector.class));

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m9120g(StartupRedirector startupRedirector, Activity activity, StartupStep startupStep, Bundle bundle, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redirect");
        }
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        startupRedirector.m9122f(activity, startupStep, bundle);
    }

    /* JADX INFO: renamed from: a */
    public abstract Class<? extends Activity> mo9116a();

    /* JADX INFO: renamed from: b */
    public abstract Class<? extends Activity> mo9117b();

    /* JADX INFO: renamed from: d */
    public abstract Class<? extends Activity> mo9118d();

    /* JADX INFO: renamed from: e */
    public abstract Class<? extends Activity> mo9119e();

    /* JADX INFO: renamed from: f */
    public final void m9122f(Activity from, StartupStep step, Bundle mainExtras) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(step, "step");
        f7661b.info("Redirecting from " + Reflection.m34216b(from.getClass()).mo2019o() + " to the screen of the start-up step: " + step);
        if (Intrinsics3.m34262b(step, StartupStep.b.f10313a) || (step instanceof StartupStep.MigrationOutcome)) {
            Navigation2.m29032x(Navigation2.f32346a, from, mo9118d(), null, null, null, 0, 60, null);
        } else if (Intrinsics3.m34262b(step, StartupStep.d.f10315a)) {
            Navigation2.m29032x(Navigation2.f32346a, from, mo9119e(), null, null, null, 0, 60, null);
        } else if (Intrinsics3.m34262b(step, StartupStep.e.f10316a)) {
            Navigation2.m29032x(Navigation2.f32346a, from, mo9116a(), null, null, null, 0, 60, null);
        } else if (Intrinsics3.m34262b(step, StartupStep.a.f10312a)) {
            Navigation2.m29032x(Navigation2.f32346a, from, mo9117b(), m9121c(mainExtras), null, null, 0, 56, null);
        }
        from.finish();
    }

    /* JADX INFO: renamed from: c */
    public Bundle m9121c(Bundle mainExtras) {
        return mainExtras;
    }
}
