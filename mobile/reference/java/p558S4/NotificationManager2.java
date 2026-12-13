package p558S4;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import p095J4.NotificationBuilderPackager;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S4.f, reason: use source file name */
/* JADX INFO: compiled from: NotificationManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001Ja\u0010\u000e\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062 \b\u0002\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H&¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062 \b\u0002\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J]\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062 \b\u0002\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LS4/f;", "", "LS4/c;", "info", "LS4/e;", "id", "Lkotlin/Function2;", "LJ4/a;", "Landroid/content/Context;", "Le7/E;", "block", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/mobile/multikit/common/ui/dsl/notification/NotificationBuilder;", "onBuilderInflated", "b", "(LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Landroidx/core/app/NotificationCompat$Builder;", "a", "(LS4/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)LS4/e;", "c", "(LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface NotificationManager2 {

    /* JADX INFO: renamed from: S4.f$a */
    /* JADX INFO: compiled from: NotificationManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: S4.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10976a extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C10976a f9377e = new C10976a();

            public C10976a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m10820a(NotificationBuilderPackager notificationBuilderPackager, Context it) {
                Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m10820a(notificationBuilderPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: S4.f$a$b */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f9378e = new b();

            public b() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m10821a(NotificationBuilderPackager notificationBuilderPackager, Context it) {
                Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m10821a(notificationBuilderPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: S4.f$a$c */
        /* JADX INFO: compiled from: NotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f9379e = new c();

            public c() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m10822a(NotificationBuilderPackager notificationBuilderPackager, Context it) {
                Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m10822a(notificationBuilderPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ NotificationCompat.Builder m10817a(NotificationManager2 notificationManager2, ChannelInfo2 channelInfo2, NotificationId notificationId, Function2 function2, Function2 function3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideNotificationBuilderSync");
            }
            if ((i10 & 4) != 0) {
                function2 = C10976a.f9377e;
            }
            if ((i10 & 8) != 0) {
                function3 = null;
            }
            return notificationManager2.mo10788b(channelInfo2, notificationId, function2, function3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ NotificationId m10818b(NotificationManager2 notificationManager2, ChannelInfo2 channelInfo2, Function2 function2, Function2 function3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNotification");
            }
            if ((i10 & 2) != 0) {
                function2 = b.f9378e;
            }
            if ((i10 & 4) != 0) {
                function3 = null;
            }
            return notificationManager2.mo10787a(channelInfo2, function2, function3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m10819c(NotificationManager2 notificationManager2, ChannelInfo2 channelInfo2, NotificationId notificationId, Function2 function2, Function2 function3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateNotification");
            }
            if ((i10 & 4) != 0) {
                function2 = c.f9379e;
            }
            if ((i10 & 8) != 0) {
                function3 = null;
            }
            notificationManager2.mo10789c(channelInfo2, notificationId, function2, function3);
        }
    }

    /* JADX INFO: renamed from: a */
    NotificationId mo10787a(ChannelInfo2 info, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated);

    /* JADX INFO: renamed from: b */
    NotificationCompat.Builder mo10788b(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated);

    /* JADX INFO: renamed from: c */
    void mo10789c(ChannelInfo2 info, NotificationId id, Function2<? super NotificationBuilderPackager, ? super Context, Unit> block, Function2<? super NotificationCompat.Builder, ? super Context, Unit> onBuilderInflated);
}
