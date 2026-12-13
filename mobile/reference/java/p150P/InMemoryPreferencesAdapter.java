package p150P;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import p139N8.StringNumberConversions;
import p139N8.StringNumberConversionsJVM2;
import p320e4.DecodedValue;
import p320e4.StorageKey;
import p320e4.StorageKeyImpl;
import p323e7.Unit;
import p334f7._Collections;
import p430o4.PreferencesAdapter;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: P.a, reason: use source file name */
/* JADX INFO: compiled from: InMemoryPreferencesAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0017*\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0013H\u0016¢\u0006\u0004\b*\u0010+J+\u0010,\u001a\u00020!\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b,\u0010-JA\u0010/\u001a\u00020!\"\b\b\u0000\u0010\u0017*\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00018\u00002\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0018H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0016¢\u0006\u0004\b3\u00104R0\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c05j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c`68\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00107R&\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u00109\u001a\u0004\b:\u0010;¨\u0006="}, m34209d2 = {"LP/a;", "Lo4/b;", "<init>", "()V", "Le4/c;", Action.KEY_ATTRIBUTE, "", "defaultValue", "s", "(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "h", "(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "g", "(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;", "", "n", "(Le4/c;Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Le4/c;Ljava/util/Set;)Ljava/util/Set;", "Lx5/e;", "T", "Lkotlin/Function1;", "converter", "r", "(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;", "", "deserializer", "c", "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "Le7/E;", "m", "(Le4/c;Ljava/lang/Boolean;)V", "t", "(Le4/c;Ljava/lang/Integer;)V", "b", "(Le4/c;Ljava/lang/Long;)V", "j", "(Le4/c;Ljava/lang/String;)V", "o", "(Le4/c;Ljava/util/Set;)V", DateTokenConverter.CONVERTER_KEY, "(Le4/c;Lx5/e;)V", "serializer", IntegerTokenConverter.CONVERTER_KEY, "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "l", "(Le4/c;)Z", "f", "()Ljava/util/Set;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "map", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "storageChangedBlock", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class InMemoryPreferencesAdapter implements PreferencesAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<String, Object> map = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<StorageKey, Unit> storageChangedBlock = a.f7986e;

    /* JADX INFO: renamed from: P.a$a */
    /* JADX INFO: compiled from: InMemoryPreferencesAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le4/c;", "<anonymous parameter 0>", "Le7/E;", "a", "(Le4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<StorageKey, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f7986e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m9399a(StorageKey storageKey) {
            Intrinsics3.m34267g(storageKey, "<anonymous parameter 0>");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageKey storageKey) {
            m9399a(storageKey);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Set<java.lang.String>] */
    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: a */
    public Set<String> mo9379a(StorageKey key, Set<String> defaultValue) {
        Set setM28202d1;
        Intrinsics3.m34267g(key, "key");
        Object obj = this.map.get(key.getValue());
        Object obj2 = null;
        if (obj != null) {
            Intrinsics3.m34264d(obj);
            boolean z9 = obj instanceof Set;
            Object obj3 = (Set) (!z9 ? null : obj);
            if (obj3 != null) {
                obj2 = obj3;
            } else {
                KClass kClassM34216b = Reflection.m34216b(Set.class);
                if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(String.class))) {
                    obj2 = (Set) (obj instanceof String ? (String) obj : null);
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Integer.TYPE))) {
                    if (obj instanceof Number) {
                        obj2 = (Set) Integer.valueOf(((Number) obj).intValue());
                    } else if (obj instanceof String) {
                        obj2 = (Set) StringNumberConversions.m8974m((String) obj);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Long.TYPE))) {
                    if (obj instanceof Number) {
                        obj2 = (Set) Long.valueOf(((Number) obj).longValue());
                    } else if (obj instanceof String) {
                        obj2 = (Set) StringNumberConversions.m8976o((String) obj);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Float.TYPE))) {
                    if (obj instanceof Number) {
                        obj2 = (Set) Float.valueOf(((Number) obj).floatValue());
                    } else if (obj instanceof String) {
                        obj2 = (Set) StringNumberConversionsJVM2.m8972k((String) obj);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Double.TYPE))) {
                    if (obj instanceof Number) {
                        obj2 = (Set) Double.valueOf(((Number) obj).doubleValue());
                    } else if (obj instanceof String) {
                        obj2 = (Set) StringNumberConversionsJVM2.m8971j((String) obj);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Boolean.TYPE))) {
                    if (obj instanceof Boolean) {
                        obj2 = (Set) obj;
                    } else if (obj instanceof String) {
                        String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
                        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                        if (Intrinsics3.m34262b(lowerCase, "true")) {
                            obj2 = (Set) Boolean.TRUE;
                        } else if (Intrinsics3.m34262b(lowerCase, "false")) {
                            obj2 = (Set) Boolean.FALSE;
                        }
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Set.class))) {
                    if (z9) {
                        setM28202d1 = (Set) obj;
                    } else {
                        setM28202d1 = obj instanceof Collection ? _Collections.m28202d1((Iterable) obj) : null;
                    }
                    if (setM28202d1 != null) {
                        boolean z10 = true;
                        if (!setM28202d1.isEmpty()) {
                            Iterator it = setM28202d1.iterator();
                            while (it.hasNext()) {
                                if (!(it.next() instanceof String)) {
                                    z10 = false;
                                    break;
                                }
                            }
                        }
                        if (z10) {
                            obj2 = setM28202d1;
                        }
                    }
                }
            }
        }
        return obj2 == null ? defaultValue : obj2;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: b */
    public void mo9380b(StorageKey key, Long value) {
        Intrinsics3.m34267g(key, "key");
        if (value != null) {
            this.map.put(key.getValue(), value);
        } else {
            this.map.remove(key.getValue());
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: c */
    public <T> T mo9381c(StorageKey key, T defaultValue, Function1<? super String, ? extends T> deserializer) {
        T tInvoke;
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializer, "deserializer");
        String strMo9392n = mo9392n(key, null);
        return (strMo9392n == null || (tInvoke = deserializer.invoke(strMo9392n)) == null) ? defaultValue : tInvoke;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: d */
    public <T extends Countable> void mo9382d(StorageKey key, T value) {
        Intrinsics3.m34267g(key, "key");
        if (value != null) {
            this.map.put(key.getValue(), Integer.valueOf(value.getCode()));
        } else {
            this.map.remove(key.getValue());
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: e */
    public Function1<StorageKey, Unit> mo9383e() {
        return this.storageChangedBlock;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: f */
    public Set<StorageKey> mo9384f() {
        Set<String> setKeySet = this.map.keySet();
        Intrinsics3.m34266f(setKeySet, "<get-keys>(...)");
        HashSet hashSet = new HashSet();
        for (String str : setKeySet) {
            Intrinsics3.m34264d(str);
            hashSet.add(new StorageKeyImpl(str));
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: g */
    public Long mo9385g(StorageKey key, Long defaultValue) {
        Set setM28202d1;
        Intrinsics3.m34267g(key, "key");
        Object obj = this.map.get(key.getValue());
        Object objM8976o = null;
        Long l10 = obj instanceof Long ? (Long) obj : null;
        if (l10 != null) {
            return l10;
        }
        Object obj2 = this.map.get(key.getValue());
        if (obj2 != null) {
            Intrinsics3.m34264d(obj2);
            Object obj3 = (Long) (!(obj2 instanceof Long) ? null : obj2);
            if (obj3 != null) {
                objM8976o = obj3;
            } else {
                KClass kClassM34216b = Reflection.m34216b(Long.class);
                if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(String.class))) {
                    objM8976o = (Long) (obj2 instanceof String ? (String) obj2 : null);
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Integer.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8976o = (Long) Integer.valueOf(((Number) obj2).intValue());
                    } else if (obj2 instanceof String) {
                        objM8976o = (Long) StringNumberConversions.m8974m((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Long.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8976o = Long.valueOf(((Number) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        objM8976o = StringNumberConversions.m8976o((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Float.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8976o = (Long) Float.valueOf(((Number) obj2).floatValue());
                    } else if (obj2 instanceof String) {
                        objM8976o = (Long) StringNumberConversionsJVM2.m8972k((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Double.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8976o = (Long) Double.valueOf(((Number) obj2).doubleValue());
                    } else if (obj2 instanceof String) {
                        objM8976o = (Long) StringNumberConversionsJVM2.m8971j((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Boolean.TYPE))) {
                    if (obj2 instanceof Boolean) {
                        objM8976o = (Long) obj2;
                    } else if (obj2 instanceof String) {
                        String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                        if (Intrinsics3.m34262b(lowerCase, "true")) {
                            objM8976o = (Long) Boolean.TRUE;
                        } else if (Intrinsics3.m34262b(lowerCase, "false")) {
                            objM8976o = (Long) Boolean.FALSE;
                        }
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Set.class))) {
                    if (obj2 instanceof Set) {
                        setM28202d1 = (Set) obj2;
                    } else {
                        setM28202d1 = obj2 instanceof Collection ? _Collections.m28202d1((Iterable) obj2) : null;
                    }
                    if (setM28202d1 != null) {
                        boolean z9 = true;
                        if (!setM28202d1.isEmpty()) {
                            Iterator it = setM28202d1.iterator();
                            while (it.hasNext()) {
                                if (!(it.next() instanceof String)) {
                                    z9 = false;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            objM8976o = (Long) setM28202d1;
                        }
                    }
                }
            }
        }
        return objM8976o == null ? defaultValue : objM8976o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: h */
    public Integer mo9386h(StorageKey key, Integer defaultValue) {
        Set setM28202d1;
        Intrinsics3.m34267g(key, "key");
        Object obj = this.map.get(key.getValue());
        Object objM8974m = null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num;
        }
        Object obj2 = this.map.get(key.getValue());
        if (obj2 != null) {
            Intrinsics3.m34264d(obj2);
            Object obj3 = (Integer) (!(obj2 instanceof Integer) ? null : obj2);
            if (obj3 != null) {
                objM8974m = obj3;
            } else {
                KClass kClassM34216b = Reflection.m34216b(Integer.class);
                if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(String.class))) {
                    objM8974m = (Integer) (obj2 instanceof String ? (String) obj2 : null);
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Integer.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8974m = Integer.valueOf(((Number) obj2).intValue());
                    } else if (obj2 instanceof String) {
                        objM8974m = StringNumberConversions.m8974m((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Long.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8974m = (Integer) Long.valueOf(((Number) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        objM8974m = (Integer) StringNumberConversions.m8976o((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Float.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8974m = (Integer) Float.valueOf(((Number) obj2).floatValue());
                    } else if (obj2 instanceof String) {
                        objM8974m = (Integer) StringNumberConversionsJVM2.m8972k((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Double.TYPE))) {
                    if (obj2 instanceof Number) {
                        objM8974m = (Integer) Double.valueOf(((Number) obj2).doubleValue());
                    } else if (obj2 instanceof String) {
                        objM8974m = (Integer) StringNumberConversionsJVM2.m8971j((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Boolean.TYPE))) {
                    if (obj2 instanceof Boolean) {
                        objM8974m = (Integer) obj2;
                    } else if (obj2 instanceof String) {
                        String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                        if (Intrinsics3.m34262b(lowerCase, "true")) {
                            objM8974m = (Integer) Boolean.TRUE;
                        } else if (Intrinsics3.m34262b(lowerCase, "false")) {
                            objM8974m = (Integer) Boolean.FALSE;
                        }
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Set.class))) {
                    if (obj2 instanceof Set) {
                        setM28202d1 = (Set) obj2;
                    } else {
                        setM28202d1 = obj2 instanceof Collection ? _Collections.m28202d1((Iterable) obj2) : null;
                    }
                    if (setM28202d1 != null) {
                        boolean z9 = true;
                        if (!setM28202d1.isEmpty()) {
                            Iterator it = setM28202d1.iterator();
                            while (it.hasNext()) {
                                if (!(it.next() instanceof String)) {
                                    z9 = false;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            objM8974m = (Integer) setM28202d1;
                        }
                    }
                }
            }
        }
        return objM8974m == null ? defaultValue : objM8974m;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: i */
    public <T> void mo9387i(StorageKey key, T value, Function1<? super T, String> serializer) {
        String strInvoke;
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(serializer, "serializer");
        if (value == null || (strInvoke = serializer.invoke(value)) == null) {
            this.map.remove(key.getValue());
        } else {
            this.map.put(key.getValue(), strInvoke);
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: j */
    public void mo9388j(StorageKey key, String value) {
        Intrinsics3.m34267g(key, "key");
        if (value != null) {
            this.map.put(key.getValue(), value);
        } else {
            this.map.remove(key.getValue());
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
        return this.map.containsKey(key.getValue());
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: m */
    public void mo9391m(StorageKey key, Boolean value) {
        Intrinsics3.m34267g(key, "key");
        if (value != null) {
            this.map.put(key.getValue(), value);
        } else {
            this.map.remove(key.getValue());
        }
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: n */
    public String mo9392n(StorageKey key, String defaultValue) {
        Set setM28202d1;
        Intrinsics3.m34267g(key, "key");
        Object obj = this.map.get(key.getValue());
        String str = null;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            return str2;
        }
        Object obj2 = this.map.get(key.getValue());
        if (obj2 != null) {
            Intrinsics3.m34264d(obj2);
            boolean z9 = obj2 instanceof String;
            String str3 = (String) (!z9 ? null : obj2);
            if (str3 != null) {
                str = str3;
            } else {
                KClass kClassM34216b = Reflection.m34216b(String.class);
                if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(String.class))) {
                    if (z9) {
                        str = (String) obj2;
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Integer.TYPE))) {
                    if (obj2 instanceof Number) {
                        str = (String) Integer.valueOf(((Number) obj2).intValue());
                    } else if (z9) {
                        str = (String) StringNumberConversions.m8974m((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Long.TYPE))) {
                    if (obj2 instanceof Number) {
                        str = (String) Long.valueOf(((Number) obj2).longValue());
                    } else if (z9) {
                        str = (String) StringNumberConversions.m8976o((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Float.TYPE))) {
                    if (obj2 instanceof Number) {
                        str = (String) Float.valueOf(((Number) obj2).floatValue());
                    } else if (z9) {
                        str = (String) StringNumberConversionsJVM2.m8972k((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Double.TYPE))) {
                    if (obj2 instanceof Number) {
                        str = (String) Double.valueOf(((Number) obj2).doubleValue());
                    } else if (z9) {
                        str = (String) StringNumberConversionsJVM2.m8971j((String) obj2);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Boolean.TYPE))) {
                    if (obj2 instanceof Boolean) {
                        str = (String) obj2;
                    } else if (z9) {
                        String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                        if (Intrinsics3.m34262b(lowerCase, "true")) {
                            str = (String) Boolean.TRUE;
                        } else if (Intrinsics3.m34262b(lowerCase, "false")) {
                            str = (String) Boolean.FALSE;
                        }
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Set.class))) {
                    if (obj2 instanceof Set) {
                        setM28202d1 = (Set) obj2;
                    } else {
                        setM28202d1 = obj2 instanceof Collection ? _Collections.m28202d1((Iterable) obj2) : null;
                    }
                    if (setM28202d1 != null) {
                        boolean z10 = true;
                        if (!setM28202d1.isEmpty()) {
                            Iterator it = setM28202d1.iterator();
                            while (it.hasNext()) {
                                if (!(it.next() instanceof String)) {
                                    z10 = false;
                                    break;
                                }
                            }
                        }
                        if (z10) {
                            str = (String) setM28202d1;
                        }
                    }
                }
            }
        }
        return str == null ? defaultValue : str;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: o */
    public void mo9393o(StorageKey key, Set<String> value) {
        Intrinsics3.m34267g(key, "key");
        if (value != null) {
            this.map.put(key.getValue(), value);
        } else {
            this.map.remove(key.getValue());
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
        T tInvoke;
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(converter, "converter");
        Integer numMo9386h = mo9386h(key, null);
        return (numMo9386h == null || (tInvoke = converter.invoke(numMo9386h)) == null) ? defaultValue : tInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: s */
    public Boolean mo9397s(StorageKey key, Boolean defaultValue) {
        Set setM28202d1;
        Intrinsics3.m34267g(key, "key");
        Object obj = this.map.get(key.getValue());
        Object obj2 = null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool;
        }
        Object obj3 = this.map.get(key.getValue());
        if (obj3 != null) {
            Intrinsics3.m34264d(obj3);
            boolean z9 = obj3 instanceof Boolean;
            Object obj4 = (Boolean) (!z9 ? null : obj3);
            if (obj4 != null) {
                obj2 = obj4;
            } else {
                KClass kClassM34216b = Reflection.m34216b(Boolean.class);
                if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(String.class))) {
                    obj2 = (Boolean) (obj3 instanceof String ? (String) obj3 : null);
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Integer.TYPE))) {
                    if (obj3 instanceof Number) {
                        obj2 = (Boolean) Integer.valueOf(((Number) obj3).intValue());
                    } else if (obj3 instanceof String) {
                        obj2 = (Boolean) StringNumberConversions.m8974m((String) obj3);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Long.TYPE))) {
                    if (obj3 instanceof Number) {
                        obj2 = (Boolean) Long.valueOf(((Number) obj3).longValue());
                    } else if (obj3 instanceof String) {
                        obj2 = (Boolean) StringNumberConversions.m8976o((String) obj3);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Float.TYPE))) {
                    if (obj3 instanceof Number) {
                        obj2 = (Boolean) Float.valueOf(((Number) obj3).floatValue());
                    } else if (obj3 instanceof String) {
                        obj2 = (Boolean) StringNumberConversionsJVM2.m8972k((String) obj3);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Double.TYPE))) {
                    if (obj3 instanceof Number) {
                        obj2 = (Boolean) Double.valueOf(((Number) obj3).doubleValue());
                    } else if (obj3 instanceof String) {
                        obj2 = (Boolean) StringNumberConversionsJVM2.m8971j((String) obj3);
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Boolean.TYPE))) {
                    if (z9) {
                        obj2 = (Boolean) obj3;
                    } else if (obj3 instanceof String) {
                        String lowerCase = ((String) obj3).toLowerCase(Locale.ROOT);
                        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                        if (Intrinsics3.m34262b(lowerCase, "true")) {
                            obj2 = Boolean.TRUE;
                        } else if (Intrinsics3.m34262b(lowerCase, "false")) {
                            obj2 = Boolean.FALSE;
                        }
                    }
                } else if (Intrinsics3.m34262b(kClassM34216b, Reflection.m34216b(Set.class))) {
                    if (obj3 instanceof Set) {
                        setM28202d1 = (Set) obj3;
                    } else {
                        setM28202d1 = obj3 instanceof Collection ? _Collections.m28202d1((Iterable) obj3) : null;
                    }
                    if (setM28202d1 != null) {
                        boolean z10 = true;
                        if (!setM28202d1.isEmpty()) {
                            Iterator it = setM28202d1.iterator();
                            while (it.hasNext()) {
                                if (!(it.next() instanceof String)) {
                                    z10 = false;
                                    break;
                                }
                            }
                        }
                        if (z10) {
                            obj2 = (Boolean) setM28202d1;
                        }
                    }
                }
            }
        }
        return obj2 == null ? defaultValue : obj2;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: t */
    public void mo9398t(StorageKey key, Integer value) {
        Intrinsics3.m34267g(key, "key");
        if (value != null) {
            this.map.put(key.getValue(), value);
        } else {
            this.map.remove(key.getValue());
        }
    }
}
