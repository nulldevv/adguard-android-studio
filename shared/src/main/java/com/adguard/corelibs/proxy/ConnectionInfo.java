package com.adguard.corelibs.proxy;

import java.net.InetSocketAddress;

public class ConnectionInfo {
    private final String appName;
    private final InetSocketAddress dstAddress;
    private boolean forceDirectConnection;
    private final InetSocketAddress srcAddress;
    private final int uid;
    private final long creationTime = System.currentTimeMillis();
    private FilterAction filterAction = FilterAction.DEFAULT;

    public ConnectionInfo(InetSocketAddress srcAddress, InetSocketAddress dstAddress, int uid, String appName) {
        this.srcAddress = srcAddress;
        this.dstAddress = dstAddress;
        this.uid = uid;
        this.appName = appName;
    }

    public static String getAppName(ConnectionInfo connectionInfo) {
        if (connectionInfo == null) {
            return null;
        }
        return connectionInfo.getAppName();
    }

    public long getCreationTime() {
        return this.creationTime;
    }

    public InetSocketAddress getDstAddress() {
        return this.dstAddress;
    }

    public FilterAction getFilterAction() {
        return this.filterAction;
    }

    public InetSocketAddress getSrcAddress() {
        return this.srcAddress;
    }

    public int getUid() {
        return this.uid;
    }

    public boolean isForceDirectConnection() {
        return this.forceDirectConnection;
    }

    public void setFilterAction(FilterAction filterAction) {
        this.filterAction = filterAction;
    }

    public void setForceDirectConnection(boolean forceDirectConnection) {
        this.forceDirectConnection = forceDirectConnection;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.appName;
        if (str != null) {
            sb.append(str);
        } else {
            sb.append("unknown. uid=");
            sb.append(this.uid);
        }
        sb.append(" ");
        InetSocketAddress inetSocketAddress = this.srcAddress;
        if (inetSocketAddress != null) {
            sb.append(inetSocketAddress);
        } else {
            sb.append("unknown");
        }
        sb.append(" ");
        InetSocketAddress inetSocketAddress2 = this.dstAddress;
        if (inetSocketAddress2 != null) {
            sb.append(inetSocketAddress2);
        } else {
            sb.append("unknown");
        }
        sb.append(" ");
        sb.append(this.uid);
        if (this.filterAction != null) {
            sb.append(" ");
            sb.append(this.filterAction);
        }
        return sb.toString();
    }

    public String getAppName() {
        return this.appName;
    }
}
