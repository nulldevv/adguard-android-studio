package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BrowserApiRequestEvent {
    private boolean isWebSocket;
    private List<Map.Entry<String, String>> params = new ArrayList<>();
    private int remoteBytesReceived;
    private int remoteBytesSent;
    private int result;
    private String ruleText;
    private String type;

    public BrowserApiRequestEvent(boolean z, String str, String[] strArr, int i, String str2, int i2, int i3) {
        this.isWebSocket = z;
        this.type = str;
        for (int i4 = 0; i4 < strArr.length; i4 += 2) {
            this.params.add(new AbstractMap.SimpleEntry(strArr[i4], strArr[i4 + 1]));
        }
        this.result = i;
        this.ruleText = str2;
        this.remoteBytesSent = i2;
        this.remoteBytesReceived = i3;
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
        return "BrowserApiRequestEvent{result=" + this.result + ", ruleText='" + this.ruleText + "', remoteBytesSent=" + this.remoteBytesSent + ", remoteBytesReceived=" + this.remoteBytesReceived + ", params=" + this.params + ", type='" + this.type + "', isWebSocket=" + this.isWebSocket + '}';
    }
}
