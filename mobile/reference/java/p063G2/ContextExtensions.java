package p063G2;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.LocaleManagerCompat;
import com.adguard.android.AdguardApplication;
import p224W3.RespawnConfigurator;
import p323e7.Unit;
import p407m3.Threading;
import p504v1.PlatformRespawnConfigurator;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G2.c, reason: use source file name */
/* JADX INFO: compiled from: ContextExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Landroid/content/Context;", "", "labelIdentifier", "Lkotlin/Function1;", "", "Le7/E;", "onError", "b", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "LW3/e;", "a", "(Landroid/content/Context;)LW3/e;", "localeSource", "c", "(Landroid/content/Context;Landroid/content/Context;)Landroid/content/Context;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ContextExtensions {
    /* JADX INFO: renamed from: a */
    public static final RespawnConfigurator m3748a(Context context) {
        Intrinsics3.m34267g(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        AdguardApplication adguardApplication = applicationContext instanceof AdguardApplication ? (AdguardApplication) applicationContext : null;
        if (adguardApplication != null) {
            return adguardApplication.getRespawnConfigurator();
        }
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics3.m34266f(applicationContext2, "getApplicationContext(...)");
        return new PlatformRespawnConfigurator(applicationContext2, (Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null), null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static final String m3749b(Context context, String labelIdentifier, Function1<? super Throwable, Unit> onError) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(labelIdentifier, "labelIdentifier");
        Intrinsics3.m34267g(onError, "onError");
        try {
            Context contextCreatePackageContext = context.createPackageContext("com.android.settings", 0);
            if (contextCreatePackageContext == null) {
                return null;
            }
            Resources resources = m3750c(contextCreatePackageContext, context).getResources();
            Integer numValueOf = Integer.valueOf(resources.getIdentifier(labelIdentifier, TypedValues.Custom.S_STRING, "com.android.settings"));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return null;
            }
            Intrinsics3.m34264d(resources);
            return resources.getString(numValueOf.intValue());
        } catch (Throwable th) {
            onError.invoke(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Context m3750c(Context context, Context context2) {
        Object objUnwrap = LocaleManagerCompat.getSystemLocales(context2).unwrap();
        LocaleList localeList = objUnwrap instanceof LocaleList ? (LocaleList) objUnwrap : null;
        if (localeList == null || localeList.isEmpty()) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocales(localeList);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics3.m34266f(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }
}
