package p309d4;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: d4.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractServiceCompanion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0017\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010%\u001a\u00020\u000f8\u0004X\u0084D¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001b\u0010$R\u001a\u0010&\u001a\u00020\u000f8\u0004X\u0084D¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b\u001e\u0010$¨\u0006'"}, m34209d2 = {"Ld4/a;", "Landroid/app/Service;", "V", "", "Lkotlin/reflect/KClass;", "serviceClass", "<init>", "(Lkotlin/reflect/KClass;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "e", "(Landroid/content/Context;)V", "h", "k", "", "action", "j", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;Landroid/content/Intent;)V", "g", "f", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "a", "Lkotlin/reflect/KClass;", "LC3/a;", "b", "LC3/a;", DateTokenConverter.CONVERTER_KEY, "()LC3/a;", "LOG", "Ljava/lang/String;", "()Ljava/lang/String;", "ACTION_START", "ACTION_STOP", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractServiceCompanion<V extends Service> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KClass<V> serviceClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AsyncLoggerDecorator LOG;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String ACTION_START;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String ACTION_STOP;

    public AbstractServiceCompanion(KClass<V> serviceClass) {
        Intrinsics3.m34267g(serviceClass, "serviceClass");
        this.serviceClass = serviceClass;
        this.LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(serviceClass));
        this.ACTION_START = "Start";
        this.ACTION_STOP = "Stop";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getACTION_START() {
        return this.ACTION_START;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getACTION_STOP() {
        return this.ACTION_STOP;
    }

    /* JADX INFO: renamed from: c */
    public final Intent m26381c(Context context, String action) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(action, "action");
        Intent action2 = new Intent(context, (Class<?>) JvmClassMapping.m37983b(this.serviceClass)).setAction(action);
        Intrinsics3.m34266f(action2, "setAction(...)");
        return action2;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final AsyncLoggerDecorator getLOG() {
        return this.LOG;
    }

    /* JADX INFO: renamed from: e */
    public void m26383e(Context context) {
        Intrinsics3.m34267g(context, "context");
        m26385g(context, this.ACTION_START);
    }

    /* JADX INFO: renamed from: f */
    public void m26384f(Context context, Intent intent) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(intent, "intent");
        try {
            context.startService(intent);
        } catch (Exception e10) {
            this.LOG.error("Error occurred while service starting", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m26385g(Context context, String action) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(action, "action");
        m26384f(context, m26381c(context, action));
    }

    /* JADX INFO: renamed from: h */
    public void m26386h(Context context) {
        Intrinsics3.m34267g(context, "context");
        m26388j(context, this.ACTION_START);
    }

    /* JADX INFO: renamed from: i */
    public void m26387i(Context context, Intent intent) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(intent, "intent");
        try {
            context.startForegroundService(intent);
        } catch (Exception e10) {
            this.LOG.error("Error occurred while service starting", e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m26388j(Context context, String action) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(action, "action");
        m26387i(context, m26381c(context, action));
    }

    /* JADX INFO: renamed from: k */
    public void mo16904k(Context context) {
        Intrinsics3.m34267g(context, "context");
        try {
            context.stopService(new Intent(context, (Class<?>) JvmClassMapping.m37983b(this.serviceClass)));
        } catch (Exception e10) {
            this.LOG.error("Error occurred while service stopping", e10);
        }
    }
}
