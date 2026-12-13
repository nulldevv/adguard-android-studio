package p142O1;

import android.content.Context;
import android.content.SharedPreferences;
import p023C2.LocaleSwitchAssistant2;
import p023C2.LocaleSwitchAssistant3;
import p056F5.PerAppLanguageManager2;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O1.a, reason: use source file name */
/* JADX INFO: compiled from: MigrationSplashLocalization.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LO1/a;", "", "<init>", "()V", "Landroid/content/Context;", "baseContext", "a", "(Landroid/content/Context;)Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MigrationSplashLocalization {

    /* JADX INFO: renamed from: a */
    public static final MigrationSplashLocalization f7659a = new MigrationSplashLocalization();

    /* JADX INFO: renamed from: a */
    public final Context m9115a(Context baseContext) {
        Intrinsics3.m34267g(baseContext, "baseContext");
        SharedPreferences sharedPreferences = baseContext.getSharedPreferences("base", 0);
        String string = sharedPreferences.getString(StorageKey2.LanguageCode.getValue(), null);
        String string2 = sharedPreferences.getString(StorageKey2.LanguageAgreedWithSystem.getValue(), null);
        LocaleSwitchAssistant3.Companion companion = LocaleSwitchAssistant3.INSTANCE;
        LocaleSwitchAssistant2 localeSwitchAssistant2M1107b = companion.m1107b(string, string2);
        return new PerAppLanguageManager2(baseContext).m3193a(baseContext, localeSwitchAssistant2M1107b instanceof LocaleSwitchAssistant2.StoredLanguage ? companion.m1106a(((LocaleSwitchAssistant2.StoredLanguage) localeSwitchAssistant2M1107b).getCode()) : null);
    }
}
