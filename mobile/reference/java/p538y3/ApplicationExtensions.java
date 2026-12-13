package p538y3;

import android.content.Context;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.a, reason: use source file name */
/* JADX INFO: compiled from: ApplicationExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, m34209d2 = {"Landroid/content/Context;", "a", "(Landroid/content/Context;)Landroid/content/Context;", "applicationContextOrNull", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ApplicationExtensions {
    /* JADX INFO: renamed from: a */
    public static final Context m40362a(Context context) {
        Intrinsics3.m34267g(context, "<this>");
        try {
            return context.getApplicationContext();
        } catch (Exception unused) {
            return null;
        }
    }
}
