package p433o7;

import p422n7.PlatformImplementations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o7.a, reason: use source file name */
/* JADX INFO: compiled from: JDK7PlatformImplementations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lo7/a;", "Ln7/a;", "<init>", "()V", "", "version", "", "c", "(I)Z", "", "cause", "exception", "Le7/E;", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "kotlin-stdlib-jdk7"}, m34210k = 1, m34211mv = {1, 9, 0})
public class JDK7PlatformImplementations extends PlatformImplementations {

    /* JADX INFO: renamed from: o7.a$a */
    /* JADX INFO: compiled from: JDK7PlatformImplementations.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"Lo7/a$a;", "", "<init>", "()V", "", "b", "Ljava/lang/Integer;", "sdkVersion", "kotlin-stdlib-jdk7"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f38840a = new a();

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

    /* JADX INFO: renamed from: c */
    private final boolean m36788c(int version) {
        Integer num = a.sdkVersion;
        return num == null || num.intValue() >= version;
    }

    @Override // p422n7.PlatformImplementations
    /* JADX INFO: renamed from: a */
    public void mo35435a(Throwable cause, Throwable exception) {
        Intrinsics3.m34267g(cause, "cause");
        Intrinsics3.m34267g(exception, "exception");
        if (m36788c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.mo35435a(cause, exception);
        }
    }
}
