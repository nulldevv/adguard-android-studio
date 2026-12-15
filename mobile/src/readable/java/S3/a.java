package S3;

import C3.q;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.VpnService;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.p;

/** AbstractVpnService.kt */
@kotlin.Metadata(
    d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017\u00a2\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0004\u00a2\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\fH$\u00a2\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u00a8\u0006\u001f"},
    d2 = {"LS3/a;", "Landroid/net/VpnService;", "<init>", "()V", "Le7/E;", "onCreate", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/content/Intent;", "intent", "", "onUnbind", "(Landroid/content/Intent;)Z", "onRebind", "(Landroid/content/Intent;)V", "", "level", "onTrimMemory", "(I)V", "onRevoke", "onDestroy", "b", "revokeBySystem", "c", "(Z)V", "LC3/a;", "e", "LC3/a;", "LOG", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class a extends VpnService {
    public final C3.a e = new C3.a(q.a.b(H.b(a.class)));

    public final boolean b(Intent intent) {
        if (intent == null) {
            this.e.warn("Received a null intent, doing nothing");
            this.stopSelf();
            return true;
        } else {
            return false;
        }
    }

    public abstract void c(boolean revokeBySystem);

    public void onConfigurationChanged(Configuration newConfig) {
        p.g(newConfig, "newConfig");
        C3.a value = this.e;
        StringBuilder builder = new StringBuilder();
        builder.append("On configuration changed to ");
        builder.append(newConfig);
        value.debug(builder.toString());
        super.onConfigurationChanged(newConfig);
    }

    public void onCreate() {
        this.e.info("Creating the VpnService instance");
        super.onCreate();
    }

    public void onDestroy() {
        this.e.info("The VPN service was destroyed");
        this.c(true);
        super.onDestroy();
        this.e.info("Finished destroying the VPN service");
    }

    public void onRebind(Intent intent) {
        C3.a value = this.e;
        StringBuilder builder = new StringBuilder();
        builder.append("On rebind to ");
        builder.append(intent);
        value.debug(builder.toString());
        super.onRebind(intent);
    }

    public void onRevoke() {
        this.e.info("Revoking the VPN service");
        this.c(true);
        super.onRevoke();
        this.e.info("Finished revoking the VPN service");
    }

    public void onTrimMemory(int level) {
        C3.a value = this.e;
        StringBuilder builder = new StringBuilder();
        builder.append("On trim memory to ");
        builder.append(level);
        value.debug(builder.toString());
        super.onTrimMemory(level);
    }

    public boolean onUnbind(Intent intent) {
        C3.a value = this.e;
        StringBuilder builder = new StringBuilder();
        builder.append("On unbind from ");
        builder.append(intent);
        value.debug(builder.toString());
        return super.onUnbind(intent);
    }
}
