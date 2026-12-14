package l7;

/** ContinuationImpl.kt */
public abstract class j extends l7.a {
    public j(j7.d item) {
        super(item);
        if (item == null) {
            return;
        }
        j7.g item2 = item.getContext();
        j7.h item3 = j7.h.e;
        if (item2 != item3) {
            String text = "Coroutines with restricted suspension must have EmptyCoroutineContext".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }

    public j7.g getContext() {
        j7.h item = j7.h.e;
        return item;
    }
}
