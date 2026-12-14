package b8;

/** SafeCollector.kt */
public final class j implements r6.g {
    public final Throwable e;
    public final r6.g i;

    public j(Throwable throwable, r6.g item) {
        this.e = throwable;
        this.i = item;
    }

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        r6.g item = this.i;
        return item.fold(object, function2);
    }

    public r6.g$b get(r6.g$c item) {
        r6.g item2 = this.i;
        return item2.get(item);
    }

    public r6.g minusKey(r6.g$c item) {
        r6.g item2 = this.i;
        return item2.minusKey(item);
    }

    public r6.g plus(r6.g item) {
        r6.g item2 = this.i;
        return item2.plus(item);
    }
}
