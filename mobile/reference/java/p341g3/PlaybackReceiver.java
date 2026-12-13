package p341g3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import ch.qos.logback.core.CoreConstants;
import p538y3.ReceiverExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g3.f, reason: use source file name */
/* JADX INFO: compiled from: PlaybackReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lg3/f;", "Landroid/content/BroadcastReceiver;", "Lg3/d;", "activity", "<init>", "(Lg3/d;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "()V", "b", "Lg3/d;", "getActivity", "()Lg3/d;", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlaybackReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BaseYoutubeActivity activity;

    public PlaybackReceiver(BaseYoutubeActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: renamed from: a */
    public final void m28962a() {
        IntentFilter intentFilter = new IntentFilter("com.adguard.youtube.TOGGLE_PLAYBACK");
        intentFilter.addAction("com.adguard.youtube.STOP_PLAYBACK");
        ReceiverExtensions.m40381a(this.activity, this, intentFilter, false);
    }

    /* JADX INFO: renamed from: b */
    public final void m28963b() {
        this.activity.unregisterReceiver(this);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -2038646814) {
                if (action.equals("com.adguard.youtube.TOGGLE_PLAYBACK")) {
                    this.activity.m28945c0();
                }
            } else if (iHashCode == 1383033332 && action.equals("com.adguard.youtube.STOP_PLAYBACK")) {
                this.activity.finishAndRemoveTask();
            }
        }
    }
}
