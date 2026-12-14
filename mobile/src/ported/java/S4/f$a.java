package S4;

/** NotificationManager.kt */
public final class f$a {
    private f$a() {}

    public static androidx.core.app.NotificationCompat$Builder a(S4.f item, S4.c item2, S4.e item3, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function2 function22, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideNotificationBuilderSync");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            int value3 = (value & 8);
            if (value3 == 0) {
                return item.b(item2, item3, function2, function22);
            }
            return item.b(item2, item3, function2, (kotlin.jvm.functions.Function2) null);
        }
        S4.f$a$a item4 = S4.f$a$a.e;
        int value4 = (value & 8);
        if (value4 == 0) {
            return item.b(item2, item3, (kotlin.jvm.functions.Function2) item4, function22);
        }
        return item.b(item2, item3, (kotlin.jvm.functions.Function2) item4, (kotlin.jvm.functions.Function2) null);
    }

    public static S4.e b(S4.f item, S4.c item2, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function2 function22, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNotification");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                return item.a(item2, function2, function22);
            }
            return item.a(item2, function2, (kotlin.jvm.functions.Function2) null);
        }
        S4.f$a$b item3 = S4.f$a$b.e;
        int value4 = (value & 4);
        if (value4 == 0) {
            return item.a(item2, (kotlin.jvm.functions.Function2) item3, function22);
        }
        return item.a(item2, (kotlin.jvm.functions.Function2) item3, (kotlin.jvm.functions.Function2) null);
    }

    public static void c(S4.f item, S4.c item2, S4.e item3, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function2 function22, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateNotification");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            int value3 = (value & 8);
            if (value3 == 0) {
                item.c(item2, item3, function2, function22);
                return;
            }
            item.c(item2, item3, function2, (kotlin.jvm.functions.Function2) null);
            return;
        }
        S4.f$a$c item4 = S4.f$a$c.e;
        int value4 = (value & 8);
        if (value4 == 0) {
            item.c(item2, item3, (kotlin.jvm.functions.Function2) item4, function22);
            return;
        }
        item.c(item2, item3, (kotlin.jvm.functions.Function2) item4, (kotlin.jvm.functions.Function2) null);
    }
}
