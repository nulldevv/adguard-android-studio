package io.sentry.android.replay;

import B6.a;
import android.util.Log;
import kotlin.jvm.internal.r;

/** Windows.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"},
    d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"},
    k = 3,
    mv = {1, 8, 0}
)
public final class u$b extends r implements a {
    public static final u$b e = new u$b();

    public u$b() {
        super(0);
    }

    public final Class a() {
        Class<?> clazz;
        try {
            clazz = Class.forName("android.view.WindowManagerGlobal");
        }
        catch (Throwable throwable) {
            Log.w((String)"WindowManagerSpy", (Throwable)throwable);
            clazz = null;
        }
        return clazz;
    }

    public Object invoke() {
        return this.a();
    }
}
