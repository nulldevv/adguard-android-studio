package p061G0;

import android.content.Context;
import p095J4.NotificationBuilderPackager;
import p105K4.PendingIntentPackager;
import p105K4.PendingIntentReceiver;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.Navigation2;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflictPresenter;
import p517w3.PrivateDnsState;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G0.d, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictNotificationPresenter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m34209d2 = {"LG0/d;", "Lw3/i;", "LG0/c;", "notificationManager", "<init>", "(LG0/c;)V", "Lw3/c;", "conflict", "Le7/E;", "a", "(Lw3/c;)V", "dismiss", "()V", "LG0/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateDnsConflictNotificationPresenter implements PrivateDnsConflictPresenter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: G0.d$a */
    /* JADX INFO: compiled from: PrivateDnsConflictNotificationPresenter.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f2496e;

        /* JADX INFO: renamed from: G0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrivateDnsConflictNotificationPresenter.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10884a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C10884a f2497e = new C10884a();

            public C10884a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3687a(PendingIntentPackager onClick, Context it) {
                Intrinsics3.m34267g(onClick, "$this$onClick");
                Intrinsics3.m34267g(it, "it");
                onClick.m7191h(Navigation2.f32346a.m29040e());
                onClick.m7190g(134217728);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                m3687a(pendingIntentPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10) {
            super(2);
            this.f2496e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m3686a(NotificationBuilderPackager updateNotification, Context it) {
            Intrinsics3.m34267g(updateNotification, "$this$updateNotification");
            Intrinsics3.m34267g(it, "it");
            updateNotification.getTitle().m29801g(C7996l.f29841et);
            updateNotification.getMessage().m29801g(this.f2496e);
            updateNotification.m6844q(PendingIntentReceiver.Activity, C10884a.f2497e);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m3686a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    public PrivateDnsConflictNotificationPresenter(NotificationManager notificationManager) {
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        this.notificationManager = notificationManager;
    }

    @Override // p517w3.PrivateDnsConflictPresenter
    /* JADX INFO: renamed from: a */
    public void mo3685a(PrivateDnsConflict conflict) {
        int i10;
        Intrinsics3.m34267g(conflict, "conflict");
        if (conflict instanceof PrivateDnsConflict.None) {
            dismiss();
            return;
        }
        if (!(conflict instanceof PrivateDnsConflict.Detected)) {
            throw new NoWhenBranchMatchedException();
        }
        PrivateDnsState state = ((PrivateDnsConflict.Detected) conflict).getState();
        if (state instanceof PrivateDnsState.Strict) {
            i10 = C7996l.f29798dt;
        } else {
            if (!(state instanceof PrivateDnsState.b)) {
                if (!(state instanceof PrivateDnsState.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                dismiss();
                return;
            }
            i10 = C7996l.f29755ct;
        }
        NotificationManager2.a.m10819c(this.notificationManager, ChannelInfo.Protection, NotificationManager.b.f2472b, new a(i10), null, 8, null);
    }

    @Override // p517w3.PrivateDnsConflictPresenter
    public void dismiss() {
        this.notificationManager.m10791k(NotificationManager.b.f2472b);
    }
}
