package X3;

import kotlin.jvm.functions.Function1;

/** JsonSerializer.kt */
public interface c {
    <T> T a(String json, Function1 reader);
    <T> T b(String json, a<T> reader);
    String c(b value);
    String d(Function1 writer);
}
