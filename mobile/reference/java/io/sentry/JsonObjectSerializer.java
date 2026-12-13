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
/* JADX INFO: loaded from: classes3.dex */
public final class JsonObjectSerializer {

    /* JADX INFO: renamed from: a */
    public final JsonReflectionObjectSerializer f35418a;

    public JsonObjectSerializer(int i10) {
        this.f35418a = new JsonReflectionObjectSerializer(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m31883a(ObjectWriter2 objectWriter2, ILogger iLogger, Object obj) {
        if (obj == null) {
            objectWriter2.mo30309j();
            return;
        }
        if (obj instanceof Character) {
            objectWriter2.mo30302c(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            objectWriter2.mo30302c((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            objectWriter2.mo30303d(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            objectWriter2.mo30305f((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            m31885c(objectWriter2, iLogger, (Date) obj);
            return;
        }
        if (obj instanceof TimeZone) {
            m31887e(objectWriter2, iLogger, (TimeZone) obj);
            return;
        }
        if (obj instanceof JsonSerializable3) {
            ((JsonSerializable3) obj).serialize(objectWriter2, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            m31884b(objectWriter2, iLogger, (Collection) obj);
            return;
        }
        if (obj.getClass().isArray()) {
            m31884b(objectWriter2, iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            m31886d(objectWriter2, iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            objectWriter2.mo30302c(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            m31884b(objectWriter2, iLogger, JsonSerializationUtils.m32739a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            objectWriter2.mo30303d(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            objectWriter2.mo30302c(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            objectWriter2.mo30302c(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            objectWriter2.mo30302c(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            objectWriter2.mo30302c(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            m31886d(objectWriter2, iLogger, JsonSerializationUtils.m32741c((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            objectWriter2.mo30302c(obj.toString());
            return;
        }
        try {
            m31883a(objectWriter2, iLogger, this.f35418a.m32297d(obj, iLogger));
        } catch (Exception e10) {
            iLogger.mo30036b(SentryLevel.ERROR, "Failed serializing unknown object.", e10);
            objectWriter2.mo30302c("[OBJECT]");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31884b(ObjectWriter2 objectWriter2, ILogger iLogger, Collection<?> collection) {
        objectWriter2.mo30314o();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            m31883a(objectWriter2, iLogger, it.next());
        }
        objectWriter2.mo30311l();
    }

    /* JADX INFO: renamed from: c */
    public final void m31885c(ObjectWriter2 objectWriter2, ILogger iLogger, Date date) {
        try {
            objectWriter2.mo30302c(DateUtils2.m31815g(date));
        } catch (Exception e10) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error when serializing Date", e10);
            objectWriter2.mo30309j();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m31886d(ObjectWriter2 objectWriter2, ILogger iLogger, Map<?, ?> map) {
        objectWriter2.mo30312m();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                objectWriter2.mo30313n((String) obj);
                m31883a(objectWriter2, iLogger, map.get(obj));
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: e */
    public final void m31887e(ObjectWriter2 objectWriter2, ILogger iLogger, TimeZone timeZone) {
        try {
            objectWriter2.mo30302c(timeZone.getID());
        } catch (Exception e10) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error when serializing TimeZone", e10);
            objectWriter2.mo30309j();
        }
    }
}
