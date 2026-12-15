package io.sentry.android.replay;

import android.os.Build.VERSION;
import android.util.Log;
import java.lang.reflect.Field;
import kotlin.jvm.internal.r;
import t7.a;

/** Windows.kt */
@kotlin.Metadata(
    d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"},
    d2 = {"Ljava/lang/reflect/Field;", "a", "()Ljava/lang/reflect/Field;"},
    k = 3,
    mv = {1, 8, 0}
)
public final class x$b extends r implements a {
    public static final x$b e = new x$b();

    public x$b() {
        super(0);
    }

    public final Field a() {
        Class type = x.a(x.a);
        Object value = null;
        Field declaredField = (Field)value;
        if (type != null) {
            int number = VERSION.SDK_INT;

            try {
                declaredField = type.getDeclaredField("mWindow");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException noSuchFieldException) {
                StringBuilder builder = new StringBuilder();
                builder.append("Unexpected exception retrieving ");
                builder.append(type);
                builder.append('#');
                builder.append("mWindow");
                builder.append(" on API ");
                builder.append(number);
                Log.d("WindowSpy", builder.toString(), noSuchFieldException);
                declaredField = (Field)value;
            }
        }

        return declaredField;
    }

    public Object invoke() {
        return this.a();
    }
}
