package Y3;

import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;

/** Default loadLibrary callback for JsonerNativeLoader. */
public final class a$a extends n implements Function1 {
    public static final a$a e = new a$a();

    public a$a() {
        super(1, System.class, "loadLibrary", "loadLibrary(Ljava/lang/String;)V", 0);
    }

    public final void b(String name) {
        System.loadLibrary(name);
    }

    @Override
    public Object invoke(Object name) {
        b((String) name);
        return E.a;
    }
}
