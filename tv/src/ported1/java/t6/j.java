package t6;

/** ContinuationImpl.kt */
public abstract class j extends t6.a {
    public j(r6.d item) {
        super(item);
        if (item == null) {
            return;
        }
        r6.g item2 = item.getContext();
        r6.h item3 = r6.h.e;
        if (item2 != item3) {
            String text = "Coroutines with restricted suspension must have EmptyCoroutineContext".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }

    public r6.g getContext() {
        r6.h item = r6.h.e;
        return item;
    }
}
