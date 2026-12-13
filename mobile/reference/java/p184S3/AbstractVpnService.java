package p184S3;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.VpnService;
import androidx.annotation.CallSuper;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S3.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractVpnService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\fH$¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"LS3/a;", "Landroid/net/VpnService;", "<init>", "()V", "Le7/E;", "onCreate", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/content/Intent;", "intent", "", "onUnbind", "(Landroid/content/Intent;)Z", "onRebind", "(Landroid/content/Intent;)V", "", "level", "onTrimMemory", "(I)V", "onRevoke", "onDestroy", "b", "revokeBySystem", "c", "(Z)V", "LC3/a;", "e", "LC3/a;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractVpnService extends VpnService {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AbstractVpnService.class)));

    /* JADX INFO: renamed from: b */
    public final boolean m10775b(Intent intent) {
        if (intent != null) {
            return false;
        }
        this.LOG.warn("Received a null intent, doing nothing");
        stopSelf();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo10776c(boolean revokeBySystem);

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics3.m34267g(newConfig, "newConfig");
        this.LOG.debug("On configuration changed to " + newConfig);
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.app.Service
    @CallSuper
    public void onCreate() {
        this.LOG.info("Creating the VpnService instance");
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.LOG.info("The VPN service was destroyed");
        mo10776c(true);
        super.onDestroy();
        this.LOG.info("Finished destroying the VPN service");
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        this.LOG.debug("On rebind to " + intent);
        super.onRebind(intent);
    }

    @Override // android.net.VpnService
    public void onRevoke() {
        this.LOG.info("Revoking the VPN service");
        mo10776c(true);
        super.onRevoke();
        this.LOG.info("Finished revoking the VPN service");
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        this.LOG.debug("On trim memory to " + level);
        super.onTrimMemory(level);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.LOG.debug("On unbind from " + intent);
        return super.onUnbind(intent);
    }
}
