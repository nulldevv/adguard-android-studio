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
/* JADX INFO: loaded from: classes3.dex */
public final class Browser implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35477e;

    /* JADX INFO: renamed from: i */
    public String f35478i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f35479j;

    /* JADX INFO: renamed from: io.sentry.protocol.b$a */
    /* JADX INFO: compiled from: Browser.java */
    public static final class a implements JsonDeserializer2<Browser> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Browser mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Browser browser = new Browser();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals(Action.NAME_ATTRIBUTE)) {
                    browser.f35477e = objectReader2.mo30282P();
                } else if (strMo30286a0.equals("version")) {
                    browser.f35478i = objectReader2.mo30282P();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                }
            }
            browser.m31978c(concurrentHashMap);
            objectReader2.mo30291k();
            return browser;
        }
    }

    public Browser() {
    }

    /* JADX INFO: renamed from: c */
    public void m31978c(Map<String, Object> map) {
        this.f35479j = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Browser.class != obj.getClass()) {
            return false;
        }
        Browser browser = (Browser) obj;
        return Objects.m32752a(this.f35477e, browser.f35477e) && Objects.m32752a(this.f35478i, browser.f35478i);
    }

    public int hashCode() {
        return Objects.m32753b(this.f35477e, this.f35478i);
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35477e != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35477e);
        }
        if (this.f35478i != null) {
            objectWriter2.mo30313n("version").mo30302c(this.f35478i);
        }
        Map<String, Object> map = this.f35479j;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35479j.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public Browser(Browser browser) {
        this.f35477e = browser.f35477e;
        this.f35478i = browser.f35478i;
        this.f35479j = CollectionUtils.m32706d(browser.f35479j);
    }
}
