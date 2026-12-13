package ch.qos.logback.classic.p268db.names;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class DefaultDBNameResolver implements DBNameResolver {
    @Override // ch.qos.logback.classic.p268db.names.DBNameResolver
    public <N extends Enum<?>> String getColumnName(N n9) {
        return n9.toString().toLowerCase(Locale.US);
    }

    @Override // ch.qos.logback.classic.p268db.names.DBNameResolver
    public <N extends Enum<?>> String getTableName(N n9) {
        return n9.toString().toLowerCase(Locale.US);
    }
}
