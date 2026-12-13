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
/* JADX INFO: loaded from: classes2.dex */
public final class UserFeedback implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f15386e;

    /* JADX INFO: renamed from: i */
    public String f15387i;

    /* JADX INFO: renamed from: j */
    public String f15388j;

    /* JADX INFO: renamed from: k */
    public String f15389k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f15390l;

    /* JADX INFO: renamed from: io.sentry.d3$a */
    /* JADX INFO: compiled from: UserFeedback.java */
    public static final class a implements JsonDeserializer2<UserFeedback> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserFeedback mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            SentryId sentryIdMo15893a = null;
            String strMo16100P = null;
            String strMo16100P2 = null;
            String strMo16100P3 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "comments":
                        strMo16100P3 = objectReader2.mo16100P();
                        break;
                    case "name":
                        strMo16100P = objectReader2.mo16100P();
                        break;
                    case "email":
                        strMo16100P2 = objectReader2.mo16100P();
                        break;
                    case "event_id":
                        sentryIdMo15893a = new SentryId.a().mo15893a(objectReader2, iLogger);
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo16102V(iLogger, map, strMo16104Z);
                        break;
                }
            }
            objectReader2.mo16109j();
            if (sentryIdMo15893a != null) {
                UserFeedback userFeedback = new UserFeedback(sentryIdMo15893a, strMo16100P, strMo16100P2, strMo16100P3);
                userFeedback.m17506a(map);
                return userFeedback;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"event_id\"");
            iLogger.mo15856b(SentryLevel.ERROR, "Missing required field \"event_id\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public UserFeedback(SentryId sentryId, String str, String str2, String str3) {
        this.f15386e = sentryId;
        this.f15387i = str;
        this.f15388j = str2;
        this.f15389k = str3;
    }

    /* JADX INFO: renamed from: a */
    public void m17506a(Map<String, Object> map) {
        this.f15390l = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("event_id");
        this.f15386e.serialize(objectWriter2, iLogger);
        if (this.f15387i != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15387i);
        }
        if (this.f15388j != null) {
            objectWriter2.mo16133n(NotificationCompat.CATEGORY_EMAIL).mo16122c(this.f15388j);
        }
        if (this.f15389k != null) {
            objectWriter2.mo16133n("comments").mo16122c(this.f15389k);
        }
        Map<String, Object> map = this.f15390l;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15390l.get(str));
            }
        }
        objectWriter2.mo16129j();
    }

    public String toString() {
        return "UserFeedback{eventId=" + this.f15386e + ", name='" + this.f15387i + CoreConstants.SINGLE_QUOTE_CHAR + ", email='" + this.f15388j + CoreConstants.SINGLE_QUOTE_CHAR + ", comments='" + this.f15389k + CoreConstants.SINGLE_QUOTE_CHAR + CoreConstants.CURLY_RIGHT;
    }
}
