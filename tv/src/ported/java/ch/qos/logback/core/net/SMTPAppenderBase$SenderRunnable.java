package ch.qos.logback.core.net;

class SMTPAppenderBase$SenderRunnable implements Runnable {
    final ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer;
    final Object e;
    final ch.qos.logback.core.net.SMTPAppenderBase this$0;

    public SMTPAppenderBase$SenderRunnable(ch.qos.logback.core.net.SMTPAppenderBase sMTPAppenderBase, ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer, Object object) {
        this.this$0 = sMTPAppenderBase;
        this.cyclicBuffer = cyclicBuffer;
        this.e = object;
    }

    public void run() {
        ch.qos.logback.core.net.SMTPAppenderBase sMTPAppenderBase = this.this$0;
        ch.qos.logback.core.helpers.CyclicBuffer cyclicBuffer2 = this.cyclicBuffer;
        Object object = this.e;
        sMTPAppenderBase.sendBuffer(cyclicBuffer2, object);
    }
}
