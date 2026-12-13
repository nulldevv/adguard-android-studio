package p154P3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p154P3.HttpBuilder2;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P3.r, reason: use source file name */
/* JADX INFO: compiled from: HttpBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u0000 \t*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002 \u0001*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u00002\u00020\u0003:\u0001\tJ\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LP3/r;", "T", "B", "", "", "baseUrl", "c", "(Ljava/lang/String;)LP3/r;", "fallbackDomain", "a", "", "readTimeout", "f", "(I)LP3/r;", "socketTimeout", "e", Action.NAME_ATTRIBUTE, "value", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)LP3/r;", "", "onlyOnSuccess", "b", "(Z)LP3/r;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface HttpBuilder2<T, B extends HttpBuilder2<?, ? extends B>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f8301a;

    /* JADX INFO: renamed from: P3.r$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HttpBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LP3/r$a;", "", "<init>", "()V", "", "appName", "appVersion", "Le7/E;", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setAppName$common_release", "(Ljava/lang/String;)V", "setAppVersion$common_release", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f8301a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static String appName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static String appVersion;

        /* JADX INFO: renamed from: a */
        public final String m9583a() {
            return appName;
        }

        /* JADX INFO: renamed from: b */
        public final String m9584b() {
            return appVersion;
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: c */
        public final void m9585c(String appName2, String appVersion2) {
            Intrinsics3.m34267g(appName2, "appName");
            Intrinsics3.m34267g(appVersion2, "appVersion");
            appName = appName2;
            appVersion = appVersion2;
        }
    }

    /* JADX INFO: renamed from: a */
    B mo9547a(String fallbackDomain);

    /* JADX INFO: renamed from: b */
    B mo9548b(boolean onlyOnSuccess);

    /* JADX INFO: renamed from: c */
    B mo9549c(String baseUrl);

    /* JADX INFO: renamed from: d */
    B mo9550d(String name, String value);

    /* JADX INFO: renamed from: e */
    B mo9551e(int socketTimeout);

    /* JADX INFO: renamed from: f */
    B mo9552f(int readTimeout);
}
