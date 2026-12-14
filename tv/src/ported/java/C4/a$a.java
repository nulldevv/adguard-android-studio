package C4;

/** CommonDomainValidator.kt */
public final class a$a {
    private a$a() {}

    public static String a(C4.a item, C4.c item2) {
        kotlin.jvm.internal.p.f((Object) item2, "$receiver");
        return "^(?:\\*\\.|[\\p{L}\\p{N}](?:[\\p{L}\\p{N}-]{0,61}[\\p{L}\\p{N}])?\\.)*(?:xn--[\\p{L}\\p{N}-]{0,58}[\\p{L}\\p{N}]|[\\p{L}]{2,})$";
    }
}
