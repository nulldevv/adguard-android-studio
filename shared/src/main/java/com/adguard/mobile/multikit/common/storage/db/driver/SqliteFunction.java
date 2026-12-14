package com.adguard.mobile.multikit.common.storage.db.driver;

/** Executes a function registered with SQLite. */
@FunctionalInterface
public interface SqliteFunction {
    Object execute(Object[] arguments);
}
