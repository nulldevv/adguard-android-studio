package lowered.O4;

/** RecyclerDataManager.kt (O4.c) */
public final class RecyclerDataManager {
    /** LO4/c$a; */
    public static Object f;
    /** LC3/a; */
    public static Object g;
    /** Lt7/a; */
    public Object chooseActiveSpaceId;
    /** LO4/a; */
    public Object dataDeliveryBlock;
    /** Ljava/util/List; */
    public Object spaces;
    /** LO4/d; */
    public Object activeSpace;
    /** Ljava/util/ArrayList; */
    public Object spaceActivityChangedListeners;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.O4.RecyclerDataManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O4.RecyclerDataManager$a) o0).$init(o1);
        api.O4.RecyclerDataManager.f = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.O4.RecyclerDataManager.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.O4.RecyclerDataManager.g = o0;
        return;
    }

    /** <init>(Lt7/a;Ljava/util/List;Lt7/a;)V */
    public static void initialize(Object self, Object getUserEntities, Object spaceSettingsList, Object chooseActiveSpaceId) throws Throwable {
        Object o0 = null;
        o0 = "getUserEntities";
        api.kotlin.jvm.internal.Intrinsics.g(getUserEntities, o0);
        o0 = "spaceSettingsList";
        api.kotlin.jvm.internal.Intrinsics.g(spaceSettingsList, o0);
        o0 = "chooseActiveSpaceId";
        api.kotlin.jvm.internal.Intrinsics.g(chooseActiveSpaceId, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O4.RecyclerDataManager) self).chooseActiveSpaceId = chooseActiveSpaceId;
        chooseActiveSpaceId = api.O4.DataDeliveryBlock.$allocate();
        ((api.O4.DataDeliveryBlock) chooseActiveSpaceId).$init(getUserEntities);
        ((api.O4.RecyclerDataManager) self).dataDeliveryBlock = chooseActiveSpaceId;
        getUserEntities = ((api.O4.RecyclerDataManager) self).g(spaceSettingsList);
        ((api.O4.RecyclerDataManager) self).spaces = getUserEntities;
        getUserEntities = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) getUserEntities).$init();
        ((api.O4.RecyclerDataManager) self).spaceActivityChangedListeners = getUserEntities;
        return;
    }

    /** a(LO4/c;)LO4/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.O4.RecyclerDataManager) arg1).activeSpace;
        return arg1;
    }

    /** b(Ljava/util/List;LN4/S;)Le7/E; */
    public static Object b(Object self, Object entitiesToAdd, Object entityToResolvePosition) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entitiesToAdd";
                    api.kotlin.jvm.internal.Intrinsics.g(entitiesToAdd, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.O4.Space) o0).c(entitiesToAdd, entityToResolvePosition);
                        entitiesToAdd = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    entitiesToAdd = caughtError;
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    entitiesToAdd = null;
                case 6:
                    bridge.Runtime.unlock(self);
                    return entitiesToAdd;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entitiesToAdd;
            }
        }
    }

    /** c(LN4/S;I)Le7/E; */
    public static Object c(Object self, Object entityToAdd, int position) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entityToAdd";
                    api.kotlin.jvm.internal.Intrinsics.g(entityToAdd, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        entityToAdd = ((api.O4.Space) o0).d(entityToAdd, position);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    entityToAdd = caughtError;
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    entityToAdd = null;
                case 6:
                    bridge.Runtime.unlock(self);
                    return entityToAdd;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entityToAdd;
            }
        }
    }

    /** d(LN4/S;LN4/S;)Le7/E; */
    public static Object d(Object self, Object entityToAdd, Object entityToResolvePosition) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entityToAdd";
                    api.kotlin.jvm.internal.Intrinsics.g(entityToAdd, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        entityToAdd = ((api.O4.Space) o0).e(entityToAdd, entityToResolvePosition);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    entityToAdd = caughtError;
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    entityToAdd = null;
                case 6:
                    bridge.Runtime.unlock(self);
                    return entityToAdd;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entityToAdd;
            }
        }
    }

    /** e(Lt7/a;)V */
    public static void e(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.O4.RecyclerDataManager) self).spaceActivityChangedListeners;
        ((api.java.util.ArrayList) o0).add(listener);
        return;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.O4.RecyclerDataManager.g;
                        o1 = api.O4.RecyclerDataManager$b.e;
                        ((api.C3.AsyncLoggerDecorator) o0).o(o1);
                        o0 = ((api.O4.RecyclerDataManager) self).chooseActiveSpaceId;
                        o0 = ((api.t7.Functions$a) o0).invoke();
                        o0 = bridge.Runtime.cast(o0, api.O4.SpaceId.class);
                        o1 = ((api.O4.RecyclerDataManager) self).spaces;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.O4.Space.class);
                        o3 = ((api.O4.Space) o3).getId();
                        i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o0);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.O4.Space.class);
                        i0 = 0;
                        o0 = null;
                        if (o2 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = api.O4.RecyclerDataManager.g;
                        o2 = "Active recycler state not found by ID";
                        ((api.C3.AsyncLoggerDecorator) o1).n(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 10:
                    try {
                        o1 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                        if (i1 != 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o1 = api.O4.RecyclerDataManager.g;
                        o3 = api.O4.RecyclerDataManager$c.$allocate();
                        ((api.O4.RecyclerDataManager$c) o3).$init(o2, self);
                        ((api.C3.AsyncLoggerDecorator) o1).o(o3);
                        o1 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        ((api.O4.Space) o1).k(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        ((api.O4.RecyclerDataManager) self).activeSpace = o2;
                        o1 = ((api.O4.RecyclerDataManager) self).spaceActivityChangedListeners;
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.t7.Functions$a.class);
                        ((api.t7.Functions$a) o2).invoke();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        o1 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o1 == null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        i0 = ((api.O4.Space) o1).f();
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        o1 = api.O4.RecyclerDataManager.g;
                        o2 = "Active recycler state doesn\'t exist, return false";
                        ((api.C3.AsyncLoggerDecorator) o1).n(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 20:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** g(Ljava/util/List;)Ljava/util/List; */
    public static Object g(Object self, Object spaceSettingsList) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(spaceSettingsList, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    spaceSettingsList = ((api.java.lang.Iterable) spaceSettingsList).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) spaceSettingsList).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) spaceSettingsList).next();
                    o1 = bridge.Runtime.cast(o1, api.O4.SpaceSettings.class);
                    o9 = api.O4.Space.$allocate();
                    o3 = ((api.O4.SpaceSettings) o1).b();
                    o4 = ((api.O4.SpaceSettings) o1).c();
                    o2 = ((api.O4.RecyclerDataManager) self).dataDeliveryBlock;
                    o5 = ((api.O4.SpaceSettings) o1).d();
                    i6 = ((api.O4.SpaceSettings) o1).g();
                    o5 = ((api.O4.DataDeliveryBlock) o2).i(o5, i6);
                    o6 = ((api.O4.SpaceSettings) o1).a();
                    o7 = ((api.O4.SpaceSettings) o1).f();
                    i8 = ((api.O4.SpaceSettings) o1).e();
                    o2 = o9;
                    ((api.O4.Space) o2).$init(o3, o4, o5, o6, o7, i8);
                    ((api.java.util.Collection) o0).add(o9);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.O4.RecyclerDataManager.g;
                        o1 = api.O4.RecyclerDataManager$d.e;
                        ((api.C3.AsyncLoggerDecorator) o0).o(o1);
                        o1 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.O4.Space) o1).g();
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.f7.q.m();
                        o2 = "The active recycler state doesn\'t exist";
                        ((api.C3.AsyncLoggerDecorator) o0).n(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** i(LN4/S;)I */
    public static int i(Object self, Object entity) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entity";
                    api.kotlin.jvm.internal.Intrinsics.g(entity, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.O4.Space) o0).i(entity);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    entity = caughtError;
                    block = 7; continue;
                case 5:
                    iA1 = -1;
                case 6:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entity;
            }
        }
    }

    /** j(Ljava/util/List;)Z */
    public static int j(Object self, Object entities) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.O4.Space) o0).l(entities);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    entities = caughtError;
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    entities = null;
                case 6:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entities;
            }
        }
    }

    /** k(LN4/S;)I */
    public static int k(Object self, Object entity) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entity";
                    api.kotlin.jvm.internal.Intrinsics.g(entity, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.O4.Space) o0).m(entity);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    entity = caughtError;
                    block = 7; continue;
                case 5:
                    iA1 = -1;
                case 6:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entity;
            }
        }
    }

    /** l(LN4/S;LN4/S;)Le7/E; */
    public static Object l(Object self, Object newEntity, Object entityToResolvePosition) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newEntity";
                    api.kotlin.jvm.internal.Intrinsics.g(newEntity, o0);
                    o0 = "entityToResolvePosition";
                    api.kotlin.jvm.internal.Intrinsics.g(entityToResolvePosition, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).activeSpace;
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        newEntity = ((api.O4.Space) o0).n(newEntity, entityToResolvePosition);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    newEntity = caughtError;
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    newEntity = null;
                case 6:
                    bridge.Runtime.unlock(self);
                    return newEntity;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) newEntity;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.RecyclerDataManager) self).dataDeliveryBlock;
                        ((api.O4.DataDeliveryBlock) o0).l();
                        o0 = ((api.O4.RecyclerDataManager) self).spaces;
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.O4.Space.class);
                        ((api.O4.Space) o1).o();
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
