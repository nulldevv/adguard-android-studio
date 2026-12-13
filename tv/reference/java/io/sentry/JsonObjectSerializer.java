package io.sentry;

import io.sentry.util.JsonSerializationUtils;
import java.net.InetAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: renamed from: io.sentry.o0, reason: use source file name */
/* JADX INFO: compiled from: JsonObjectSerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonObjectSerializer {

    /* JADX INFO: renamed from: a */
    public final JsonReflectionObjectSerializer f15566a;

    public JsonObjectSerializer(int i9) {
        this.f15566a = new JsonReflectionObjectSerializer(i9);
    }

    /* JADX INFO: renamed from: a */
    public void m17703a(ObjectWriter2 objectWriter2, ILogger iLogger, Object obj) {
        if (obj == null) {
            objectWriter2.mo16130k();
            return;
        }
        if (obj instanceof Character) {
            objectWriter2.mo16122c(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            objectWriter2.mo16122c((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            objectWriter2.mo16123d(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            objectWriter2.mo16125f((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            m17705c(objectWriter2, iLogger, (Date) obj);
            return;
        }
        if (obj instanceof TimeZone) {
            m17707e(objectWriter2, iLogger, (TimeZone) obj);
            return;
        }
        if (obj instanceof JsonSerializable3) {
            ((JsonSerializable3) obj).serialize(objectWriter2, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            m17704b(objectWriter2, iLogger, (Collection) obj);
            return;
        }
        if (obj.getClass().isArray()) {
            m17704b(objectWriter2, iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            m17706d(objectWriter2, iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            objectWriter2.mo16122c(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            m17704b(objectWriter2, iLogger, JsonSerializationUtils.m18559a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            objectWriter2.mo16123d(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            objectWriter2.mo16122c(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            objectWriter2.mo16122c(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            objectWriter2.mo16122c(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            objectWriter2.mo16122c(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            m17706d(objectWriter2, iLogger, JsonSerializationUtils.m18561c((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            objectWriter2.mo16122c(obj.toString());
            return;
        }
        try {
            m17703a(objectWriter2, iLogger, this.f15566a.m18117d(obj, iLogger));
        } catch (Exception e9) {
            iLogger.mo15856b(SentryLevel.ERROR, "Failed serializing unknown object.", e9);
            objectWriter2.mo16122c("[OBJECT]");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17704b(ObjectWriter2 objectWriter2, ILogger iLogger, Collection<?> collection) {
        objectWriter2.mo16134o();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            m17703a(objectWriter2, iLogger, it.next());
        }
        objectWriter2.mo16132m();
    }

    /* JADX INFO: renamed from: c */
    public final void m17705c(ObjectWriter2 objectWriter2, ILogger iLogger, Date date) {
        try {
            objectWriter2.mo16122c(DateUtils.m17635g(date));
        } catch (Exception e9) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error when serializing Date", e9);
            objectWriter2.mo16130k();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17706d(ObjectWriter2 objectWriter2, ILogger iLogger, Map<?, ?> map) {
        objectWriter2.mo16131l();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                objectWriter2.mo16133n((String) obj);
                m17703a(objectWriter2, iLogger, map.get(obj));
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: e */
    public final void m17707e(ObjectWriter2 objectWriter2, ILogger iLogger, TimeZone timeZone) {
        try {
            objectWriter2.mo16122c(timeZone.getID());
        } catch (Exception e9) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error when serializing TimeZone", e9);
            objectWriter2.mo16130k();
        }
    }
}
