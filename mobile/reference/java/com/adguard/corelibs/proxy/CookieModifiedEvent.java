package com.adguard.corelibs.proxy;

import com.adguard.filter.NativeFilterRule;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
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

        private static final Map<Integer, CookieModifySource> map = new HashMap();
        private final int code;

        static {
            for (CookieModifySource cookieModifySource : values()) {
                map.put(Integer.valueOf(cookieModifySource.code), cookieModifySource);
            }
        }

        CookieModifySource(int i10) {
            this.code = i10;
        }

        public static CookieModifySource getByCode(int i10) {
            CookieModifySource cookieModifySource = map.get(Integer.valueOf(i10));
            if (cookieModifySource != null) {
                return cookieModifySource;
            }
            throw new IllegalArgumentException("Invalid cookie modify source code " + i10);
        }

        public int getCode() {
            return this.code;
        }
    }

    public CookieModifiedEvent() {
    }

    public CookieModifiedEvent(long j10, long j11, int i10, NativeFilterRule[] nativeFilterRuleArr, HttpHeader httpHeader, HttpHeader httpHeader2) {
        this.sessionId = j10;
        this.requestId = j11;
        this.source = CookieModifySource.getByCode(i10);
        this.appliedRules = nativeFilterRuleArr;
        this.original = httpHeader;
        this.modified = httpHeader2;
    }
}
