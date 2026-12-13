package p506v3;

import android.app.Application;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v3.g */
/* JADX INFO: compiled from: DIRequisite.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lv3/g;", "", "", "prefsName", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Landroid/content/Context;", "()Landroid/content/Context;", "di_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C10450g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String prefsName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    public C10450g(String prefsName, Context context) {
        Intrinsics3.m34267g(prefsName, "prefsName");
        Intrinsics3.m34267g(context, "context");
        this.prefsName = prefsName;
        Context applicationContext = context instanceof Application ? (Application) context : null;
        if (applicationContext == null) {
            applicationContext = context.getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        }
        this.context = applicationContext;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPrefsName() {
        return this.prefsName;
    }
}
