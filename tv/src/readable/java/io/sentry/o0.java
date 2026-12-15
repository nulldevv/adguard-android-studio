package io.sentry;

import io.sentry.util.l;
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

/** JsonObjectSerializer.java */
public final class o0 {
    public final q0 a;

    public o0(int number) {
        this.a = new q0(number);
    }

    public void a(N0 value, ILogger iLogger, Object value2) {
        if (value2 == null) {
            value.k();
        } else if (value2 instanceof Character) {
            value.c(Character.toString((Character)value2));
        } else if (value2 instanceof String) {
            value.c((String)value2);
        } else if (value2 instanceof Boolean) {
            value.d((Boolean)value2);
        } else if (value2 instanceof Number) {
            value.f((Number)value2);
        } else if (value2 instanceof Date) {
            this.c(value, iLogger, (Date)value2);
        } else if (value2 instanceof TimeZone) {
            this.e(value, iLogger, (TimeZone)value2);
        } else if (value2 instanceof r0) {
            ((r0)value2).serialize(value, iLogger);
        } else if (value2 instanceof Collection) {
            this.b(value, iLogger, (Collection)value2);
        } else if (value2.getClass().isArray()) {
            this.b(value, iLogger, Arrays.asList((Object[])value2));
        } else if (value2 instanceof Map) {
            this.d(value, iLogger, (Map)value2);
        } else if (value2 instanceof Locale) {
            value.c(value2.toString());
        } else if (value2 instanceof AtomicIntegerArray) {
            this.b(value, iLogger, l.a((AtomicIntegerArray)value2));
        } else if (value2 instanceof AtomicBoolean) {
            value.d(((AtomicBoolean)value2).get());
        } else if (value2 instanceof URI) {
            value.c(value2.toString());
        } else if (value2 instanceof InetAddress) {
            value.c(value2.toString());
        } else if (value2 instanceof UUID) {
            value.c(value2.toString());
        } else if (value2 instanceof Currency) {
            value.c(value2.toString());
        } else if (value2 instanceof Calendar) {
            this.d(value, iLogger, l.c((Calendar)value2));
        } else if (value2.getClass().isEnum()) {
            value.c(value2.toString());
        } else {
            try {
                this.a(value, iLogger, this.a.d(value2, iLogger));
            } catch (Exception error) {
                iLogger.b(h2.ERROR, "Failed serializing unknown object.", error);
                value.c("[OBJECT]");
            }
        }
    }

    public final void b(N0 value, ILogger iLogger, Collection collection) {
        value.o();
        Iterator iterator = collection.iterator();

        while (iterator.hasNext()) {
            this.a(value, iLogger, iterator.next());
        }

        value.m();
    }

    public final void c(N0 value, ILogger iLogger, Date date) {
        try {
            value.c(j.g(date));
        } catch (Exception error) {
            iLogger.b(h2.ERROR, "Error when serializing Date", error);
            value.k();
        }
    }

    public final void d(N0 value, ILogger iLogger, Map map) {
        value.l();

        for (Object value2 : map.keySet()) {
            if (value2 instanceof String) {
                value.n((String)value2);
                this.a(value, iLogger, map.get(value2));
            }
        }

        value.j();
    }

    public final void e(N0 value, ILogger iLogger, TimeZone timeZone) {
        try {
            value.c(timeZone.getID());
        } catch (Exception error) {
            iLogger.b(h2.ERROR, "Error when serializing TimeZone", error);
            value.k();
        }
    }
}
