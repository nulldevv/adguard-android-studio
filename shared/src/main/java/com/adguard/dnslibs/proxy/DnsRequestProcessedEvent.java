package com.adguard.dnslibs.proxy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DnsRequestProcessedEvent {
    private String answer;
    private int bytesReceived;
    private int bytesSent;
    private boolean cacheHit;
    private boolean dnssec;
    private String domain;
    private int elapsed;
    private String error;
    private int[] filterListIds;
    private String originalAnswer;
    private long startTime;
    private String status;
    private String type;
    private Integer upstreamId;
    private boolean whitelist;
    private List<String> rules = new ArrayList<>();
    private DnsBlockingReason blockingReason = DnsBlockingReason.NONE;

    public String getAnswer() {
        return this.answer;
    }

    public DnsBlockingReason getBlockingReason() {
        return this.blockingReason;
    }

    public int getBytesReceived() {
        return this.bytesReceived;
    }

    public int getBytesSent() {
        return this.bytesSent;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getElapsed() {
        return this.elapsed;
    }

    public String getError() {
        return this.error;
    }

    public int[] getFilterListIds() {
        return this.filterListIds;
    }

    public String getOriginalAnswer() {
        return this.originalAnswer;
    }

    public List<String> getRules() {
        return this.rules;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }

    public Integer getUpstreamId() {
        return this.upstreamId;
    }

    public boolean isCacheHit() {
        return this.cacheHit;
    }

    public boolean isDNSSEC() {
        return this.dnssec;
    }

    public boolean isWhitelist() {
        return this.whitelist;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setBlockingReason(DnsBlockingReason blockingReason) {
        this.blockingReason = blockingReason;
    }

    public void setBytesReceived(int bytesReceived) {
        this.bytesReceived = bytesReceived;
    }

    public void setBytesSent(int bytesSent) {
        this.bytesSent = bytesSent;
    }

    public void setCacheHit(boolean cacheHit) {
        this.cacheHit = cacheHit;
    }

    public void setDNSSEC(boolean dnssec) {
        this.dnssec = dnssec;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public void setElapsed(int elapsed) {
        this.elapsed = elapsed;
    }

    public void setError(String error) {
        this.error = error;
    }

    public void setFilterListIds(int[] filterListIds) {
        this.filterListIds = filterListIds;
    }

    public void setOriginalAnswer(String originalAnswer) {
        this.originalAnswer = originalAnswer;
    }

    public void setRules(List<String> rules) {
        this.rules = rules;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUpstreamId(Integer upstreamId) {
        this.upstreamId = upstreamId;
    }

    public void setWhitelist(boolean whitelist) {
        this.whitelist = whitelist;
    }

    public String toString() {
        return "DnsRequestProcessedEvent{domain='" + this.domain + "', type='" + this.type + "', startTime=" + this.startTime + ", elapsed=" + this.elapsed + ", status='" + this.status + "', answer='" + this.answer + "', originalAnswer='" + this.originalAnswer + "', upstreamId=" + this.upstreamId + ", bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ", rules=" + this.rules + ", filterListIds=" + Arrays.toString(this.filterListIds) + ", whitelist=" + this.whitelist + ", error='" + this.error + "', cacheHit=" + this.cacheHit + ", dnssec=" + this.dnssec + ", blockingReason=" + this.blockingReason + '}';
    }
}
