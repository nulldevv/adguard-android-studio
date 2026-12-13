package com.adguard.corelibs.proxy;

import com.adguard.corelibs.network.Protocol;
import com.adguard.filter.NativeFilterRule;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.EnumSet;

public class RequestProcessedEvent {
    public String appName;
    public AppliedRules appliedRules;
    public EnumSet<AppliedStealthmodeOptions> appliedStealthmodeOptions;
    public long bytesReceived;
    public long bytesSent;
    public long elapsed;
    public EnumSet<ExecutedParentalControlActions> executedParentalControlActions;
    public FilterAction filterAction;
    public String host;
    public String httpMethod;
    public String language;
    public RequestStatus mainRequestStatus;
    public EnumSet<ModifiedContentReason> modifiedContentReason;
    public EnumSet<ModifiedMetaReason> modifiedMetaReason;
    public boolean outboundProxyUsed;
    public long processId;
    public Protocol protocol;
    public String referrerUrl;
    public InetSocketAddress remoteAddress;
    public EnumSet<RequestBlockedReason> requestBlockedReason;
    public EnumSet<RequestFailedReason> requestFailedReason;
    public HttpHeaders requestHeaders;
    public long requestId;
    public EnumSet<RequestStatus> requestStatus;
    public String requestUrl;
    public EnumSet<i2.a> resourceType;
    public HttpHeaders responseHeaders;
    public int responseStatusCode;
    public String responseStatusDescription;
    public boolean safebrowsingHit;
    public long sessionId;
    public long startTime;
    public boolean thirdParty;

    public static class AppliedRules {
        public NativeFilterRule[] badfilter;
        public NativeFilterRule basicContent;
        public NativeFilterRule[] cookie;
        public NativeFilterRule[] csp;
        public NativeFilterRule[] extension;
        public NativeFilterRule[] hls;
        public NativeFilterRule[] jsonprune;
        public NativeFilterRule[] permissions;
        public NativeFilterRule referrer;
        public NativeFilterRule[] referrerpolicy;
        public NativeFilterRule[] removeheader;
        public NativeFilterRule[] removeparam;
        public NativeFilterRule[] replace;
        public NativeFilterRule[] stealth;
        public NativeFilterRule url;
        public NativeFilterRule[] urltransform;
        public NativeFilterRule[] xmlprune;
    }

    public RequestProcessedEvent() {
    }

    public RequestProcessedEvent(long j, long j2, String str, long j3, byte[] bArr, int i, int protocolCode, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, int i10, String str2, String str3, String str4, boolean z2, String str5, int i11, String str6, long j4, long j5, long j6, long j7, AppliedRules appliedRules, HttpHeaders httpHeaders, HttpHeaders httpHeaders2, int i12, int i13, String str7, boolean z3) {
        this.sessionId = j;
        this.requestId = j2;
        this.appName = str;
        this.processId = j3;
        this.protocol = Protocol.getByCode(protocolCode);
        this.mainRequestStatus = RequestStatus.exactStatus(i3);
        this.requestStatus = RequestStatus.toEnumSet(i4);
        this.modifiedContentReason = ModifiedContentReason.toEnumSet(i5);
        this.modifiedMetaReason = ModifiedMetaReason.toEnumSet(i6);
        this.requestBlockedReason = RequestBlockedReason.toEnumSet(i7);
        this.requestFailedReason = RequestFailedReason.toEnumSet(i8);
        this.filterAction = FilterAction.getByCode(i9);
        this.thirdParty = z;
        this.resourceType = i2.a.toEnumSet(i10);
        this.requestUrl = str2;
        this.host = str3;
        this.referrerUrl = str4;
        this.safebrowsingHit = z2;
        this.httpMethod = str5;
        this.responseStatusCode = i11;
        this.responseStatusDescription = str6;
        this.startTime = j4;
        this.elapsed = j5;
        this.bytesSent = j6;
        this.bytesReceived = j7;
        this.appliedRules = appliedRules;
        this.requestHeaders = httpHeaders;
        this.responseHeaders = httpHeaders2;
        this.appliedStealthmodeOptions = AppliedStealthmodeOptions.toEnumSet(i12);
        this.executedParentalControlActions = ExecutedParentalControlActions.toEnumSet(i13);
        this.language = str7;
        this.outboundProxyUsed = z3;
        try {
            this.remoteAddress = new InetSocketAddress(InetAddress.getByAddress(bArr), i);
        } catch (UnknownHostException unused) {
            this.remoteAddress = null;
        }
    }
}
