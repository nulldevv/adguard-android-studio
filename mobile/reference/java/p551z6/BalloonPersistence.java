package p551z6;

import android.content.Context;
import android.content.SharedPreferences;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z6.h, reason: use source file name */
/* JADX INFO: compiled from: BalloonPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m34209d2 = {"Lz6/h;", "", "<init>", "()V", "", Action.NAME_ATTRIBUTE, "", "counts", "", "g", "(Ljava/lang/String;I)Z", "Le7/E;", "f", "(Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)I", "e", "(Ljava/lang/String;I)V", "c", "a", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final class BalloonPersistence {

    /* JADX INFO: renamed from: a */
    public static volatile BalloonPersistence f42383a;

    /* JADX INFO: renamed from: b */
    public static SharedPreferences f42384b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z6.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BalloonPersistence.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lz6/h$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lz6/h;", "a", "(Landroid/content/Context;)Lz6/h;", "", Action.NAME_ATTRIBUTE, "b", "(Ljava/lang/String;)Ljava/lang/String;", "SHOWED_UP", "Ljava/lang/String;", "instance", "Lz6/h;", "Landroid/content/SharedPreferences;", "sharedPreferenceManager", "Landroid/content/SharedPreferences;", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
    public static final class Companion {
        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final BalloonPersistence m40738a(Context context) {
            Intrinsics3.m34267g(context, "context");
            BalloonPersistence balloonPersistence = BalloonPersistence.f42383a;
            if (balloonPersistence == null) {
                synchronized (this) {
                    balloonPersistence = BalloonPersistence.f42383a;
                    if (balloonPersistence == null) {
                        balloonPersistence = new BalloonPersistence();
                        BalloonPersistence.f42383a = balloonPersistence;
                        SharedPreferences sharedPreferences = context.getSharedPreferences("com.skydoves.balloon", 0);
                        Intrinsics3.m34266f(sharedPreferences, "context.getSharedPrefere…n\", Context.MODE_PRIVATE)");
                        BalloonPersistence.f42384b = sharedPreferences;
                    }
                }
            }
            return balloonPersistence;
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final String m40739b(String name) {
            Intrinsics3.m34267g(name, "name");
            return "SHOWED_UP" + name;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m40734d(String name) {
        SharedPreferences sharedPreferences = f42384b;
        if (sharedPreferences == null) {
            Intrinsics3.m34284x("sharedPreferenceManager");
        }
        return sharedPreferences.getInt(INSTANCE.m40739b(name), 0);
    }

    /* JADX INFO: renamed from: e */
    public final void m40735e(String name, int counts) {
        SharedPreferences sharedPreferences = f42384b;
        if (sharedPreferences == null) {
            Intrinsics3.m34284x("sharedPreferenceManager");
        }
        sharedPreferences.edit().putInt(INSTANCE.m40739b(name), counts).apply();
    }

    /* JADX INFO: renamed from: f */
    public final void m40736f(String name) {
        Intrinsics3.m34267g(name, "name");
        m40735e(name, m40734d(name) + 1);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m40737g(String name, int counts) {
        Intrinsics3.m34267g(name, "name");
        return m40734d(name) < counts;
    }
}
