package ch.qos.logback.core.read;

public class CyclicBufferAppender extends ch.qos.logback.core.AppenderBase {
    ch.qos.logback.core.helpers.CyclicBuffer cb;
    int maxSize;

    public CyclicBufferAppender() {
        super();
        this.maxSize = 512;
    }

    public void append(Object object) {
        boolean flag = this.isStarted();
        if (flag) {
            ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = this.cb;
            cyclicBuffer.add(object);
            return;
        }
    }

    public Object get(int value) {
        boolean flag = this.isStarted();
        if (!flag) {
            return null;
        }
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = this.cb;
        return cyclicBuffer.get(value);
    }

    public int getLength() {
        boolean flag = this.isStarted();
        if (!flag) {
            return 0;
        }
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = this.cb;
        return cyclicBuffer.length();
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public void reset() {
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = this.cb;
        cyclicBuffer.clear();
    }

    public void setMaxSize(int value) {
        this.maxSize = value;
    }

    public void start() {
        int value = this.maxSize;
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer = new ch.qos.logback.core.helpers.CyclicBuffer(value);
        this.cb = cyclicBuffer;
        super.start();
    }

    public void stop() {
        this.cb = null;
        super.stop();
    }
}
