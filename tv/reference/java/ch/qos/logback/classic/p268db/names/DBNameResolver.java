package ch.qos.logback.classic.p268db.names;

/* JADX INFO: loaded from: classes.dex */
public interface DBNameResolver {
    <N extends Enum<?>> String getColumnName(N n9);

    <N extends Enum<?>> String getTableName(N n9);
}
