package lowered.I;

/** HomeStoryCardsManagerImpl.kt (I.b) */
public final class HomeStoryCardsManagerImpl {
    /** LE1/z; */
    public Object storage;
    /** Ljava/lang/Object; */
    public Object lock;

    /** <init>(LE1/z;)V */
    public static void initialize(Object self, Object storage) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I.HomeStoryCardsManagerImpl) self).storage = storage;
        storage = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) storage).$init();
        ((api.I.HomeStoryCardsManagerImpl) self).lock = storage;
        return;
    }

    /** a(Lcom/adguard/android/model/Card;)V */
    public static void a(Object self, Object card) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "card";
                    api.kotlin.jvm.internal.Intrinsics.g(card, o0);
                    o0 = ((api.I.HomeStoryCardsManagerImpl) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I.HomeStoryCardsManagerImpl) self).getShownCards();
                        i2 = ((api.java.util.List) o1).contains(card);
                        if (i2 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.I.HomeStoryCardsManagerImpl) self).storage;
                        card = api.f7.q.I0(o1, card);
                        o1 = api.java.util.ArrayList.$allocate();
                        i3 = 10;
                        i3 = api.f7.q.x(card, i3);
                        ((api.java.util.ArrayList) o1).$init(i3);
                        card = ((api.java.lang.Iterable) card).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i3 = ((api.java.util.Iterator) card).hasNext();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.java.util.Iterator) card).next();
                        o3 = bridge.Runtime.cast(o3, api.com.adguard.android.model.Card.class);
                        i3 = ((api.com.adguard.android.model.Card) o3).getCode();
                        o3 = api.java.lang.Integer.valueOf(i3);
                        ((api.java.util.Collection) o1).add(o3);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        card = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.E1.HomeStoryCardsStorage) o2).b(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        card = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return;
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) card;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object getShownCards(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I.HomeStoryCardsManagerImpl) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I.HomeStoryCardsManagerImpl) self).storage;
                        o1 = ((api.E1.HomeStoryCardsStorage) o1).a();
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                        i3 = ((api.java.lang.Number) o3).intValue();
                        o4 = api.com.adguard.android.model.Card.Companion;
                        i5 = 2;
                        i6 = 0;
                        o6 = null;
                        o3 = api.x5.Countable$a.ofOrNull$default(o4, i3, o6, i5, o6);
                        o3 = bridge.Runtime.cast(o3, api.com.adguard.android.model.Card.class);
                        if (o3 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Collection) o2).add(o3);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o2 = api.f7.q.m();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
