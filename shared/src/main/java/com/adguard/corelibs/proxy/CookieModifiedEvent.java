package com.adguard.corelibs.proxy;

import com.adguard.filter.NativeFilterRule;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class CookieModifiedEvent implements Serializable {
    private static final long serialVersionUID = 1;
    public NativeFilterRule[] appliedRules;
    public HttpHeader modified;
    public HttpHeader original;
    public long requestId;
    public long sessionId;
    public CookieModifySource source;

    public enum CookieModifySource {
        RULE(0),
        STEALTHMODE(1);

        private static final Map<Integer, CookieModifySource> map = new HashMap<>();
        private final int code;

        static {
            for (CookieModifySource cookieModifySource : values()) {
                map.put(Integer.valueOf(cookieModifySource.code), cookieModifySource);
            }
        }

        CookieModifySource(int i) {
            this.code = i;
        }

        public static CookieModifySource getByCode(int i) {
            CookieModifySource cookieModifySource = map.get(Integer.valueOf(i));
            if (cookieModifySource != null) {
                return cookieModifySource;
            }
            throw new IllegalArgumentException("Invalid cookie modify source code " + i);
        }

        public int getCode() {
            return this.code;
        }
    }

    public CookieModifiedEvent() {
    }

    public CookieModifiedEvent(long sessionId, long requestId, int i, NativeFilterRule[] appliedRules, HttpHeader original, HttpHeader modified) {
        this.sessionId = sessionId;
        this.requestId = requestId;
        this.source = CookieModifySource.getByCode(i);
        this.appliedRules = appliedRules;
        this.original = original;
        this.modified = modified;
    }
}
