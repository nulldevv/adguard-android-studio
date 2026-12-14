package h6;

/** ExceptionHelper.java */
public final class a {
    public static final Throwable a;

    private a() {}

    static {
        h6.a$a item = new h6.a$a();
        a = item;
    }

    public static NullPointerException a(String text) {
        String text2 = h6.a.c(text);
        return new NullPointerException(text2);
    }

    public static Object b(Object object, String text) {
        if (object == null) {
            NullPointerException nullPointerException = h6.a.a(text);
            throw nullPointerException;
        }
        return object;
    }

    public static String c(String text) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append(" Null values are generally not allowed in 3.x operators and sources.");
        return stringBuilder.toString();
    }

    public static RuntimeException d(Throwable throwable) {
        boolean flag = throwable instanceof Error;
        if (flag) {
            Error error = (Error) throwable;
            throw error;
        }
        boolean flag2 = throwable instanceof RuntimeException;
        if (!flag2) {
            return new RuntimeException(throwable);
        }
        return (RuntimeException) throwable;
    }
}
