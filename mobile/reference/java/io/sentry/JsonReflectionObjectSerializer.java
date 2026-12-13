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
/* JADX INFO: loaded from: classes3.dex */
public final class JsonReflectionObjectSerializer {

    /* JADX INFO: renamed from: a */
    public final Set<Object> f35665a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final int f35666b;

    public JsonReflectionObjectSerializer(int i10) {
        this.f35666b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final List<Object> m32294a(Collection<?> collection, ILogger iLogger) {
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(m32297d(it.next(), iLogger));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final List<Object> m32295b(Object[] objArr, ILogger iLogger) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(m32297d(obj, iLogger));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, Object> m32296c(Map<?, ?> map, ILogger iLogger) {
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                map2.put(obj.toString(), m32297d(obj2, iLogger));
            } else {
                map2.put(obj.toString(), null);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: d */
    public Object m32297d(Object obj, ILogger iLogger) {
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
            return JsonSerializationUtils.m32739a((AtomicIntegerArray) obj);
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
            return JsonSerializationUtils.m32741c((Calendar) obj);
        }
        if (obj.getClass().isEnum()) {
            return obj.toString();
        }
        if (this.f35665a.contains(obj)) {
            iLogger.mo30037c(SentryLevel.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
            return obj.toString();
        }
        this.f35665a.add(obj);
        try {
            if (this.f35665a.size() > this.f35666b) {
                this.f35665a.remove(obj);
                iLogger.mo30037c(SentryLevel.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            if (obj.getClass().isArray()) {
                string = m32295b((Object[]) obj, iLogger);
            } else if (obj instanceof Collection) {
                string = m32294a((Collection) obj, iLogger);
            } else {
                if (!(obj instanceof Map)) {
                    Map<String, Object> mapM32298e = m32298e(obj, iLogger);
                    if (mapM32298e.isEmpty()) {
                        string = obj.toString();
                    } else {
                        obj2 = mapM32298e;
                    }
                    return obj2;
                }
                string = m32296c((Map) obj, iLogger);
            }
            obj2 = string;
            return obj2;
        } catch (Exception e10) {
            iLogger.mo30036b(SentryLevel.INFO, "Not serializing object due to throwing sub-path.", e10);
        } finally {
            this.f35665a.remove(obj);
        }
    }

    /* JADX INFO: renamed from: e */
    public Map<String, Object> m32298e(Object obj, ILogger iLogger) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap map = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    map.put(name, m32297d(field.get(obj), iLogger));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.mo30037c(SentryLevel.INFO, "Cannot access field " + name + ".", new Object[0]);
                }
            }
        }
        return map;
    }
}
