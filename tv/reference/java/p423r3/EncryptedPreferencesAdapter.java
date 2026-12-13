package p423r3;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.security.GeneralSecurityException;
import p323h3.StorageKey;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: r3.a, reason: use source file name */
/* JADX INFO: compiled from: EncryptedPreferencesAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m19802d2 = {"Lr3/a;", "Lr3/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", Action.NAME_ATTRIBUTE, "Lkotlin/Function1;", "Lh3/c;", "Lm6/E;", "storageChangedBlock", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "LF2/n;", "u", "()LF2/n;", "e", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EncryptedPreferencesAdapter extends SharedPreferencesAdapter {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final Logger2 f20069f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(EncryptedPreferencesAdapter.class));

    /* JADX INFO: renamed from: r3.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EncryptedPreferencesAdapter.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lr3/a$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", Action.NAME_ATTRIBUTE, "Landroid/content/SharedPreferences;", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;", "b", "LF2/n;", "LOG", "LF2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final SharedPreferences m23722b(Context context, String name) {
            SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(context, name, new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            Intrinsics.m19858e(sharedPreferencesCreate, "create(...)");
            return sharedPreferencesCreate;
        }

        /* JADX INFO: renamed from: c */
        public final SharedPreferences m23723c(Context context, String name) {
            try {
                return m23722b(context, name);
            } catch (GeneralSecurityException e9) {
                EncryptedPreferencesAdapter.f20069f.warn("Can't get access to encrypted preferences, recreating: " + name, e9);
                context.deleteSharedPreferences(name);
                try {
                    return m23722b(context, name);
                } catch (GeneralSecurityException e10) {
                    EncryptedPreferencesAdapter.f20069f.warn("Keystore unavailable, falling back to plain SharedPreferences: " + name, e10);
                    SharedPreferences sharedPreferences = context.getSharedPreferences(name, 0);
                    Intrinsics.m19858e(sharedPreferences, "getSharedPreferences(...)");
                    return sharedPreferences;
                } catch (Exception e11) {
                    EncryptedPreferencesAdapter.f20069f.warn("Keystore unavailable, falling back to plain SharedPreferences: " + name, e11);
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences(name, 0);
                    Intrinsics.m19858e(sharedPreferences2, "getSharedPreferences(...)");
                    return sharedPreferences2;
                }
            } catch (Exception e12) {
                EncryptedPreferencesAdapter.f20069f.warn("Can't get access to encrypted preferences, recreating: " + name, e12);
                context.deleteSharedPreferences(name);
                return m23722b(context, name);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedPreferencesAdapter(Context context, String name, Function1<? super StorageKey, Unit> storageChangedBlock) {
        super(INSTANCE.m23723c(context, name), storageChangedBlock);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(storageChangedBlock, "storageChangedBlock");
    }

    @Override // p423r3.SharedPreferencesAdapter
    /* JADX INFO: renamed from: u */
    public Logger2 mo23720u() {
        return f20069f;
    }
}
