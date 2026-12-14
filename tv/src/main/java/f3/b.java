package f3;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/** SerializedJsonViewImpl writes objects, arrays and primitive values through this view. */
public interface b {
    void a(String key, Function1 writer);
    void b(String key, String value);
    void c(String key, Long value);
    void d(String value);
    <T> void e(String key, Iterable<? extends T> values, Function2 writer);
    void f(Integer value);
    void g(String key, Integer value);
    void h(String value);
    void i(String key, Double value);
    <T extends a3.b> void j(Iterable<? extends T> values);
    void k(Function1 writer);
    void l(String key, Boolean value);
    <T extends a3.b> void m(String key, Iterable<? extends T> values);
    void n(String key, a3.b value);
    void o(a3.b value);
}
