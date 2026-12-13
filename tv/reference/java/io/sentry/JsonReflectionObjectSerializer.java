package io.sentry;

import io.sentry.util.JsonSerializationUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: io.sentry.q0, reason: use source file name */
/* JADX INFO: compiled from: JsonReflectionObjectSerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonReflectionObjectSerializer {

    /* JADX INFO: renamed from: a */
    public final Set<Object> f15813a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final int f15814b;

    public JsonReflectionObjectSerializer(int i9) {
        this.f15814b = i9;
    }

    /* JADX INFO: renamed from: a */
    public final List<Object> m18114a(Collection<?> collection, ILogger iLogger) {
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(m18117d(it.next(), iLogger));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final List<Object> m18115b(Object[] objArr, ILogger iLogger) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(m18117d(obj, iLogger));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, Object> m18116c(Map<?, ?> map, ILogger iLogger) {
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                map2.put(obj.toString(), m18117d(obj2, iLogger));
            } else {
                map2.put(obj.toString(), null);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: d */
    public Object m18117d(Object obj, ILogger iLogger) {
        Object string;
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        if (obj instanceof AtomicIntegerArray) {
            return JsonSerializationUtils.m18559a((AtomicIntegerArray) obj);
        }
        if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
        if (obj instanceof URI) {
            return obj.toString();
        }
        if (obj instanceof InetAddress) {
            return obj.toString();
        }
        if (obj instanceof UUID) {
            return obj.toString();
        }
        if (obj instanceof Currency) {
            return obj.toString();
        }
        if (obj instanceof Calendar) {
            return JsonSerializationUtils.m18561c((Calendar) obj);
        }
        if (obj.getClass().isEnum()) {
            return obj.toString();
        }
        if (this.f15813a.contains(obj)) {
            iLogger.mo15857c(SentryLevel.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
            return obj.toString();
        }
        this.f15813a.add(obj);
        try {
            if (this.f15813a.size() > this.f15814b) {
                this.f15813a.remove(obj);
                iLogger.mo15857c(SentryLevel.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            if (obj.getClass().isArray()) {
                string = m18115b((Object[]) obj, iLogger);
            } else if (obj instanceof Collection) {
                string = m18114a((Collection) obj, iLogger);
            } else {
                if (!(obj instanceof Map)) {
                    Map<String, Object> mapM18118e = m18118e(obj, iLogger);
                    if (mapM18118e.isEmpty()) {
                        string = obj.toString();
                    } else {
                        obj2 = mapM18118e;
                    }
                    return obj2;
                }
                string = m18116c((Map) obj, iLogger);
            }
            obj2 = string;
            return obj2;
        } catch (Exception e9) {
            iLogger.mo15856b(SentryLevel.INFO, "Not serializing object due to throwing sub-path.", e9);
        } finally {
            this.f15813a.remove(obj);
        }
    }

    /* JADX INFO: renamed from: e */
    public Map<String, Object> m18118e(Object obj, ILogger iLogger) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap map = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    map.put(name, m18117d(field.get(obj), iLogger));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.mo15857c(SentryLevel.INFO, "Cannot access field " + name + ".", new Object[0]);
                }
            }
        }
        return map;
    }
}
