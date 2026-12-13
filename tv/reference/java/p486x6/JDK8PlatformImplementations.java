package p486x6;

import p052F6.Random;
import p061G6.PlatformThreadLocalRandom;
import p476w6.JDK7PlatformImplementations;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: x6.a, reason: use source file name */
/* JADX INFO: compiled from: JDK8PlatformImplementations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lx6/a;", "Lw6/a;", "<init>", "()V", "LF6/c;", "b", "()LF6/c;", "", "version", "", "c", "(I)Z", "a", "kotlin-stdlib-jdk8"}, m19803k = 1, m19804mv = {1, 9, 0})
public class JDK8PlatformImplementations extends JDK7PlatformImplementations {

    /* JADX INFO: renamed from: x6.a$a */
    /* JADX INFO: compiled from: JDK8PlatformImplementations.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"Lx6/a$a;", "", "<init>", "()V", "", "b", "Ljava/lang/Integer;", "sdkVersion", "kotlin-stdlib-jdk8"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f21400a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Integer sdkVersion;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            sdkVersion = num2;
        }
    }

    @Override // p466v6.PlatformImplementations
    /* JADX INFO: renamed from: b */
    public Random mo25461b() {
        return m25784c(34) ? new PlatformThreadLocalRandom() : super.mo25461b();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m25784c(int version) {
        Integer num = a.sdkVersion;
        return num == null || num.intValue() >= version;
    }
}
