package ch.qos.logback.core.read;

import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.core.helpers.CyclicBuffer;

/* JADX INFO: loaded from: classes.dex */
public class CyclicBufferAppender<E> extends AppenderBase<E> {

    /* JADX INFO: renamed from: cb */
    CyclicBuffer<E> f8641cb;
    int maxSize = 512;

    @Override // ch.qos.logback.core.AppenderBase
    public void append(E e9) {
        if (isStarted()) {
            this.f8641cb.add(e9);
        }
    }

    public E get(int i9) {
        if (isStarted()) {
            return this.f8641cb.get(i9);
        }
        return null;
    }

    public int getLength() {
        if (isStarted()) {
            return this.f8641cb.length();
        }
        return 0;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public void reset() {
        this.f8641cb.clear();
    }

    public void setMaxSize(int i9) {
        this.maxSize = i9;
    }

    @Override // ch.qos.logback.core.AppenderBase, ch.qos.logback.core.spi.LifeCycle
    public void start() {
        this.f8641cb = new CyclicBuffer<>(this.maxSize);
        super.start();
    }

    @Override // ch.qos.logback.core.AppenderBase, ch.qos.logback.core.spi.LifeCycle
    public void stop() {
        this.f8641cb = null;
        super.stop();
    }
}
