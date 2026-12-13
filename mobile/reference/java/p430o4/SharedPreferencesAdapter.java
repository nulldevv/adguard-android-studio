package p430o4;

import android.content.SharedPreferences;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p320e4.DecodedValue;
import p320e4.StorageKey;
import p320e4.StorageKeyImpl;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Collections;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o4.e, reason: use source file name */
/* JADX INFO: compiled from: SharedPreferencesAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001\u001fB%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tB%\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001e2\u0006\u0010\u0010\u001a\u00020\u00052\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 JC\u0010$\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\"*\u00020!2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016¢\u0006\u0004\b$\u0010%JC\u0010(\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\"*\u00020&2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b1\u00102J'\u00103\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001eH\u0016¢\u0006\u0004\b3\u00104J+\u00105\u001a\u00020\u0006\"\b\b\u0000\u0010\"*\u00020!2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b5\u00106JA\u00108\u001a\u00020\u0006\"\b\b\u0000\u0010\"*\u00020&2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00018\u00002\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0004H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eH\u0016¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010>R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b/\u0010?\u001a\u0004\b@\u0010A¨\u0006B"}, m34209d2 = {"Lo4/e;", "Lo4/b;", "Landroid/content/SharedPreferences;", "androidPrefs", "Lkotlin/Function1;", "Le4/c;", "Le7/E;", "storageChangedBlock", "<init>", "(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function1;)V", "Lo4/c$a;", "info", "(Lo4/c$a;Lkotlin/jvm/functions/Function1;)V", "LC3/n;", "u", "()LC3/n;", Action.KEY_ATTRIBUTE, "", "defaultValue", "s", "(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "h", "(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "g", "(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;", "", "n", "(Le4/c;Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Le4/c;Ljava/util/Set;)Ljava/util/Set;", "Lx5/e;", "T", "converter", "r", "(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;", "", "deserializer", "c", "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "m", "(Le4/c;Ljava/lang/Boolean;)V", "t", "(Le4/c;Ljava/lang/Integer;)V", "b", "(Le4/c;Ljava/lang/Long;)V", "j", "(Le4/c;Ljava/lang/String;)V", "o", "(Le4/c;Ljava/util/Set;)V", DateTokenConverter.CONVERTER_KEY, "(Le4/c;Lx5/e;)V", "serializer", IntegerTokenConverter.CONVERTER_KEY, "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "l", "(Le4/c;)Z", "f", "()Ljava/util/Set;", "Landroid/content/SharedPreferences;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SharedPreferencesAdapter implements PreferencesAdapter {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f38783d = LoggerFactory.f756a.m1215b(Reflection.m34216b(SharedPreferencesAdapter.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences androidPrefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<StorageKey, Unit> storageChangedBlock;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedPreferencesAdapter(SharedPreferences androidPrefs, Function1<? super StorageKey, Unit> storageChangedBlock) {
        Intrinsics3.m34267g(androidPrefs, "androidPrefs");
        Intrinsics3.m34267g(storageChangedBlock, "storageChangedBlock");
        this.androidPrefs = androidPrefs;
        this.storageChangedBlock = storageChangedBlock;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: a */
    public Set<String> mo9379a(StorageKey key, Set<String> defaultValue) {
        Intrinsics3.m34267g(key, "key");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            return !mo9390l(key) ? defaultValue : this.androidPrefs.getStringSet(key.getValue(), defaultValue);
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting string set value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: b */
    public void mo9380b(StorageKey key, Long value) {
        Intrinsics3.m34267g(key, "key");
        Unit unit = Unit.f31232a;
        Logger2 logger2Mo36298u = mo36298u();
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
            logger2Mo36298u.error("The error occurred while saving long value for key: " + key.getValue(), th);
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: c */
    public <T> T mo9381c(StorageKey key, T defaultValue, Function1<? super String, ? extends T> deserializer) {
        String string;
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializer, "deserializer");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            if (mo9390l(key) && (string = this.androidPrefs.getString(key.getValue(), null)) != null) {
                Intrinsics3.m34264d(string);
                T tInvoke = deserializer.invoke(string);
                return tInvoke == null ? defaultValue : tInvoke;
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting json value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: d */
    public <T extends Countable> void mo9382d(StorageKey key, T value) {
        Intrinsics3.m34267g(key, "key");
        Unit unit = Unit.f31232a;
        Logger2 logger2Mo36298u = mo36298u();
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
            logger2Mo36298u.error("The error occurred while saving enum value for key: " + key.getValue(), th);
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: e */
    public final Function1<StorageKey, Unit> mo9383e() {
        return this.storageChangedBlock;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: f */
    public Set<StorageKey> mo9384f() {
        Set<StorageKey> setM28321d = Sets2.m28321d();
        Logger2 logger2Mo36298u = mo36298u();
        try {
            Set<String> setKeySet = this.androidPrefs.getAll().keySet();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(setKeySet, 10));
            for (String str : setKeySet) {
                Intrinsics3.m34264d(str);
                arrayList.add(new StorageKeyImpl(str));
            }
            return _Collections.m28202d1(arrayList);
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting all keys", th);
            return setM28321d;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: g */
    public Long mo9385g(StorageKey key, Long defaultValue) {
        Intrinsics3.m34267g(key, "key");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            if (mo9390l(key)) {
                return Long.valueOf(this.androidPrefs.getLong(key.getValue(), defaultValue != null ? defaultValue.longValue() : 0L));
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting long value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: h */
    public Integer mo9386h(StorageKey key, Integer defaultValue) {
        Intrinsics3.m34267g(key, "key");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            if (mo9390l(key)) {
                return Integer.valueOf(this.androidPrefs.getInt(key.getValue(), defaultValue != null ? defaultValue.intValue() : 0));
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting int value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: i */
    public <T> void mo9387i(StorageKey key, T value, Function1<? super T, String> serializer) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(serializer, "serializer");
        Unit unit = Unit.f31232a;
        Logger2 logger2Mo36298u = mo36298u();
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
            logger2Mo36298u.error("The error occurred while saving json value for key: " + key.getValue(), th);
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: j */
    public void mo9388j(StorageKey key, String value) {
        Intrinsics3.m34267g(key, "key");
        Unit unit = Unit.f31232a;
        Logger2 logger2Mo36298u = mo36298u();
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
            logger2Mo36298u.error("The error occurred while saving string value for key: " + key.getValue(), th);
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: k */
    public <T extends Countable> DecodedValue<T, Integer> mo9389k(StorageKey storageKey, Function1<? super Integer, ? extends T> function1) {
        return PreferencesAdapter.a.m36303b(this, storageKey, function1);
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: l */
    public boolean mo9390l(StorageKey key) {
        Intrinsics3.m34267g(key, "key");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            return this.androidPrefs.contains(key.getValue());
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while checking existence for key: " + key.getValue(), th);
            return false;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: m */
    public void mo9391m(StorageKey key, Boolean value) {
        Intrinsics3.m34267g(key, "key");
        Unit unit = Unit.f31232a;
        Logger2 logger2Mo36298u = mo36298u();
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
            logger2Mo36298u.error("The error occurred while saving boolean value for key: " + key.getValue(), th);
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: n */
    public String mo9392n(StorageKey key, String defaultValue) {
        Intrinsics3.m34267g(key, "key");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            return !mo9390l(key) ? defaultValue : this.androidPrefs.getString(key.getValue(), defaultValue);
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting string value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: o */
    public void mo9393o(StorageKey key, Set<String> value) {
        Intrinsics3.m34267g(key, "key");
        Unit unit = Unit.f31232a;
        Logger2 logger2Mo36298u = mo36298u();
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
            logger2Mo36298u.error("The error occurred while saving string set value for key: " + key.getValue(), th);
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: p */
    public <T extends Countable> T mo9394p(StorageKey storageKey, Countable.a<T> aVar) {
        return (T) PreferencesAdapter.a.m36302a(this, storageKey, aVar);
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: q */
    public <T extends Countable> DecodedValue<T, Integer> mo9395q(StorageKey storageKey, Countable.a<T> aVar) {
        return PreferencesAdapter.a.m36304c(this, storageKey, aVar);
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: r */
    public <T extends Countable> T mo9396r(StorageKey key, T defaultValue, Function1<? super Integer, ? extends T> converter) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(converter, "converter");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            if (!mo9390l(key)) {
                return defaultValue;
            }
            T tInvoke = converter.invoke(Integer.valueOf(this.androidPrefs.getInt(key.getValue(), defaultValue != null ? defaultValue.getCode() : 0)));
            return tInvoke == null ? defaultValue : tInvoke;
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting enum value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: s */
    public Boolean mo9397s(StorageKey key, Boolean defaultValue) {
        Intrinsics3.m34267g(key, "key");
        Logger2 logger2Mo36298u = mo36298u();
        try {
            if (mo9390l(key)) {
                return Boolean.valueOf(this.androidPrefs.getBoolean(key.getValue(), defaultValue != null ? defaultValue.booleanValue() : false));
            }
            return defaultValue;
        } catch (Throwable th) {
            logger2Mo36298u.error("The error occurred while getting boolean value for key: " + key.getValue(), th);
            return defaultValue;
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: t */
    public void mo9398t(StorageKey key, Integer value) {
        Intrinsics3.m34267g(key, "key");
        Unit unit = Unit.f31232a;
        Logger2 logger2Mo36298u = mo36298u();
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
            logger2Mo36298u.error("The error occurred while saving int value for key: " + key.getValue(), th);
        }
    }

    /* JADX INFO: renamed from: u */
    public Logger2 mo36298u() {
        return f38783d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SharedPreferencesAdapter(AbstractC9808c.a info, Function1<? super StorageKey, Unit> storageChangedBlock) {
        Intrinsics3.m34267g(info, "info");
        Intrinsics3.m34267g(storageChangedBlock, "storageChangedBlock");
        SharedPreferences sharedPreferences = info.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String().getSharedPreferences(info.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), 0);
        Intrinsics3.m34266f(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences, storageChangedBlock);
    }
}
