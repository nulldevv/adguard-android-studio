package p326h6;

/* JADX INFO: renamed from: h6.a, reason: use source file name */
/* JADX INFO: compiled from: ExceptionHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExceptionHelper {

    /* JADX INFO: renamed from: a */
    public static final Throwable f13748a = new a();

    /* JADX INFO: renamed from: a */
    public static NullPointerException m15365a(String str) {
        return new NullPointerException(m15367c(str));
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m15366b(T t9, String str) {
        if (t9 != null) {
            return t9;
        }
        throw m15365a(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m15367c(String str) {
        return str + " Null values are generally not allowed in 3.x operators and sources.";
    }

    /* JADX INFO: renamed from: d */
    public static RuntimeException m15368d(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }

    /* JADX INFO: renamed from: h6.a$a */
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
