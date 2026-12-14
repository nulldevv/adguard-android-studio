package f3;

import java.util.List;
import kotlin.jvm.functions.Function1;

/** DeserializedJsonView.kt */
public interface a {
    Long a(String key);
    Integer b(String key);
    String c();
    Integer d();
    String e();
    <T> List<T> f(String key, a3.a<T> reader);
    Boolean g(String key);
    <T> List<T> h(Function1 reader);
    List<String> i();
    <T> T j(Function1 reader);
    <T> T k(String key, Function1 reader);
    <T> T l(a3.a<T> reader);
    <T> List<T> m(String key, Function1 reader);
    boolean n();
    String o(String key);
    <T> T p(String key, a3.a<T> reader);
}
