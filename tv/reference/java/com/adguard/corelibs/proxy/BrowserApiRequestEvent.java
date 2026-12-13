package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import ch.qos.logback.core.CoreConstants;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BrowserApiRequestEvent {
    private boolean isWebSocket;
    private List<Map.Entry<String, String>> params = new ArrayList();
    private int remoteBytesReceived;
    private int remoteBytesSent;
    private int result;
    private String ruleText;
    private String type;

    public BrowserApiRequestEvent(boolean z9, String str, String[] strArr, int i9, String str2, int i10, int i11) {
        this.isWebSocket = z9;
        this.type = str;
        for (int i12 = 0; i12 < strArr.length; i12 += 2) {
            this.params.add(new AbstractMap.SimpleEntry(strArr[i12], strArr[i12 + 1]));
        }
        this.result = i9;
        this.ruleText = str2;
        this.remoteBytesSent = i10;
        this.remoteBytesReceived = i11;
    }

    public List<Map.Entry<String, String>> getParams() {
        return this.params;
    }

    public int getRemoteBytesReceived() {
        return this.remoteBytesReceived;
    }

    public int getRemoteBytesSent() {
        return this.remoteBytesSent;
    }

    public int getResult() {
        return this.result;
    }

    public String getRuleText() {
        return this.ruleText;
    }

    public String getType() {
        return this.type;
    }

    public boolean isWebSocket() {
        return this.isWebSocket;
    }

    @NonNull
    public String toString() {
        return "BrowserApiRequestEvent{result=" + this.result + ", ruleText='" + this.ruleText + CoreConstants.SINGLE_QUOTE_CHAR + ", remoteBytesSent=" + this.remoteBytesSent + ", remoteBytesReceived=" + this.remoteBytesReceived + ", params=" + this.params + ", type='" + this.type + CoreConstants.SINGLE_QUOTE_CHAR + ", isWebSocket=" + this.isWebSocket + CoreConstants.CURLY_RIGHT;
    }
}
