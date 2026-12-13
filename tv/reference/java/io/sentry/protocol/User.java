package io.sentry.protocol;

import androidx.core.app.NotificationCompat;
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

/* JADX INFO: renamed from: io.sentry.protocol.B, reason: use source file name */
/* JADX INFO: compiled from: User.java */
/* JADX INFO: loaded from: classes2.dex */
public final class User implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15589e;

    /* JADX INFO: renamed from: i */
    public String f15590i;

    /* JADX INFO: renamed from: j */
    public String f15591j;

    /* JADX INFO: renamed from: k */
    @Deprecated
    public String f15592k;

    /* JADX INFO: renamed from: l */
    public String f15593l;

    /* JADX INFO: renamed from: m */
    public String f15594m;

    /* JADX INFO: renamed from: n */
    public Geo f15595n;

    /* JADX INFO: renamed from: o */
    public Map<String, String> f15596o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f15597p;

    /* JADX INFO: renamed from: io.sentry.protocol.B$a */
    /* JADX INFO: compiled from: User.java */
    public static final class a implements JsonDeserializer2<User> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public User mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            User user = new User();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "username":
                        user.f15591j = objectReader2.mo16100P();
                        break;
                    case "id":
                        user.f15590i = objectReader2.mo16100P();
                        break;
                    case "geo":
                        user.f15595n = new Geo.a().mo15893a(objectReader2, iLogger);
                        break;
                    case "data":
                        user.f15596o = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "name":
                        user.f15594m = objectReader2.mo16100P();
                        break;
                    case "email":
                        user.f15589e = objectReader2.mo16100P();
                        break;
                    case "other":
                        if (user.f15596o != null && !user.f15596o.isEmpty()) {
                            break;
                        } else {
                            user.f15596o = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                            break;
                        }
                        break;
                    case "ip_address":
                        user.f15593l = objectReader2.mo16100P();
                        break;
                    case "segment":
                        user.f15592k = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            user.m17747p(concurrentHashMap);
            objectReader2.mo16109j();
            return user;
        }
    }

    public User() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || User.class != obj.getClass()) {
            return false;
        }
        User user = (User) obj;
        return Objects.m18572a(this.f15589e, user.f15589e) && Objects.m18572a(this.f15590i, user.f15590i) && Objects.m18572a(this.f15591j, user.f15591j) && Objects.m18572a(this.f15592k, user.f15592k) && Objects.m18572a(this.f15593l, user.f15593l);
    }

    public int hashCode() {
        return Objects.m18573b(this.f15589e, this.f15590i, this.f15591j, this.f15592k, this.f15593l);
    }

    /* JADX INFO: renamed from: j */
    public Map<String, String> m17741j() {
        return this.f15596o;
    }

    /* JADX INFO: renamed from: k */
    public String m17742k() {
        return this.f15590i;
    }

    /* JADX INFO: renamed from: l */
    public String m17743l() {
        return this.f15593l;
    }

    @Deprecated
    /* JADX INFO: renamed from: m */
    public String m17744m() {
        return this.f15592k;
    }

    /* JADX INFO: renamed from: n */
    public void m17745n(String str) {
        this.f15590i = str;
    }

    /* JADX INFO: renamed from: o */
    public void m17746o(String str) {
        this.f15593l = str;
    }

    /* JADX INFO: renamed from: p */
    public void m17747p(Map<String, Object> map) {
        this.f15597p = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15589e != null) {
            objectWriter2.mo16133n(NotificationCompat.CATEGORY_EMAIL).mo16122c(this.f15589e);
        }
        if (this.f15590i != null) {
            objectWriter2.mo16133n("id").mo16122c(this.f15590i);
        }
        if (this.f15591j != null) {
            objectWriter2.mo16133n("username").mo16122c(this.f15591j);
        }
        if (this.f15592k != null) {
            objectWriter2.mo16133n("segment").mo16122c(this.f15592k);
        }
        if (this.f15593l != null) {
            objectWriter2.mo16133n("ip_address").mo16122c(this.f15593l);
        }
        if (this.f15594m != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15594m);
        }
        if (this.f15595n != null) {
            objectWriter2.mo16133n("geo");
            this.f15595n.serialize(objectWriter2, iLogger);
        }
        if (this.f15596o != null) {
            objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15596o);
        }
        Map<String, Object> map = this.f15597p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15597p.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public User(User user) {
        this.f15589e = user.f15589e;
        this.f15591j = user.f15591j;
        this.f15590i = user.f15590i;
        this.f15593l = user.f15593l;
        this.f15592k = user.f15592k;
        this.f15594m = user.f15594m;
        this.f15595n = user.f15595n;
        this.f15596o = CollectionUtils.m18526d(user.f15596o);
        this.f15597p = CollectionUtils.m18526d(user.f15597p);
    }
}
