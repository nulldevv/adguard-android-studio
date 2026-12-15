package androidx.core.provider;

import android.os.Handler;
import androidx.core.provider.RequestExecutor$DefaultThreadFactory;
import androidx.core.provider.RequestExecutor$HandlerExecutor;
import androidx.core.provider.RequestExecutor$ReplyRunnable;
import androidx.core.util.Consumer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

class RequestExecutor {
    private RequestExecutor() {
    }

    public static ThreadPoolExecutor createDefaultExecutor(String text, int number, int number2) {
        RequestExecutor$DefaultThreadFactory defaultThreadFactory = new RequestExecutor$DefaultThreadFactory(text, number);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, (long)number2, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), defaultThreadFactory);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Executor createHandlerExecutor(Handler handler) {
        return new RequestExecutor$HandlerExecutor(handler);
    }

    public static void execute(Executor executor, Callable callable, Consumer consumer) {
        executor.execute(new RequestExecutor$ReplyRunnable(CalleeHandler.create(), callable, consumer));
    }

    public static Object submit(ExecutorService executorService, Callable callable, int number) throws java.lang.InterruptedException {
        Future future = executorService.submit(callable);
        long number2 = number;

        try {
            return future.get(number2, TimeUnit.MILLISECONDS);
        } catch (ExecutionException executionException) {
            throw new RuntimeException(executionException);
        } catch (InterruptedException interruptedException) {
            throw interruptedException;
        } catch (TimeoutException timeoutException) {
            throw new InterruptedException("timeout");
        }
    }
}
