package c4;

import java.util.List;
import kotlin.jvm.functions.Function1;

/** DeserializedJsonView.kt */
public interface a {
    Long a(String key);
    Integer b(String key);
    String c();
    Integer d();
    String e();
    <T> List<T> f(String key, X3.a<T> reader);
    Boolean g(String key);
    <T> List<T> h(Function1 reader);
    List<String> i();
    <T> T j(Function1 reader);
    <T> T k(String key, Function1 reader);
    <T> List<T> l(Function1 reader);
    <T> List<T> m(String key, Function1 reader);
    boolean n();
    <T> T o(X3.a<T> reader);
    String p(String key);
    <T> T q(String key, X3.a<T> reader);
}
