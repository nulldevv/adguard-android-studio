package T8;

/** SafeCollector.kt */
public final class j implements j7.g {
    public final Throwable e;
    public final j7.g i;

    public j(Throwable throwable, j7.g item) {
        this.e = throwable;
        this.i = item;
    }

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        j7.g item = this.i;
        return item.fold(object, function2);
    }

    public j7.g$b get(j7.g$c item) {
        j7.g item2 = this.i;
        return item2.get(item);
    }

    public j7.g minusKey(j7.g$c item) {
        j7.g item2 = this.i;
        return item2.minusKey(item);
    }

    public j7.g plus(j7.g item) {
        j7.g item2 = this.i;
        return item2.plus(item);
    }
}
