package p558S4;

import android.app.NotificationChannel;
import android.content.Context;
import androidx.core.app.NotificationChannelCompat;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p334f7._Collections;
import p528x3.CollectionExtensions;
import p558S4.ChannelInfo2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S4.g, reason: use source file name */
/* JADX INFO: compiled from: NotificationSupportEmbryo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\rB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LS4/g;", "LS4/c;", "T", "", "", "channels", "<init>", "([LS4/c;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/core/app/NotificationManagerCompat;", "androidManager", "Le7/E;", "a", "(Landroid/content/Context;Landroidx/core/app/NotificationManagerCompat;)V", "b", "(Landroidx/core/app/NotificationManagerCompat;)V", "[LS4/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NotificationSupportEmbryo<T extends ChannelInfo2> {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f9381c = LoggerFactory.f756a.m1215b(Reflection.m34216b(NotificationSupportEmbryo.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final T[] channels;

    /* JADX INFO: renamed from: S4.g$b */
    /* JADX INFO: compiled from: NotificationSupportEmbryo.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"LS4/c;", "T", "Landroid/app/NotificationChannel;", "kotlin.jvm.PlatformType", "it", "", "a", "(Landroid/app/NotificationChannel;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<NotificationChannel, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final b f9383e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(NotificationChannel notificationChannel) {
            String id = notificationChannel.getId();
            Intrinsics3.m34266f(id, "getId(...)");
            return id;
        }
    }

    public NotificationSupportEmbryo(T[] channels) {
        Intrinsics3.m34267g(channels, "channels");
        this.channels = channels;
    }

    /* JADX INFO: renamed from: a */
    public final void m10823a(Context context, NotificationManagerCompat androidManager) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(androidManager, "androidManager");
        f9381c.debug("Request 'create or update notification channels' received");
        for (T t10 : this.channels) {
            Logger2 logger2 = f9381c;
            try {
                String string = context.getString(t10.getNameId());
                Intrinsics3.m34266f(string, "getString(...)");
                NotificationChannel notificationChannel = new NotificationChannel(t10.getId(), string, t10.getImportance());
                notificationChannel.setDescription(context.getString(t10.getDescriptionId()));
                notificationChannel.setShowBadge(t10.getShowBadge());
                notificationChannel.setSound(null, null);
                androidManager.createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                logger2.error("Error occurred while a notification channel creating, info ID: " + t10.getId(), th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10824b(NotificationManagerCompat androidManager) {
        Intrinsics3.m34267g(androidManager, "androidManager");
        f9381c.debug("Request 'remove useless channels' received");
        T[] tArr = this.channels;
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t10 : tArr) {
            arrayList.add(t10.getId());
        }
        List<NotificationChannel> notificationChannels = androidManager.getNotificationChannels();
        f9381c.debug("Notification channels total count: " + notificationChannels.size());
        Intrinsics3.m34266f(notificationChannels, "also(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : notificationChannels) {
            if (!arrayList.contains(((NotificationChannel) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        List<NotificationChannel> list = (List) CollectionExtensions.m39815b(arrayList2);
        if (list != null) {
            f9381c.debug("Useless channels found to delete them, size=" + list.size() + " IDs: " + _Collections.m28223u0(list, null, null, null, 0, null, b.f9383e, 31, null));
            for (NotificationChannel notificationChannel : list) {
                try {
                    if (!Intrinsics3.m34262b(notificationChannel.getId(), NotificationChannelCompat.DEFAULT_CHANNEL_ID)) {
                        androidManager.deleteNotificationChannel(notificationChannel.getId());
                    }
                } catch (Throwable th) {
                    f9381c.error("The error occurred while 'remove useless channels' processing", th);
                }
            }
        }
    }
}
