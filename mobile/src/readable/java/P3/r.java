package P3;

/** HttpBuilder.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u0000 \t*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002 \u0001*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u00002\u00020\u0003:\u0001\tJ\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u0004H&\u00a2\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\nH&\u00a2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H&\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\b\u0016\u0010\u0017\u00a8\u0006\u0018"},
    d2 = {"LP3/r;", "T", "B", "", "", "baseUrl", "c", "(Ljava/lang/String;)LP3/r;", "fallbackDomain", "a", "", "readTimeout", "f", "(I)LP3/r;", "socketTimeout", "e", "name", "value", "d", "(Ljava/lang/String;Ljava/lang/String;)LP3/r;", "", "onlyOnSuccess", "b", "(Z)LP3/r;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public interface r {
    r$a a = r$a.a;

    r a(String fallbackDomain);

    r b(boolean onlyOnSuccess);

    r c(String baseUrl);

    r d(String name, String value);

    r e(int socketTimeout);

    r f(int readTimeout);
}
