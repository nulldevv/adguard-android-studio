package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$1 implements java.lang.Thread.UncaughtExceptionHandler {
    final java.lang.Thread.UncaughtExceptionHandler val$defHandler;

    public AppCompatDelegateImpl$1(java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.val$defHandler = uncaughtExceptionHandler;
    }

    private boolean shouldWrapException(Throwable throwable) {
        boolean flag = throwable instanceof android.content.res.Resources.NotFoundException;
        if (!flag) {
            return false;
        }
        String text = throwable.getMessage();
        if (text == null) {
            return false;
        }
        boolean flag2 = text.contains((CharSequence) "drawable");
        if (flag2) {
            return true;
        }
        boolean flag3 = text.contains((CharSequence) "Drawable");
        if (!flag3) {
            return false;
        }
        return true;
    }

    public void uncaughtException(Thread thread, Throwable throwable) {
        boolean flag = this.shouldWrapException(throwable);
        if (!flag) {
            java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.val$defHandler;
            uncaughtExceptionHandler.uncaughtException(thread, throwable);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String text = throwable.getMessage();
        stringBuilder.append(text);
        stringBuilder.append(". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
        String text2 = stringBuilder.toString();
        android.content.res.Resources.NotFoundException notFoundException = new android.content.res.Resources.NotFoundException(text2);
        Throwable throwable2 = throwable.getCause();
        ((Throwable) notFoundException).initCause(throwable2);
        StackTraceElement[] array = throwable.getStackTrace();
        ((Throwable) notFoundException).setStackTrace(array);
        java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.val$defHandler;
        uncaughtExceptionHandler2.uncaughtException(thread, (Throwable) notFoundException);
    }
}
