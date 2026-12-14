package lowered.C1;

/** C1.c */
public final class c {
    /** LC1/c; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C1.c.$allocate();
        ((api.C1.c) o0).$init();
        api.C1.c.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i4 = 0, i6 = 0;
        o0 = api.C1.b.TableName;
        o0 = ((api.C1.b) o0).getKey();
        o1 = api.i4.b.$allocate();
        o2 = api.C1.b.ColumnUid;
        o2 = ((api.C1.b) o2).getKey();
        o3 = api.i4.c$b.a;
        i4 = 3;
        o4 = new api.i4.a[i4];
        o5 = api.i4.a$d.a;
        i6 = 0;
        o6 = null;
        ((Object[]) o4)[i6] = o5;
        o5 = api.i4.a$a.a;
        i6 = 1;
        ((Object[]) o4)[i6] = o5;
        o5 = api.i4.a$c.a;
        i6 = 2;
        ((Object[]) o4)[i6] = o5;
        o4 = api.f7.q.p(o4);
        ((api.i4.b) o1).$init(o2, o3, o4);
        o2 = api.i4.b.$allocate();
        o4 = api.C1.b.ColumnNetworkType;
        o4 = ((api.C1.b) o4).getKey();
        o5 = api.i4.c$a.a;
        ((api.i4.b) o2).$init(o4, o5);
        o4 = api.i4.b.$allocate();
        o5 = api.C1.b.ColumnPackageName;
        o5 = ((api.C1.b) o5).getKey();
        o6 = api.i4.c$c.a;
        ((api.i4.b) o4).$init(o5, o6);
        o5 = api.i4.b.$allocate();
        o7 = api.C1.b.ColumnServerAddress;
        o7 = ((api.C1.b) o7).getKey();
        ((api.i4.b) o5).$init(o7, o6);
        o6 = api.i4.b.$allocate();
        o7 = api.C1.b.ColumnAverageTime;
        o7 = ((api.C1.b) o7).getKey();
        ((api.i4.b) o6).$init(o7, o3);
        o7 = api.i4.b.$allocate();
        o8 = api.C1.b.ColumnBytesSent;
        o8 = ((api.C1.b) o8).getKey();
        ((api.i4.b) o7).$init(o8, o3);
        o8 = api.i4.b.$allocate();
        o9 = api.C1.b.ColumnBytesReceived;
        o9 = ((api.C1.b) o9).getKey();
        ((api.i4.b) o8).$init(o9, o3);
        o9 = api.i4.b.$allocate();
        o10 = api.C1.b.ColumnBytesSaved;
        o10 = ((api.C1.b) o10).getKey();
        ((api.i4.b) o9).$init(o10, o3);
        o10 = api.i4.b.$allocate();
        o11 = api.C1.b.ColumnBlockedAds;
        o11 = ((api.C1.b) o11).getKey();
        ((api.i4.b) o10).$init(o11, o3);
        o11 = api.i4.b.$allocate();
        o12 = api.C1.b.ColumnBlockedThreats;
        o12 = ((api.C1.b) o12).getKey();
        ((api.i4.b) o11).$init(o12, o3);
        o12 = api.i4.b.$allocate();
        o13 = api.C1.b.ColumnBlockedTrackers;
        o13 = ((api.C1.b) o13).getKey();
        ((api.i4.b) o12).$init(o13, o3);
        o13 = api.i4.b.$allocate();
        o14 = api.C1.b.ColumnTotalRequests;
        o14 = ((api.C1.b) o14).getKey();
        ((api.i4.b) o13).$init(o14, o3);
        o3 = o4;
        o4 = o5;
        o5 = o6;
        o6 = o7;
        o7 = o8;
        o8 = o9;
        o9 = o10;
        o10 = o11;
        o11 = o12;
        o12 = o13;
        o1 = new api.i4.b[] {(api.i4.b) o1, (api.i4.b) o2, (api.i4.b) o3, (api.i4.b) o4, (api.i4.b) o5, (api.i4.b) o6, (api.i4.b) o7, (api.i4.b) o8, (api.i4.b) o9, (api.i4.b) o10, (api.i4.b) o11, (api.i4.b) o12};
        o1 = api.f7.q.p(o1);
        ((api.h4.d) self).$init(o0, o1);
        return;
    }
}
