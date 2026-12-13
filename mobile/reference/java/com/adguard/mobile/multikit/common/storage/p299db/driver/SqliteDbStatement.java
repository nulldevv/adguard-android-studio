package com.adguard.mobile.multikit.common.storage.p299db.driver;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: SqliteDbStatement.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\b\u0010\tJ\"\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0082 ¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0012\u0010\u0005J\"\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0082 ¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0082 ¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0082 ¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0011¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010(¨\u0006)"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "", "", "nativeStmtPtr", "<init>", "(J)V", "stmtPtr", "", "nativeStep", "(J)Z", "", "columnIndex", "", "nativeColumnStringUtf8", "(JI)Ljava/lang/String;", "nativeColumnLong", "(JI)Ljava/lang/Long;", "Le7/E;", "nativeFinalize", "columnName", "nativeColumnStringUtf8ByName", "(JLjava/lang/String;)Ljava/lang/String;", "nativeColumnIntByName", "(JLjava/lang/String;)Ljava/lang/Integer;", "nativeColumnLongByName", "(JLjava/lang/String;)Ljava/lang/Long;", "g", "()Z", DateTokenConverter.CONVERTER_KEY, "(I)Ljava/lang/String;", "b", "(I)Ljava/lang/Long;", "f", "()V", "e", "(Ljava/lang/String;)Ljava/lang/String;", "a", "(Ljava/lang/String;)Ljava/lang/Integer;", "c", "(Ljava/lang/String;)Ljava/lang/Long;", "J", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SqliteDbStatement {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long nativeStmtPtr;

    public SqliteDbStatement(long j10) {
        this.nativeStmtPtr = j10;
    }

    private final native Integer nativeColumnIntByName(long stmtPtr, String columnName);

    private final native Long nativeColumnLong(long stmtPtr, int columnIndex);

    private final native Long nativeColumnLongByName(long stmtPtr, String columnName);

    private final native String nativeColumnStringUtf8(long stmtPtr, int columnIndex);

    private final native String nativeColumnStringUtf8ByName(long stmtPtr, String columnName);

    private final native void nativeFinalize(long stmtPtr);

    private final native boolean nativeStep(long stmtPtr);

    /* JADX INFO: renamed from: a */
    public final Integer m23766a(String columnName) {
        Intrinsics3.m34267g(columnName, "columnName");
        return nativeColumnIntByName(this.nativeStmtPtr, columnName);
    }

    /* JADX INFO: renamed from: b */
    public final Long m23767b(int columnIndex) {
        return nativeColumnLong(this.nativeStmtPtr, columnIndex);
    }

    /* JADX INFO: renamed from: c */
    public final Long m23768c(String columnName) {
        Intrinsics3.m34267g(columnName, "columnName");
        return nativeColumnLongByName(this.nativeStmtPtr, columnName);
    }

    /* JADX INFO: renamed from: d */
    public final String m23769d(int columnIndex) {
        return nativeColumnStringUtf8(this.nativeStmtPtr, columnIndex);
    }

    /* JADX INFO: renamed from: e */
    public final String m23770e(String columnName) {
        Intrinsics3.m34267g(columnName, "columnName");
        return nativeColumnStringUtf8ByName(this.nativeStmtPtr, columnName);
    }

    /* JADX INFO: renamed from: f */
    public final void m23771f() {
        nativeFinalize(this.nativeStmtPtr);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m23772g() {
        return nativeStep(this.nativeStmtPtr);
    }
}
