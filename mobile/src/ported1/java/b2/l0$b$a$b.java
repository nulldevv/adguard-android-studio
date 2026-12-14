package b2;

/** RelatedToLoggingLevelExtensions.kt */
public final class l0$b$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.storage.LogLevel e;
    public final kotlin.jvm.functions.Function1 i;

    public l0$b$a$b(com.adguard.android.storage.LogLevel logLevel, kotlin.jvm.functions.Function1 function1) {
        super(2);
        this.e = logLevel;
        this.i = function1;
    }

    public final void a(com.adguard.android.storage.LogLevel newLogLevel, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) newLogLevel, "newLogLevel");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.storage.LogLevel logLevel = this.e;
        if (newLogLevel != logLevel) {
            kotlin.jvm.functions.Function1 function1 = this.i;
            function1.invoke((Object) newLogLevel);
            ((y4.d) dialog).dismiss();
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.storage.LogLevel logLevel = (com.adguard.android.storage.LogLevel) object;
        y4.b item = (y4.b) object2;
        this.a(logLevel, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
