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
/* JADX INFO: loaded from: classes3.dex */
public final class User implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35441e;

    /* JADX INFO: renamed from: i */
    public String f35442i;

    /* JADX INFO: renamed from: j */
    public String f35443j;

    /* JADX INFO: renamed from: k */
    @Deprecated
    public String f35444k;

    /* JADX INFO: renamed from: l */
    public String f35445l;

    /* JADX INFO: renamed from: m */
    public String f35446m;

    /* JADX INFO: renamed from: n */
    public Geo f35447n;

    /* JADX INFO: renamed from: o */
    public Map<String, String> f35448o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f35449p;

    /* JADX INFO: renamed from: io.sentry.protocol.B$a */
    /* JADX INFO: compiled from: User.java */
    public static final class a implements JsonDeserializer2<User> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public User mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            User user = new User();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "username":
                        user.f35443j = objectReader2.mo30282P();
                        break;
                    case "id":
                        user.f35442i = objectReader2.mo30282P();
                        break;
                    case "geo":
                        user.f35447n = new Geo.a().mo30073a(objectReader2, iLogger);
                        break;
                    case "data":
                        user.f35448o = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "name":
                        user.f35446m = objectReader2.mo30282P();
                        break;
                    case "email":
                        user.f35441e = objectReader2.mo30282P();
                        break;
                    case "other":
                        if (user.f35448o != null && !user.f35448o.isEmpty()) {
                            break;
                        } else {
                            user.f35448o = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                            break;
                        }
                        break;
                    case "ip_address":
                        user.f35445l = objectReader2.mo30282P();
                        break;
                    case "segment":
                        user.f35444k = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            user.m31927p(concurrentHashMap);
            objectReader2.mo30291k();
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
        return Objects.m32752a(this.f35441e, user.f35441e) && Objects.m32752a(this.f35442i, user.f35442i) && Objects.m32752a(this.f35443j, user.f35443j) && Objects.m32752a(this.f35444k, user.f35444k) && Objects.m32752a(this.f35445l, user.f35445l);
    }

    public int hashCode() {
        return Objects.m32753b(this.f35441e, this.f35442i, this.f35443j, this.f35444k, this.f35445l);
    }

    /* JADX INFO: renamed from: j */
    public Map<String, String> m31921j() {
        return this.f35448o;
    }

    /* JADX INFO: renamed from: k */
    public String m31922k() {
        return this.f35442i;
    }

    /* JADX INFO: renamed from: l */
    public String m31923l() {
        return this.f35445l;
    }

    @Deprecated
    /* JADX INFO: renamed from: m */
    public String m31924m() {
        return this.f35444k;
    }

    /* JADX INFO: renamed from: n */
    public void m31925n(String str) {
        this.f35442i = str;
    }

    /* JADX INFO: renamed from: o */
    public void m31926o(String str) {
        this.f35445l = str;
    }

    /* JADX INFO: renamed from: p */
    public void m31927p(Map<String, Object> map) {
        this.f35449p = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35441e != null) {
            objectWriter2.mo30313n(NotificationCompat.CATEGORY_EMAIL).mo30302c(this.f35441e);
        }
        if (this.f35442i != null) {
            objectWriter2.mo30313n("id").mo30302c(this.f35442i);
        }
        if (this.f35443j != null) {
            objectWriter2.mo30313n("username").mo30302c(this.f35443j);
        }
        if (this.f35444k != null) {
            objectWriter2.mo30313n("segment").mo30302c(this.f35444k);
        }
        if (this.f35445l != null) {
            objectWriter2.mo30313n("ip_address").mo30302c(this.f35445l);
        }
        if (this.f35446m != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35446m);
        }
        if (this.f35447n != null) {
            objectWriter2.mo30313n("geo");
            this.f35447n.serialize(objectWriter2, iLogger);
        }
        if (this.f35448o != null) {
            objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35448o);
        }
        Map<String, Object> map = this.f35449p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35449p.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public User(User user) {
        this.f35441e = user.f35441e;
        this.f35443j = user.f35443j;
        this.f35442i = user.f35442i;
        this.f35445l = user.f35445l;
        this.f35444k = user.f35444k;
        this.f35446m = user.f35446m;
        this.f35447n = user.f35447n;
        this.f35448o = CollectionUtils.m32706d(user.f35448o);
        this.f35449p = CollectionUtils.m32706d(user.f35449p);
    }
}
