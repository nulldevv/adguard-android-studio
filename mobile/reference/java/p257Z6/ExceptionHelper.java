package p257Z6;

/* JADX INFO: renamed from: Z6.a, reason: use source file name */
/* JADX INFO: compiled from: ExceptionHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ExceptionHelper {

    /* JADX INFO: renamed from: a */
    public static final Throwable f12735a = new a();

    /* JADX INFO: renamed from: a */
    public static NullPointerException m14085a(String str) {
        return new NullPointerException(m14087c(str));
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m14086b(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw m14085a(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m14087c(String str) {
        return str + " Null values are generally not allowed in 3.x operators and sources.";
    }

    /* JADX INFO: renamed from: d */
    public static RuntimeException m14088d(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }

    /* JADX INFO: renamed from: Z6.a$a */
    /* JADX INFO: compiled from: ExceptionHelper.java */
    public static final class a extends Throwable {
        public a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
