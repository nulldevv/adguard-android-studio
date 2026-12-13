package p029D1;

import android.app.Activity;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p227Z1.StartupStep;
import p263c4.Navigation2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D1.b, reason: use source file name */
/* JADX INFO: compiled from: StartupRedirector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH$¢\u0006\u0004\b\u0012\u0010\u000fJ\u001b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LD1/b;", "", "<init>", "()V", "Landroid/app/Activity;", "from", "LZ1/a;", "step", "Landroid/os/Bundle;", "mainExtras", "Lm6/E;", "f", "(Landroid/app/Activity;LZ1/a;Landroid/os/Bundle;)V", "Ljava/lang/Class;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "e", "a", "b", "c", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class StartupRedirector {

    /* JADX INFO: renamed from: b */
    public static final Logger2 f596b = LoggerFactory.f1319a.m1582b(Reflection.m19809b(StartupRedirector.class));

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m748g(StartupRedirector startupRedirector, Activity activity, StartupStep startupStep, Bundle bundle, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redirect");
        }
        if ((i9 & 4) != 0) {
            bundle = null;
        }
        startupRedirector.m754f(activity, startupStep, bundle);
    }

    /* JADX INFO: renamed from: a */
    public abstract Class<? extends Activity> mo749a();

    /* JADX INFO: renamed from: b */
    public abstract Class<? extends Activity> mo750b();

    /* JADX INFO: renamed from: d */
    public abstract Class<? extends Activity> mo752d();

    /* JADX INFO: renamed from: e */
    public abstract Class<? extends Activity> mo753e();

    /* JADX INFO: renamed from: f */
    public final void m754f(Activity from, StartupStep step, Bundle mainExtras) {
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(step, "step");
        f596b.info("Redirecting from " + Reflection.m19809b(from.getClass()).mo3863o() + " to the screen of the start-up step: " + step);
        if (Intrinsics.m19854a(step, StartupStep.b.f6686a) || (step instanceof StartupStep.MigrationOutcome)) {
            Navigation2.m10260i(Navigation2.f8517a, from, mo752d(), null, null, null, 0, 60, null);
        } else if (Intrinsics.m19854a(step, StartupStep.d.f6688a)) {
            Navigation2.m10260i(Navigation2.f8517a, from, mo753e(), null, null, null, 0, 60, null);
        } else if (Intrinsics.m19854a(step, StartupStep.e.f6689a)) {
            Navigation2.m10260i(Navigation2.f8517a, from, mo749a(), null, null, null, 0, 60, null);
        } else if (Intrinsics.m19854a(step, StartupStep.a.f6685a)) {
            Navigation2.m10260i(Navigation2.f8517a, from, mo750b(), mo751c(mainExtras), null, null, 0, 56, null);
        }
        from.finish();
    }

    /* JADX INFO: renamed from: c */
    public Bundle mo751c(Bundle mainExtras) {
        return mainExtras;
    }
}
