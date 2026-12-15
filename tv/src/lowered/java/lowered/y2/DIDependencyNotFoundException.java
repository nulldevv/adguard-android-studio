package lowered.y2;

/** DIDependencyNotFoundException.kt (y2.f) */
public final class DIDependencyNotFoundException {

    /** <init>(Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object scopeName, Object className, int classHash) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "scopeName";
        api.kotlin.jvm.internal.Intrinsics.f(scopeName, o0);
        o0 = "className";
        api.kotlin.jvm.internal.Intrinsics.f(className, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Dependency for the class \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(className);
        className = "\' (hash=";
        ((api.java.lang.StringBuilder) o0).append(className);
        ((api.java.lang.StringBuilder) o0).append(classHash);
        className = ") hasn\'t been found, scope: ";
        ((api.java.lang.StringBuilder) o0).append(className);
        ((api.java.lang.StringBuilder) o0).append(scopeName);
        scopeName = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.Exception) self).$init(scopeName);
        return;
    }
}
