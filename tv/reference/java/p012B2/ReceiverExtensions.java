package p012B2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import p382n2.AndroidVersion;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.i, reason: use source file name */
/* JADX INFO: compiled from: ReceiverExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Landroid/content/Context;", "Landroid/content/BroadcastReceiver;", "receiver", "Landroid/content/IntentFilter;", "intentFilter", "", "exported", "Lm6/E;", "a", "(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Z)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ReceiverExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m287a(Context context, BroadcastReceiver receiver, IntentFilter intentFilter, boolean z9) {
        Intrinsics.m19859f(context, "<this>");
        Intrinsics.m19859f(receiver, "receiver");
        Intrinsics.m19859f(intentFilter, "intentFilter");
        if (AndroidVersion.f18740a.m21836i()) {
            context.registerReceiver(receiver, intentFilter, z9 ? 2 : 4);
        } else {
            context.registerReceiver(receiver, intentFilter);
        }
    }
}
