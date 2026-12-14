package P;

/** TempDatabaseAdapter.kt */
public final class b implements h4.a {
    public static final P.b$a l;
    public final l4.c e;
    public final e4.f i;
    public final m3.N j;
    public final e7.g k;

    static {
        P.b$a item = new P.b$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public b(l4.c fsAdapter, e4.f systemCallConfiguration, m3.N threading) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        kotlin.jvm.internal.p.g((Object) systemCallConfiguration, "systemCallConfiguration");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.e = fsAdapter;
        this.i = systemCallConfiguration;
        this.j = threading;
        P.b$b item = new P.b$b(this);
        e7.g item2 = e7.h.b((t7.a) item);
        this.k = item2;
    }

    public static final l4.c f(P.b item) {
        return item.e;
    }

    public static final e4.f i(P.b item) {
        return item.i;
    }

    public static final m3.N n(P.b item) {
        return item.j;
    }

    public e4.e A(h4.d tableInfo, String sql) {
        kotlin.jvm.internal.p.g((Object) tableInfo, "tableInfo");
        kotlin.jvm.internal.p.g((Object) sql, "sql");
        h4.a item = this.p();
        return item.A(tableInfo, sql);
    }

    public boolean C0(java.util.List statements) {
        kotlin.jvm.internal.p.g((Object) statements, "statements");
        h4.a item = this.p();
        return item.C0(statements);
    }

    public boolean E(h4.d tableInfo) {
        kotlin.jvm.internal.p.g((Object) tableInfo, "tableInfo");
        h4.a item = this.p();
        return item.E(tableInfo);
    }

    public boolean M0(String sql) {
        kotlin.jvm.internal.p.g((Object) sql, "sql");
        h4.a item = this.p();
        return item.M0(sql);
    }

    public boolean N0(k4.a query) {
        kotlin.jvm.internal.p.g((Object) query, "query");
        h4.a item = this.p();
        return item.N0(query);
    }

    public void close() {

    }

    public e4.e k0(h4.d tableInfo) {
        kotlin.jvm.internal.p.g((Object) tableInfo, "tableInfo");
        h4.a item = this.p();
        return item.k0(tableInfo);
    }

    public boolean m0(h4.d tableInfo) {
        kotlin.jvm.internal.p.g((Object) tableInfo, "tableInfo");
        h4.a item = this.p();
        return item.m0(tableInfo);
    }

    public final h4.a p() {
        e7.g item = this.k;
        Object object = item.getValue();
        return (h4.a) object;
    }

    public boolean u0(h4.d tableInfo, String sql) {
        kotlin.jvm.internal.p.g((Object) tableInfo, "tableInfo");
        kotlin.jvm.internal.p.g((Object) sql, "sql");
        h4.a item = this.p();
        return item.u0(tableInfo, sql);
    }

    public boolean z0(String name, java.util.List parameterTypes, j4.a returnType, boolean flag, com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction function) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) parameterTypes, "parameterTypes");
        kotlin.jvm.internal.p.g((Object) returnType, "returnType");
        kotlin.jvm.internal.p.g((Object) function, "function");
        h4.a item = this.p();
        return item.z0(name, parameterTypes, returnType, flag, function);
    }
}
