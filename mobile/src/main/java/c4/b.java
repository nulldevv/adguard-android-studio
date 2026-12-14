package c4;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/** SerializedJsonViewImpl writes objects, arrays and primitive values through this view. */
public interface b {
    void a(X3.b value);
    void b(String key, Function1 writer);
    void c(String key, X3.b value);
    <T> void d(Iterable<? extends T> values, Function2 writer);
    void e(String key, String value);
    void f(String key, Long value);
    void g(String value);
    <T> void h(String key, Iterable<? extends T> values, Function2 writer);
    void i(Integer value);
    void j(String key, Integer value);
    void k(String value);
    void l(String key, Double value);
    <T extends X3.b> void m(Iterable<? extends T> values);
    void n(Function1 writer);
    void o(String key, Boolean value);
    <T extends X3.b> void p(String key, Iterable<? extends T> values);
}
