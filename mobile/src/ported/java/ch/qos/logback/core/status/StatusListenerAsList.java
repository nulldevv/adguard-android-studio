package ch.qos.logback.core.status;

public class StatusListenerAsList implements ch.qos.logback.core.status.StatusListener {
    java.util.List statusList;

    public StatusListenerAsList() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.statusList = arrayList;
    }

    public void addStatusEvent(ch.qos.logback.core.status.Status status) {
        java.util.List list = this.statusList;
        list.add((Object) status);
    }

    public java.util.List getStatusList() {
        return this.statusList;
    }
}
