package b2;
import i5.d;
import e7.E;
import e.l;
import b2.l0$b$a;
import C4.k;
import C4.a;

/** RelatedToLoggingLevelExtensions.kt */
public final class l0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.LogLevel e;
    public final android.app.Activity i;
    public final kotlin.jvm.functions.Function1 j;

    public l0$b(com.adguard.android.storage.LogLevel logLevel, android.app.Activity activity, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = logLevel;
        this.i = activity;
        this.j = function1;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.sh;
        item2.h(value);
        com.adguard.android.storage.LogLevel logLevel = this.e;
        android.app.Activity activity = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        l0$b$a item3 = new l0$b$a(logLevel, activity, function1);
        item.A((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
