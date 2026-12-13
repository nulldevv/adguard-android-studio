package io.sentry;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import io.sentry.protocol.SentryId;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.d3, reason: use source file name */
/* JADX INFO: compiled from: UserFeedback.java */
/* JADX INFO: loaded from: classes3.dex */
public final class UserFeedback implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f35238e;

    /* JADX INFO: renamed from: i */
    public String f35239i;

    /* JADX INFO: renamed from: j */
    public String f35240j;

    /* JADX INFO: renamed from: k */
    public String f35241k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f35242l;

    /* JADX INFO: renamed from: io.sentry.d3$a */
    /* JADX INFO: compiled from: UserFeedback.java */
    public static final class a implements JsonDeserializer2<UserFeedback> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserFeedback mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            SentryId sentryIdMo30073a = null;
            String strMo30282P = null;
            String strMo30282P2 = null;
            String strMo30282P3 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "comments":
                        strMo30282P3 = objectReader2.mo30282P();
                        break;
                    case "name":
                        strMo30282P = objectReader2.mo30282P();
                        break;
                    case "email":
                        strMo30282P2 = objectReader2.mo30282P();
                        break;
                    case "event_id":
                        sentryIdMo30073a = new SentryId.a().mo30073a(objectReader2, iLogger);
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo30284T(iLogger, map, strMo30286a0);
                        break;
                }
            }
            objectReader2.mo30291k();
            if (sentryIdMo30073a != null) {
                UserFeedback userFeedback = new UserFeedback(sentryIdMo30073a, strMo30282P, strMo30282P2, strMo30282P3);
                userFeedback.m31686a(map);
                return userFeedback;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"event_id\"");
            iLogger.mo30036b(SentryLevel.ERROR, "Missing required field \"event_id\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public UserFeedback(SentryId sentryId, String str, String str2, String str3) {
        this.f35238e = sentryId;
        this.f35239i = str;
        this.f35240j = str2;
        this.f35241k = str3;
    }

    /* JADX INFO: renamed from: a */
    public void m31686a(Map<String, Object> map) {
        this.f35242l = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("event_id");
        this.f35238e.serialize(objectWriter2, iLogger);
        if (this.f35239i != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35239i);
        }
        if (this.f35240j != null) {
            objectWriter2.mo30313n(NotificationCompat.CATEGORY_EMAIL).mo30302c(this.f35240j);
        }
        if (this.f35241k != null) {
            objectWriter2.mo30313n("comments").mo30302c(this.f35241k);
        }
        Map<String, Object> map = this.f35242l;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35242l.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    public String toString() {
        return "UserFeedback{eventId=" + this.f35238e + ", name='" + this.f35239i + CoreConstants.SINGLE_QUOTE_CHAR + ", email='" + this.f35240j + CoreConstants.SINGLE_QUOTE_CHAR + ", comments='" + this.f35241k + CoreConstants.SINGLE_QUOTE_CHAR + CoreConstants.CURLY_RIGHT;
    }
}
