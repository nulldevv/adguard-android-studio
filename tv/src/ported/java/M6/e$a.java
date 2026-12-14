package M6;

/** Caller.kt */
public final class e$a {
    private e$a() {}

    public static void a(M6.e item, Object[] args) {
        kotlin.jvm.internal.p.f((Object) args, "args");
        int value = M6.g.a(item);
        int length = args.length;
        if (value != length) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Callable expects ");
            int value2 = M6.g.a(item);
            stringBuilder.append(value2);
            stringBuilder.append(" arguments, but ");
            int length2 = args.length;
            stringBuilder.append(length2);
            stringBuilder.append(" were provided.");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }
}
