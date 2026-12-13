package p512P3;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import p085J3.NotificationBuilderPackager;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P3.f, reason: use source file name */
/* JADX INFO: compiled from: NotificationManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001Ja\u0010\u000e\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062 \b\u0002\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H&¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062 \b\u0002\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J]\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062 \b\u0002\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LP3/f;", "", "LP3/c;", "info", "LP3/e;", "id", "Lkotlin/Function2;", "LJ3/a;", "Landroid/content/Context;", "Lm6/E;", "block", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "onBuilderInflated", "b", "(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Landroidx/core/app/NotificationCompat$Builder;", "a", "(LP3/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)LP3/e;", "c", "(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface NotificationManager2 {

    /* JADX INFO: renamed from: P3.f$a */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: P3.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7709a extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C7709a f4346e = new C7709a();

            public C7709a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m5124a(NotificationBuilderPackager notificationBuilderPackager, Context it) {
                Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
                Intrinsics.m19859f(it, "it");
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m5124a(notificationBuilderPackager, context);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: P3.f$a$b */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f4347e = new b();

            public b() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m5125a(NotificationBuilderPackager notificationBuilderPackager, Context it) {
                Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
                Intrinsics.m19859f(it, "it");
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m5125a(notificationBuilderPackager, context);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: P3.f$a$c */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f4348e = new c();

            public c() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m5126a(NotificationBuilderPackager notificationBuilderPackager, Context it) {
                Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
                Intrinsics.m19859f(it, "it");
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m5126a(notificationBuilderPackager, context);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ NotificationCompat.Builder m5121a(NotificationManager2 notificationManager2, ChannelInfo2 channelInfo2, NotificationId notificationId, Function2 function2, Function2 function3, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideNotificationBuilderSync");
            }
            if ((i9 & 4) != 0) {
                function2 = C7709a.f4346e;
            }
            if ((i9 & 8) != 0) {
                function3 = null;
            }
            return notificationManager2.mo5092b(channelInfo2, notificationId, function2, function3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ NotificationId m5122b(NotificationManager2 notificationManager2, ChannelInfo2 channelInfo2, Function2 function2, Function2 function3, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNotification");
            }
            if ((i9 & 2) != 0) {
                function2 = b.f4347e;
            }
            if ((i9 & 4) != 0) {
                function3 = null;
            }
            return notificationManager2.mo5091a(channelInfo2, function2, function3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m5123c(NotificationManager2 notificationManager2, ChannelInfo2 channelInfo2, NotificationId notificationId, Function2 function2, Function2 function3, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateNotification");
            }
            if ((i9 & 4) != 0) {
                function2 = c.f4348e;
            }
            if ((i9 & 8) != 0) {
                function3 = null;
            }
            notificationManager2.mo5093c(channelInfo2, notificationId, function2, function3);
        }
    }

    /* JADX INFO: renamed from: a */
    NotificationId mo5091a(ChannelInfo2 info, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated);

    /* JADX INFO: renamed from: b */
    NotificationCompat.Builder mo5092b(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated);

    /* JADX INFO: renamed from: c */
    void mo5093c(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated);
}
