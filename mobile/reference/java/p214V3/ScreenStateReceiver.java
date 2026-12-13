package p214V3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p407m3.Bus;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V3.a, reason: use source file name */
/* JADX INFO: compiled from: ScreenStateReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0002\r\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LV3/a;", "Landroid/content/BroadcastReceiver;", "Lm3/e;", "bus", "<init>", "(Lm3/e;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Lm3/e;", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ScreenStateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator f11237c = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(ScreenStateReceiver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: V3.a$b */
    /* JADX INFO: compiled from: ScreenStateReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LV3/a$b;", "", "", "screenTurnedOn", "<init>", "(Z)V", "a", "Z", "()Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean screenTurnedOn;

        public b(boolean z9) {
            this.screenTurnedOn = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getScreenTurnedOn() {
            return this.screenTurnedOn;
        }
    }

    public ScreenStateReceiver(Bus bus) {
        Intrinsics3.m34267g(bus, "bus");
        this.bus = bus;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AsyncLoggerDecorator asyncLoggerDecorator = f11237c;
        asyncLoggerDecorator.debug("Intent received to the Screen State receiver: intent=[" + intent + "]");
        String action = intent != null ? intent.getAction() : null;
        if (Intrinsics3.m34262b(action, "android.intent.action.SCREEN_ON")) {
            this.bus.mo35001a(Reflection.m34216b(b.class), new b(true));
            return;
        }
        if (Intrinsics3.m34262b(action, "android.intent.action.SCREEN_OFF")) {
            this.bus.mo35001a(Reflection.m34216b(b.class), new b(false));
            return;
        }
        asyncLoggerDecorator.mo1130n("Unknown action in the Screen State receiver: [" + action + "]. Do nothing");
    }
}
