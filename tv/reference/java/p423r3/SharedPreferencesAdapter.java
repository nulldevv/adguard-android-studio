package p423r3;

import android.content.SharedPreferences;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Set;
import p323h3.DecodedValue;
import p323h3.StorageKey;
import p323h3.StorageKeyImpl;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6.Sets2;
import p386n6._Collections;
import p444t4.Countable;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: r3.e, reason: use source file name */
/* JADX INFO: compiled from: SharedPreferencesAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0016\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0013B%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tB%\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001e2\u0006\u0010\u0010\u001a\u00020\u00052\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 JC\u0010$\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\"*\u00020!2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016¢\u0006\u0004\b$\u0010%JC\u0010(\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\"*\u00020&2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b1\u00102J'\u00103\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001eH\u0016¢\u0006\u0004\b3\u00104J+\u00105\u001a\u00020\u0006\"\b\b\u0000\u0010\"*\u00020!2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b5\u00106JA\u00108\u001a\u00020\u0006\"\b\b\u0000\u0010\"*\u00020&2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00018\u00002\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0004H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eH\u0016¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b:\u0010?\u001a\u0004\b@\u0010A¨\u0006B"}, m19802d2 = {"Lr3/e;", "Lr3/b;", "Landroid/content/SharedPreferences;", "androidPrefs", "Lkotlin/Function1;", "Lh3/c;", "Lm6/E;", "storageChangedBlock", "<init>", "(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function1;)V", "Lr3/c$a;", "info", "(Lr3/c$a;Lkotlin/jvm/functions/Function1;)V", "LF2/n;", "u", "()LF2/n;", Action.KEY_ATTRIBUTE, "", "defaultValue", "a", "(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "p", "(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "e", "(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;", "", "c", "(Lh3/c;Ljava/lang/String;)Ljava/lang/String;", "", DateTokenConverter.CONVERTER_KEY, "(Lh3/c;Ljava/util/Set;)Ljava/util/Set;", "Lt4/e;", "T", "converter", IntegerTokenConverter.CONVERTER_KEY, "(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e;", "", "deserializer", "o", "(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "q", "(Lh3/c;Ljava/lang/Boolean;)V", "n", "(Lh3/c;Ljava/lang/Integer;)V", "g", "(Lh3/c;Ljava/lang/Long;)V", "r", "(Lh3/c;Ljava/lang/String;)V", "f", "(Lh3/c;Ljava/util/Set;)V", "t", "(Lh3/c;Lt4/e;)V", "serializer", "s", "(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "b", "(Lh3/c;)Z", "l", "()Ljava/util/Set;", "Landroid/content/SharedPreferences;", "Lkotlin/jvm/functions/Function1;", "h", "()Lkotlin/jvm/functions/Function1;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class SharedPreferencesAdapter implements PreferencesAdapter {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f20077d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(SharedPreferencesAdapter.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences androidPrefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<StorageKey, Unit> storageChangedBlock;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedPreferencesAdapter(SharedPreferences androidPrefs, Function1<? super StorageKey, Unit> storageChangedBlock) {
        Intrinsics.m19859f(androidPrefs, "androidPrefs");
        Intrinsics.m19859f(storageChangedBlock, "storageChangedBlock");
        this.androidPrefs = androidPrefs;
        this.storageChangedBlock = storageChangedBlock;
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: a */
    public Boolean mo18780a(StorageKey key, Boolean defaultValue) {
        Intrinsics.m19859f(key, "key");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            if (mo18781b(key)) {
                return Boolean.valueOf(this.androidPrefs.getBoolean(key.getValue(), defaultValue != null ? defaultValue.booleanValue() : false));
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting boolean value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: b */
    public boolean mo18781b(StorageKey key) {
        Intrinsics.m19859f(key, "key");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            return this.androidPrefs.contains(key.getValue());
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while checking existence for key: " + key.getValue(), th);
            return false;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: c */
    public String mo18782c(StorageKey key, String defaultValue) {
        Intrinsics.m19859f(key, "key");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            return !mo18781b(key) ? defaultValue : this.androidPrefs.getString(key.getValue(), defaultValue);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting string value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: d */
    public Set<String> mo18783d(StorageKey key, Set<String> defaultValue) {
        Intrinsics.m19859f(key, "key");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            return !mo18781b(key) ? defaultValue : this.androidPrefs.getStringSet(key.getValue(), defaultValue);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting string set value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: e */
    public Long mo18784e(StorageKey key, Long defaultValue) {
        Intrinsics.m19859f(key, "key");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            if (mo18781b(key)) {
                return Long.valueOf(this.androidPrefs.getLong(key.getValue(), defaultValue != null ? defaultValue.longValue() : 0L));
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting long value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: f */
    public void mo18785f(StorageKey key, Set<String> value) {
        Intrinsics.m19859f(key, "key");
        Unit unit = Unit.f18551a;
        Logger2 logger2Mo23720u = mo23720u();
        try {
            SharedPreferences.Editor editorEdit = this.androidPrefs.edit();
            if (value == null) {
                editorEdit.remove(key.getValue());
            } else {
                editorEdit.putStringSet(key.getValue(), value);
            }
            editorEdit.apply();
            this.storageChangedBlock.invoke(key);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while saving string set value for key: " + key.getValue(), th);
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: g */
    public void mo18786g(StorageKey key, Long value) {
        Intrinsics.m19859f(key, "key");
        Unit unit = Unit.f18551a;
        Logger2 logger2Mo23720u = mo23720u();
        try {
            SharedPreferences.Editor editorEdit = this.androidPrefs.edit();
            if (value == null) {
                editorEdit.remove(key.getValue());
            } else {
                editorEdit.putLong(key.getValue(), value.longValue());
            }
            editorEdit.apply();
            this.storageChangedBlock.invoke(key);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while saving long value for key: " + key.getValue(), th);
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: h */
    public final Function1<StorageKey, Unit> mo18787h() {
        return this.storageChangedBlock;
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: i */
    public <T extends Countable> T mo18788i(StorageKey key, T defaultValue, Function1<? super Integer, ? extends T> converter) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(converter, "converter");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            if (!mo18781b(key)) {
                return defaultValue;
            }
            T tInvoke = converter.invoke(Integer.valueOf(this.androidPrefs.getInt(key.getValue(), defaultValue != null ? defaultValue.getCode() : 0)));
            return tInvoke == null ? defaultValue : tInvoke;
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting enum value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: j */
    public <T extends Countable> T mo18789j(StorageKey storageKey, Countable.a<T> aVar) {
        return (T) PreferencesAdapter.a.m23724a(this, storageKey, aVar);
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: k */
    public <T extends Countable> DecodedValue<T, Integer> mo18790k(StorageKey storageKey, Countable.a<T> aVar) {
        return PreferencesAdapter.a.m23726c(this, storageKey, aVar);
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: l */
    public Set<StorageKey> mo18791l() {
        Set<StorageKey> setM22029d = Sets2.m22029d();
        Logger2 logger2Mo23720u = mo23720u();
        try {
            Set<String> setKeySet = this.androidPrefs.getAll().keySet();
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(setKeySet, 10));
            for (String str : setKeySet) {
                Intrinsics.m19856c(str);
                arrayList.add(new StorageKeyImpl(str));
            }
            return _Collections.m21910d1(arrayList);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting all keys", th);
            return setM22029d;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: m */
    public <T extends Countable> DecodedValue<T, Integer> mo18792m(StorageKey storageKey, Function1<? super Integer, ? extends T> function1) {
        return PreferencesAdapter.a.m23725b(this, storageKey, function1);
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: n */
    public void mo18793n(StorageKey key, Integer value) {
        Intrinsics.m19859f(key, "key");
        Unit unit = Unit.f18551a;
        Logger2 logger2Mo23720u = mo23720u();
        try {
            SharedPreferences.Editor editorEdit = this.androidPrefs.edit();
            if (value == null) {
                editorEdit.remove(key.getValue());
            } else {
                editorEdit.putInt(key.getValue(), value.intValue());
            }
            editorEdit.apply();
            this.storageChangedBlock.invoke(key);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while saving int value for key: " + key.getValue(), th);
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: o */
    public <T> T mo18794o(StorageKey key, T defaultValue, Function1<? super String, ? extends T> deserializer) {
        String string;
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializer, "deserializer");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            if (mo18781b(key) && (string = this.androidPrefs.getString(key.getValue(), null)) != null) {
                Intrinsics.m19856c(string);
                T tInvoke = deserializer.invoke(string);
                return tInvoke == null ? defaultValue : tInvoke;
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting json value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: p */
    public Integer mo18795p(StorageKey key, Integer defaultValue) {
        Intrinsics.m19859f(key, "key");
        Logger2 logger2Mo23720u = mo23720u();
        try {
            if (mo18781b(key)) {
                return Integer.valueOf(this.androidPrefs.getInt(key.getValue(), defaultValue != null ? defaultValue.intValue() : 0));
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while getting int value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: q */
    public void mo18796q(StorageKey key, Boolean value) {
        Intrinsics.m19859f(key, "key");
        Unit unit = Unit.f18551a;
        Logger2 logger2Mo23720u = mo23720u();
        try {
            SharedPreferences.Editor editorEdit = this.androidPrefs.edit();
            if (value == null) {
                editorEdit.remove(key.getValue());
            } else {
                editorEdit.putBoolean(key.getValue(), value.booleanValue());
            }
            editorEdit.apply();
            this.storageChangedBlock.invoke(key);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while saving boolean value for key: " + key.getValue(), th);
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: r */
    public void mo18797r(StorageKey key, String value) {
        Intrinsics.m19859f(key, "key");
        Unit unit = Unit.f18551a;
        Logger2 logger2Mo23720u = mo23720u();
        try {
            SharedPreferences.Editor editorEdit = this.androidPrefs.edit();
            if (value == null) {
                editorEdit.remove(key.getValue());
            } else {
                editorEdit.putString(key.getValue(), value);
            }
            editorEdit.apply();
            this.storageChangedBlock.invoke(key);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while saving string value for key: " + key.getValue(), th);
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: s */
    public <T> void mo18798s(StorageKey key, T value, Function1<? super T, String> serializer) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(serializer, "serializer");
        Unit unit = Unit.f18551a;
        Logger2 logger2Mo23720u = mo23720u();
        try {
            SharedPreferences.Editor editorEdit = this.androidPrefs.edit();
            boolean z9 = true;
            if (value == null) {
                editorEdit.remove(key.getValue());
            } else {
                String strInvoke = serializer.invoke(value);
                if (strInvoke == null) {
                    z9 = false;
                } else {
                    editorEdit.putString(key.getValue(), strInvoke);
                }
            }
            editorEdit.apply();
            if (z9) {
                this.storageChangedBlock.invoke(key);
            }
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while saving json value for key: " + key.getValue(), th);
        }
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: t */
    public <T extends Countable> void mo18799t(StorageKey key, T value) {
        Intrinsics.m19859f(key, "key");
        Unit unit = Unit.f18551a;
        Logger2 logger2Mo23720u = mo23720u();
        try {
            SharedPreferences.Editor editorEdit = this.androidPrefs.edit();
            if (value == null) {
                editorEdit.remove(key.getValue());
            } else {
                editorEdit.putInt(key.getValue(), value.getCode());
            }
            editorEdit.apply();
            this.storageChangedBlock.invoke(key);
        } catch (Throwable th) {
            logger2Mo23720u.error("The error occurred while saving enum value for key: " + key.getValue(), th);
        }
    }

    /* JADX INFO: renamed from: u */
    public Logger2 mo23720u() {
        return f20077d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SharedPreferencesAdapter(AbstractC7007c.a info, Function1<? super StorageKey, Unit> storageChangedBlock) {
        Intrinsics.m19859f(info, "info");
        Intrinsics.m19859f(storageChangedBlock, "storageChangedBlock");
        SharedPreferences sharedPreferences = info.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String().getSharedPreferences(info.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), 0);
        Intrinsics.m19858e(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences, storageChangedBlock);
    }
}
