package p430o4;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.security.GeneralSecurityException;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p320e4.StorageKey;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o4.a, reason: use source file name */
/* JADX INFO: compiled from: EncryptedPreferencesAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"Lo4/a;", "Lo4/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", Action.NAME_ATTRIBUTE, "Lkotlin/Function1;", "Le4/c;", "Le7/E;", "storageChangedBlock", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "LC3/n;", "u", "()LC3/n;", "e", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EncryptedPreferencesAdapter extends SharedPreferencesAdapter {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final Logger2 f38775f = LoggerFactory.f756a.m1215b(Reflection.m34216b(EncryptedPreferencesAdapter.class));

    /* JADX INFO: renamed from: o4.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EncryptedPreferencesAdapter.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lo4/a$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", Action.NAME_ATTRIBUTE, "Landroid/content/SharedPreferences;", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;", "b", "LC3/n;", "LOG", "LC3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final SharedPreferences m36300b(Context context, String name) {
            SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(context, name, new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            Intrinsics3.m34266f(sharedPreferencesCreate, "create(...)");
            return sharedPreferencesCreate;
        }

        /* JADX INFO: renamed from: c */
        public final SharedPreferences m36301c(Context context, String name) {
            try {
                return m36300b(context, name);
            } catch (GeneralSecurityException e10) {
                EncryptedPreferencesAdapter.f38775f.warn("Can't get access to encrypted preferences, recreating: " + name, e10);
                context.deleteSharedPreferences(name);
                try {
                    return m36300b(context, name);
                } catch (GeneralSecurityException e11) {
                    EncryptedPreferencesAdapter.f38775f.warn("Keystore unavailable, falling back to plain SharedPreferences: " + name, e11);
                    SharedPreferences sharedPreferences = context.getSharedPreferences(name, 0);
                    Intrinsics3.m34266f(sharedPreferences, "getSharedPreferences(...)");
                    return sharedPreferences;
                } catch (Exception e12) {
                    EncryptedPreferencesAdapter.f38775f.warn("Keystore unavailable, falling back to plain SharedPreferences: " + name, e12);
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences(name, 0);
                    Intrinsics3.m34266f(sharedPreferences2, "getSharedPreferences(...)");
                    return sharedPreferences2;
                }
            } catch (Exception e13) {
                EncryptedPreferencesAdapter.f38775f.warn("Can't get access to encrypted preferences, recreating: " + name, e13);
                context.deleteSharedPreferences(name);
                return m36300b(context, name);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedPreferencesAdapter(Context context, String name, Function1<? super StorageKey, Unit> storageChangedBlock) {
        super(INSTANCE.m36301c(context, name), storageChangedBlock);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(storageChangedBlock, "storageChangedBlock");
    }

    @Override // p430o4.SharedPreferencesAdapter
    /* JADX INFO: renamed from: u */
    public Logger2 mo36298u() {
        return f38775f;
    }
}
