package p509F2;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.RollingFileAppender;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.android.core.SentryLogcatAdapter;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F2.d, reason: use source file name */
/* JADX INFO: compiled from: FailoverRollingFileAppender.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0004R\u0016\u0010\r\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"LF2/d;", "E", "Lch/qos/logback/core/rolling/RollingFileAppender;", "<init>", "()V", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "doAppend", "(Ljava/lang/Object;)V", "f", "", "e", "Ljava/lang/String;", "logTag", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "syncRoot", "", "j", "I", "checkPeriod", "", "k", "J", "lastCheckTime", "logging_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FailoverRollingFileAppender<E> extends RollingFileAppender<E> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String logTag = Reflection.m19809b(FailoverRollingFileAppender.class).mo3863o();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object syncRoot = new Object();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int checkPeriod = 10000;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long lastCheckTime = System.currentTimeMillis();

    @Override // ch.qos.logback.core.UnsynchronizedAppenderBase, ch.qos.logback.core.Appender
    public void doAppend(E event) {
        m1520f();
        super.doAppend(event);
    }

    /* JADX INFO: renamed from: f */
    public final void m1520f() {
        ReentrantLock reentrantLock;
        synchronized (this.syncRoot) {
            if (System.currentTimeMillis() - this.lastCheckTime < this.checkPeriod) {
                return;
            }
            this.lock.lock();
            try {
                String file = getFile();
                if (new File(file).exists()) {
                    this.lastCheckTime = System.currentTimeMillis();
                    reentrantLock = this.lock;
                } else {
                    if (openFile(file)) {
                        Log.i(this.logTag, "Log file has been recovered");
                    } else {
                        Log.i(this.logTag, "Failed to open file " + file);
                    }
                    this.lastCheckTime = System.currentTimeMillis();
                    reentrantLock = this.lock;
                }
            } catch (Throwable th) {
                try {
                    SentryLogcatAdapter.m16949g(this.logTag, "Can't recover log file", th);
                    this.lastCheckTime = System.currentTimeMillis();
                    reentrantLock = this.lock;
                } catch (Throwable th2) {
                    this.lastCheckTime = System.currentTimeMillis();
                    this.lock.unlock();
                    throw th2;
                }
            }
            reentrantLock.unlock();
            Unit unit = Unit.f18551a;
        }
    }
}
