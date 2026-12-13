package p010B0;

import android.content.Context;
import p085J3.NotificationBuilderPackager;
import p094K3.PendingIntentPackager;
import p094K3.PendingIntentReceiver;
import p263c4.Navigation2;
import p289e.C5315j;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p502z2.PrivateDnsConflict;
import p502z2.PrivateDnsConflictPresenter;
import p502z2.PrivateDnsState;
import p512P3.NotificationManager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: B0.d, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictNotificationPresenter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m19802d2 = {"LB0/d;", "Lz2/i;", "LB0/c;", "notificationManager", "<init>", "(LB0/c;)V", "Lz2/c;", "conflict", "Lm6/E;", "a", "(Lz2/c;)V", "dismiss", "()V", "LB0/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PrivateDnsConflictNotificationPresenter implements PrivateDnsConflictPresenter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: B0.d$a */
    /* JADX INFO: compiled from: PrivateDnsConflictNotificationPresenter.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f197e;

        /* JADX INFO: renamed from: B0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrivateDnsConflictNotificationPresenter.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7652a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C7652a f198e = new C7652a();

            public C7652a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m250a(PendingIntentPackager onClick, Context it) {
                Intrinsics.m19859f(onClick, "$this$onClick");
                Intrinsics.m19859f(it, "it");
                onClick.m3319h(Navigation2.f8517a.m10266d());
                onClick.m3318g(134217728);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                m250a(pendingIntentPackager, context);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i9) {
            super(2);
            this.f197e = i9;
        }

        /* JADX INFO: renamed from: a */
        public final void m249a(NotificationBuilderPackager updateNotification, Context it) {
            Intrinsics.m19859f(updateNotification, "$this$updateNotification");
            Intrinsics.m19859f(it, "it");
            updateNotification.getTitle().m14501f(C5315j.f12765r1);
            updateNotification.getMessage().m14501f(this.f197e);
            updateNotification.m2935q(PendingIntentReceiver.Activity, C7652a.f198e);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m249a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    public PrivateDnsConflictNotificationPresenter(NotificationManager notificationManager) {
        Intrinsics.m19859f(notificationManager, "notificationManager");
        this.notificationManager = notificationManager;
    }

    @Override // p502z2.PrivateDnsConflictPresenter
    /* JADX INFO: renamed from: a */
    public void mo248a(PrivateDnsConflict conflict) {
        int i9;
        Intrinsics.m19859f(conflict, "conflict");
        if (conflict instanceof PrivateDnsConflict.None) {
            dismiss();
            return;
        }
        if (!(conflict instanceof PrivateDnsConflict.Detected)) {
            throw new NoWhenBranchMatchedException();
        }
        PrivateDnsState state = ((PrivateDnsConflict.Detected) conflict).getState();
        if (state instanceof PrivateDnsState.Strict) {
            i9 = C5315j.f12759q1;
        } else {
            if (!(state instanceof PrivateDnsState.b)) {
                if (!(state instanceof PrivateDnsState.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                dismiss();
                return;
            }
            i9 = C5315j.f12753p1;
        }
        NotificationManager2.a.m5123c(this.notificationManager, ChannelInfo.Protection, NotificationManager.b.f173b, new a(i9), null, 8, null);
    }

    @Override // p502z2.PrivateDnsConflictPresenter
    public void dismiss() {
        this.notificationManager.m5095k(NotificationManager.b.f173b);
    }
}
