package p409q;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.List;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q.a, reason: use source file name */
/* JADX INFO: compiled from: ConflictCases.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\n\u000eB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Lq/a;", "", "Lq/d;", "notificationKey", "", "description", "<init>", "(Lq/d;Ljava/lang/String;)V", "a", "Lq/d;", "b", "()Lq/d;", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Lq/a$a;", "Lq/a$b;", "Lq/a$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ConflictCases {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NotificationKey notificationKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: q.a$a */
    /* JADX INFO: compiled from: ConflictCases.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lq/a$a;", "Lq/a;", "Lq/f;", "suspiciousApp", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "<init>", "(Lq/f;Lcom/adguard/android/storage/RoutingMode;)V", "c", "Lq/f;", DateTokenConverter.CONVERTER_KEY, "()Lq/f;", "Lcom/adguard/android/storage/RoutingMode;", "()Lcom/adguard/android/storage/RoutingMode;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends ConflictCases {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final SuspiciousApp suspiciousApp;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final RoutingMode routingMode;

        /* JADX WARN: Code duplicated, block: B:6:0x0026  */
        /* JADX WARN: Illegal instructions before constructor call */
        public a(SuspiciousApp suspiciousApp, RoutingMode routingMode) {
            String str;
            Intrinsics.m19859f(suspiciousApp, "suspiciousApp");
            NotificationKey notificationKey = NotificationKey.ConflictApplications;
            String packageName = suspiciousApp.getPackageName();
            if (routingMode != null) {
                str = "; routing mode=[" + routingMode + "]";
                str = str == null ? "" : str;
            }
            super(notificationKey, "Conflict for application package name=[" + packageName + "]" + str, null);
            this.suspiciousApp = suspiciousApp;
            this.routingMode = routingMode;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final RoutingMode getRoutingMode() {
            return this.routingMode;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final SuspiciousApp getSuspiciousApp() {
            return this.suspiciousApp;
        }
    }

    /* JADX INFO: renamed from: q.a$b */
    /* JADX INFO: compiled from: ConflictCases.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lq/a$b;", "Lq/a;", "Lq/f;", "suspiciousApp", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "", "", "languageCodes", "<init>", "(Lq/f;Lcom/adguard/android/storage/RoutingMode;Ljava/util/List;)V", "c", "Lq/f;", "e", "()Lq/f;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/storage/RoutingMode;", "()Lcom/adguard/android/storage/RoutingMode;", "Ljava/util/List;", "()Ljava/util/List;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends ConflictCases {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final SuspiciousApp suspiciousApp;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final RoutingMode routingMode;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final List<String> languageCodes;

        /* JADX WARN: Code duplicated, block: B:6:0x002b  */
        /* JADX WARN: Illegal instructions before constructor call */
        public b(SuspiciousApp suspiciousApp, RoutingMode routingMode, List<String> languageCodes) {
            String str;
            Intrinsics.m19859f(suspiciousApp, "suspiciousApp");
            Intrinsics.m19859f(languageCodes, "languageCodes");
            NotificationKey notificationKey = NotificationKey.ConflictSamsungPayApplications;
            String packageName = suspiciousApp.getPackageName();
            if (routingMode != null) {
                str = "; routing mode=[" + routingMode + "]";
                str = str == null ? "" : str;
            }
            super(notificationKey, "Conflict for Samsung Pay application package name=[" + packageName + "]" + str + ", for language codes=" + languageCodes, null);
            this.suspiciousApp = suspiciousApp;
            this.routingMode = routingMode;
            this.languageCodes = languageCodes;
        }

        /* JADX INFO: renamed from: c */
        public final List<String> m23239c() {
            return this.languageCodes;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final RoutingMode getRoutingMode() {
            return this.routingMode;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final SuspiciousApp getSuspiciousApp() {
            return this.suspiciousApp;
        }
    }

    /* JADX INFO: renamed from: q.a$c */
    /* JADX INFO: compiled from: ConflictCases.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lq/a$c;", "Lq/a;", "Lq/f;", "suspiciousApp", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "<init>", "(Lq/f;Lcom/adguard/android/storage/RoutingMode;)V", "c", "Lq/f;", DateTokenConverter.CONVERTER_KEY, "()Lq/f;", "Lcom/adguard/android/storage/RoutingMode;", "()Lcom/adguard/android/storage/RoutingMode;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends ConflictCases {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final SuspiciousApp suspiciousApp;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final RoutingMode routingMode;

        public /* synthetic */ c(SuspiciousApp suspiciousApp, RoutingMode routingMode, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(suspiciousApp, (i9 & 2) != 0 ? null : routingMode);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final RoutingMode getRoutingMode() {
            return this.routingMode;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final SuspiciousApp getSuspiciousApp() {
            return this.suspiciousApp;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0026  */
        /* JADX WARN: Illegal instructions before constructor call */
        public c(SuspiciousApp suspiciousApp, RoutingMode routingMode) {
            String str;
            Intrinsics.m19859f(suspiciousApp, "suspiciousApp");
            NotificationKey notificationKey = NotificationKey.UnsupportedBrowsers;
            String packageName = suspiciousApp.getPackageName();
            if (routingMode != null) {
                str = "; routing mode=[" + routingMode + "]";
                str = str == null ? "" : str;
            }
            super(notificationKey, "Conflict for browser package name=[" + packageName + "]" + str, null);
            this.suspiciousApp = suspiciousApp;
            this.routingMode = routingMode;
        }
    }

    public /* synthetic */ ConflictCases(NotificationKey notificationKey, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(notificationKey, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final NotificationKey getNotificationKey() {
        return this.notificationKey;
    }

    public ConflictCases(NotificationKey notificationKey, String str) {
        this.notificationKey = notificationKey;
        this.description = str;
    }
}
