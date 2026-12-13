package io.sentry.protocol;

import ch.qos.logback.core.joran.action.Action;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.b, reason: use source file name */
/* JADX INFO: compiled from: Browser.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Browser implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15625e;

    /* JADX INFO: renamed from: i */
    public String f15626i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f15627j;

    /* JADX INFO: renamed from: io.sentry.protocol.b$a */
    /* JADX INFO: compiled from: Browser.java */
    public static final class a implements JsonDeserializer2<Browser> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Browser mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Browser browser = new Browser();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals(Action.NAME_ATTRIBUTE)) {
                    browser.f15625e = objectReader2.mo16100P();
                } else if (strMo16104Z.equals("version")) {
                    browser.f15626i = objectReader2.mo16100P();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                }
            }
            browser.m17798c(concurrentHashMap);
            objectReader2.mo16109j();
            return browser;
        }
    }

    public Browser() {
    }

    /* JADX INFO: renamed from: c */
    public void m17798c(Map<String, Object> map) {
        this.f15627j = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Browser.class != obj.getClass()) {
            return false;
        }
        Browser browser = (Browser) obj;
        return Objects.m18572a(this.f15625e, browser.f15625e) && Objects.m18572a(this.f15626i, browser.f15626i);
    }

    public int hashCode() {
        return Objects.m18573b(this.f15625e, this.f15626i);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15625e != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15625e);
        }
        if (this.f15626i != null) {
            objectWriter2.mo16133n("version").mo16122c(this.f15626i);
        }
        Map<String, Object> map = this.f15627j;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15627j.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public Browser(Browser browser) {
        this.f15625e = browser.f15625e;
        this.f15626i = browser.f15626i;
        this.f15627j = CollectionUtils.m18526d(browser.f15627j);
    }
}
