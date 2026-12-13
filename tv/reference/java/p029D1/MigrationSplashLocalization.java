package p029D1;

import android.content.Context;
import android.content.SharedPreferences;
import p014B4.PerAppLanguageManager;
import p155R1.LocaleSwitchAssistant;
import p155R1.LocaleSwitchAssistant2;
import p391o1.StorageKey2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D1.a, reason: use source file name */
/* JADX INFO: compiled from: MigrationSplashLocalization.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LD1/a;", "", "<init>", "()V", "Landroid/content/Context;", "baseContext", "a", "(Landroid/content/Context;)Landroid/content/Context;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class MigrationSplashLocalization {

    /* JADX INFO: renamed from: a */
    public static final MigrationSplashLocalization f594a = new MigrationSplashLocalization();

    /* JADX INFO: renamed from: a */
    public final Context m747a(Context baseContext) {
        Intrinsics.m19859f(baseContext, "baseContext");
        SharedPreferences sharedPreferences = baseContext.getSharedPreferences("base", 0);
        String string = sharedPreferences.getString(StorageKey2.LanguageCode.getValue(), null);
        String string2 = sharedPreferences.getString(StorageKey2.LanguageAgreedWithSystem.getValue(), null);
        LocaleSwitchAssistant2.Companion companion = LocaleSwitchAssistant2.INSTANCE;
        LocaleSwitchAssistant localeSwitchAssistantM5716b = companion.m5716b(string, string2);
        return new PerAppLanguageManager(baseContext).m374a(baseContext, localeSwitchAssistantM5716b instanceof LocaleSwitchAssistant.StoredLanguage ? companion.m5715a(((LocaleSwitchAssistant.StoredLanguage) localeSwitchAssistantM5716b).getCode()) : null);
    }
}
