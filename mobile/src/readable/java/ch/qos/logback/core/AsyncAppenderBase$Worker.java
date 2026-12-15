package ch.qos.logback.core;

import ch.qos.logback.core.spi.AppenderAttachableImpl;

class AsyncAppenderBase$Worker extends Thread {
    final AsyncAppenderBase this$0;

    public AsyncAppenderBase$Worker(AsyncAppenderBase this$0) {
        this.this$0 = this$0;
    }

    public void run() {
        AsyncAppenderBase asyncAppenderBase = this.this$0;
        AppenderAttachableImpl appenderAttachableImpl = asyncAppenderBase.aai;

        while (asyncAppenderBase.isStarted()) {
            try {
                appenderAttachableImpl.appendLoopOnAppenders(asyncAppenderBase.blockingQueue.take());
            } catch (InterruptedException interruptedException) {
                break;
            }
        }

        this.this$0.addInfo("Worker thread will flush remaining events before exiting.");

        for (Object value : asyncAppenderBase.blockingQueue) {
            appenderAttachableImpl.appendLoopOnAppenders(value);
            asyncAppenderBase.blockingQueue.remove(value);
        }

        appenderAttachableImpl.detachAndStopAllAppenders();
    }
}
