package ch.qos.logback.core.spi;

public class CyclicBufferTracker extends ch.qos.logback.core.spi.AbstractComponentTracker {
    static final int DEFAULT_BUFFER_SIZE = 256;
    static final int DEFAULT_NUMBER_OF_BUFFERS = 64;
    int bufferSize;

    public CyclicBufferTracker() {
        super();
        this.bufferSize = 256;
        this.setMaxComponents(64);
    }

    public ch.qos.logback.core.helpers.CyclicBuffer buildComponentTyped(String text) {
        int value = this.bufferSize;
        return new ch.qos.logback.core.helpers.CyclicBuffer(value);
    }

    public Object buildComponent(String text) {
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = this.buildComponentTyped(text);
        return cyclicBuffer;
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public boolean isComponentStale(ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer) {
        return false;
    }

    public boolean isComponentStale(Object object) {
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = (ch.qos.logback.core.helpers.CyclicBuffer) object;
        return this.isComponentStale(cyclicBuffer);
    }

    public java.util.List lingererKeysAsOrderedList() {
        java.util.LinkedHashMap linkedHashMap = this.lingerersMap;
        java.util.Set set = linkedHashMap.keySet();
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) set);
        return arrayList;
    }

    public java.util.List liveKeysAsOrderedList() {
        java.util.LinkedHashMap linkedHashMap = this.liveMap;
        java.util.Set set = linkedHashMap.keySet();
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) set);
        return arrayList;
    }

    public void processPriorToRemoval(ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer) {
        cyclicBuffer.clear();
    }

    public void processPriorToRemoval(Object object) {
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = (ch.qos.logback.core.helpers.CyclicBuffer) object;
        this.processPriorToRemoval(cyclicBuffer);
    }

    public void setBufferSize(int value) {
        this.bufferSize = value;
    }
}
