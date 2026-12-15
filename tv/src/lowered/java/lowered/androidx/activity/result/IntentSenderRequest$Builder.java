package lowered.androidx.activity.result;

/** IntentSenderRequest.kt (androidx.activity.result.IntentSenderRequest$Builder) */
public final class IntentSenderRequest$Builder {
    /** Landroid/content/Intent; */
    public Object fillInIntent;
    public int flagsMask;
    public int flagsValues;
    /** Landroid/content/IntentSender; */
    public Object intentSender;

    /** <init>(Landroid/app/PendingIntent;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "pendingIntent";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.android.app.PendingIntent) arg1).getIntentSender();
        o0 = "pendingIntent.intentSender";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        ((api.androidx.activity.result.IntentSenderRequest$Builder) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/IntentSender;)V */
    public static void initialize$2(Object self, Object intentSender) throws Throwable {
        Object o0 = null;
        o0 = "intentSender";
        api.kotlin.jvm.internal.Intrinsics.f(intentSender, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.result.IntentSenderRequest$Builder) self).intentSender = intentSender;
        return;
    }

    /** build()Landroidx/activity/result/IntentSenderRequest; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, i4 = 0;
        o0 = api.androidx.activity.result.IntentSenderRequest.$allocate();
        o1 = ((api.androidx.activity.result.IntentSenderRequest$Builder) self).intentSender;
        o2 = ((api.androidx.activity.result.IntentSenderRequest$Builder) self).fillInIntent;
        i3 = ((api.androidx.activity.result.IntentSenderRequest$Builder) self).flagsMask;
        i4 = ((api.androidx.activity.result.IntentSenderRequest$Builder) self).flagsValues;
        ((api.androidx.activity.result.IntentSenderRequest) o0).$init(o1, o2, i3, i4);
        return o0;
    }

    /** setFillInIntent(Landroid/content/Intent;)Landroidx/activity/result/IntentSenderRequest$Builder; */
    public static Object setFillInIntent(Object self, Object fillInIntent) throws Throwable {
        ((api.androidx.activity.result.IntentSenderRequest$Builder) self).fillInIntent = fillInIntent;
        return self;
    }

    /** setFlags(II)Landroidx/activity/result/IntentSenderRequest$Builder; */
    public static Object setFlags(Object self, int values, int mask) throws Throwable {
        ((api.androidx.activity.result.IntentSenderRequest$Builder) self).flagsValues = values;
        ((api.androidx.activity.result.IntentSenderRequest$Builder) self).flagsMask = mask;
        return self;
    }
}
