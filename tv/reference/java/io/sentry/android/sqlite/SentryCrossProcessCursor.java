package io.sentry.android.sqlite;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.CrossProcessCursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.sqlite.b, reason: use source file name */
/* JADX INFO: compiled from: SentryCrossProcessCursor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tH\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ \u0010\u0015\u001a\n \u000f*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\f2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\f2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001aJ \u0010\u001c\u001a\n \u000f*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ6\u0010\u001f\u001a(\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00050\u0005 \u000f*\u0014\u0012\u000e\b\u0001\u0012\n \u000f*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u001e0\u001eH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\n \u000f*\u0004\u0018\u00010$0$H\u0096\u0001¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020'2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b*\u0010+J\u0018\u0010-\u001a\u00020,2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\n \u000f*\u0004\u0018\u00010/0/H\u0096\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b2\u0010\u0018J\u0018\u00104\u001a\u0002032\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b4\u00105J \u00106\u001a\n \u000f*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b6\u0010\u001dJ\u0018\u00107\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b7\u0010+J\u0010\u00109\u001a\u000208H\u0096\u0001¢\u0006\u0004\b9\u0010:J\u0018\u0010<\u001a\n \u000f*\u0004\u0018\u00010;0;H\u0096\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u000208H\u0096\u0001¢\u0006\u0004\b>\u0010:J\u0010\u0010?\u001a\u000208H\u0096\u0001¢\u0006\u0004\b?\u0010:J\u0010\u0010@\u001a\u000208H\u0096\u0001¢\u0006\u0004\b@\u0010:J\u0010\u0010A\u001a\u000208H\u0096\u0001¢\u0006\u0004\bA\u0010:J\u0010\u0010B\u001a\u000208H\u0096\u0001¢\u0006\u0004\bB\u0010:J\u0018\u0010C\u001a\u0002082\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\bC\u0010DJ\u0018\u0010E\u001a\u0002082\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\bE\u0010DJ\u0010\u0010F\u001a\u000208H\u0096\u0001¢\u0006\u0004\bF\u0010:J\u0010\u0010G\u001a\u000208H\u0096\u0001¢\u0006\u0004\bG\u0010:J\u0010\u0010H\u001a\u000208H\u0096\u0001¢\u0006\u0004\bH\u0010:J\u0018\u0010I\u001a\u0002082\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\bI\u0010DJ\u0010\u0010J\u001a\u000208H\u0096\u0001¢\u0006\u0004\bJ\u0010:J \u0010L\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010K0KH\u0096\u0001¢\u0006\u0004\bL\u0010MJ \u0010O\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010N0NH\u0096\u0001¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u000208H\u0097\u0001¢\u0006\u0004\bQ\u0010:J(\u0010R\u001a\n \u000f*\u0004\u0018\u00010$0$2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010$0$H\u0096\u0001¢\u0006\u0004\bR\u0010SJ \u0010T\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010$0$H\u0096\u0001¢\u0006\u0004\bT\u0010UJ0\u0010W\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010V0V2\u000e\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010/0/H\u0096\u0001¢\u0006\u0004\bW\u0010XJ \u0010Y\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010K0KH\u0096\u0001¢\u0006\u0004\bY\u0010MJ \u0010Z\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010N0NH\u0096\u0001¢\u0006\u0004\bZ\u0010PJ\u000f\u0010[\u001a\u00020\fH\u0016¢\u0006\u0004\b[\u0010\u0018J\u001f\u0010^\u001a\u0002082\u0006\u0010\\\u001a\u00020\f2\u0006\u0010]\u001a\u00020\fH\u0016¢\u0006\u0004\b^\u0010_J!\u0010b\u001a\u00020\t2\u0006\u0010`\u001a\u00020\f2\b\u0010a\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bb\u0010cR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006m"}, m19802d2 = {"Lio/sentry/android/sqlite/b;", "Landroid/database/CrossProcessCursor;", "delegate", "Lio/sentry/android/sqlite/a;", "spanManager", "", "sql", "<init>", "(Landroid/database/CrossProcessCursor;Lio/sentry/android/sqlite/a;Ljava/lang/String;)V", "Lm6/E;", "close", "()V", "", "p0", "Landroid/database/CharArrayBuffer;", "kotlin.jvm.PlatformType", "p1", "copyStringToBuffer", "(ILandroid/database/CharArrayBuffer;)V", "deactivate", "", "getBlob", "(I)[B", "getColumnCount", "()I", "getColumnIndex", "(Ljava/lang/String;)I", "getColumnIndexOrThrow", "getColumnName", "(I)Ljava/lang/String;", "", "getColumnNames", "()[Ljava/lang/String;", "", "getDouble", "(I)D", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "", "getFloat", "(I)F", "getInt", "(I)I", "", "getLong", "(I)J", "Landroid/net/Uri;", "getNotificationUri", "()Landroid/net/Uri;", "getPosition", "", "getShort", "(I)S", "getString", "getType", "", "getWantsAllOnMoveCalls", "()Z", "Landroid/database/CursorWindow;", "getWindow", "()Landroid/database/CursorWindow;", "isAfterLast", "isBeforeFirst", "isClosed", "isFirst", "isLast", "isNull", "(I)Z", "move", "moveToFirst", "moveToLast", "moveToNext", "moveToPosition", "moveToPrevious", "Landroid/database/ContentObserver;", "registerContentObserver", "(Landroid/database/ContentObserver;)V", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "(Landroid/database/DataSetObserver;)V", "requery", "respond", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "setExtras", "(Landroid/os/Bundle;)V", "Landroid/content/ContentResolver;", "setNotificationUri", "(Landroid/content/ContentResolver;Landroid/net/Uri;)V", "unregisterContentObserver", "unregisterDataSetObserver", "getCount", "oldPosition", "newPosition", "onMove", "(II)Z", "position", "window", "fillWindow", "(ILandroid/database/CursorWindow;)V", "e", "Landroid/database/CrossProcessCursor;", IntegerTokenConverter.CONVERTER_KEY, "Lio/sentry/android/sqlite/a;", "j", "Ljava/lang/String;", "k", "Z", "isSpanStarted", "sentry-android-sqlite_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class SentryCrossProcessCursor implements CrossProcessCursor {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CrossProcessCursor delegate;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SQLiteSpanManager spanManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String sql;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isSpanStarted;

    /* JADX INFO: renamed from: io.sentry.android.sqlite.b$a */
    /* JADX INFO: compiled from: SentryCrossProcessCursor.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f15269i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CursorWindow f15270j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i9, CursorWindow cursorWindow) {
            super(0);
            this.f15269i = i9;
            this.f15270j = cursorWindow;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SentryCrossProcessCursor.this.delegate.fillWindow(this.f15269i, this.f15270j);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.b$b */
    /* JADX INFO: compiled from: SentryCrossProcessCursor.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Integer> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(SentryCrossProcessCursor.this.delegate.getCount());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.sqlite.b$c */
    /* JADX INFO: compiled from: SentryCrossProcessCursor.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f15273i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f15274j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i9, int i10) {
            super(0);
            this.f15273i = i9;
            this.f15274j = i10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(SentryCrossProcessCursor.this.delegate.onMove(this.f15273i, this.f15274j));
        }
    }

    public SentryCrossProcessCursor(CrossProcessCursor delegate, SQLiteSpanManager spanManager, String sql) {
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(spanManager, "spanManager");
        Intrinsics.m19859f(sql, "sql");
        this.delegate = delegate;
        this.spanManager = spanManager;
        this.sql = sql;
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int p9, CharArrayBuffer p10) {
        this.delegate.copyStringToBuffer(p9, p10);
    }

    @Override // android.database.Cursor
    public void deactivate() {
        this.delegate.deactivate();
    }

    @Override // android.database.CrossProcessCursor
    public void fillWindow(int position, CursorWindow window) {
        if (this.isSpanStarted) {
            this.delegate.fillWindow(position, window);
        } else {
            this.isSpanStarted = true;
            this.spanManager.m17328a(this.sql, new a(position, window));
        }
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int p9) {
        return this.delegate.getBlob(p9);
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        return this.delegate.getColumnCount();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String p9) {
        return this.delegate.getColumnIndex(p9);
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String p9) {
        return this.delegate.getColumnIndexOrThrow(p9);
    }

    @Override // android.database.Cursor
    public String getColumnName(int p9) {
        return this.delegate.getColumnName(p9);
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.delegate.getColumnNames();
    }

    @Override // android.database.Cursor
    public int getCount() {
        if (this.isSpanStarted) {
            return this.delegate.getCount();
        }
        this.isSpanStarted = true;
        return ((Number) this.spanManager.m17328a(this.sql, new b())).intValue();
    }

    @Override // android.database.Cursor
    public double getDouble(int p9) {
        return this.delegate.getDouble(p9);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return this.delegate.getExtras();
    }

    @Override // android.database.Cursor
    public float getFloat(int p9) {
        return this.delegate.getFloat(p9);
    }

    @Override // android.database.Cursor
    public int getInt(int p9) {
        return this.delegate.getInt(p9);
    }

    @Override // android.database.Cursor
    public long getLong(int p9) {
        return this.delegate.getLong(p9);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return this.delegate.getNotificationUri();
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.delegate.getPosition();
    }

    @Override // android.database.Cursor
    public short getShort(int p9) {
        return this.delegate.getShort(p9);
    }

    @Override // android.database.Cursor
    public String getString(int p9) {
        return this.delegate.getString(p9);
    }

    @Override // android.database.Cursor
    public int getType(int p9) {
        return this.delegate.getType(p9);
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return this.delegate.getWantsAllOnMoveCalls();
    }

    @Override // android.database.CrossProcessCursor
    public CursorWindow getWindow() {
        return this.delegate.getWindow();
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return this.delegate.isAfterLast();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return this.delegate.isBeforeFirst();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return this.delegate.isClosed();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.delegate.isFirst();
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.delegate.isLast();
    }

    @Override // android.database.Cursor
    public boolean isNull(int p9) {
        return this.delegate.isNull(p9);
    }

    @Override // android.database.Cursor
    public boolean move(int p9) {
        return this.delegate.move(p9);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        return this.delegate.moveToFirst();
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        return this.delegate.moveToLast();
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        return this.delegate.moveToNext();
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int p9) {
        return this.delegate.moveToPosition(p9);
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        return this.delegate.moveToPrevious();
    }

    @Override // android.database.CrossProcessCursor
    public boolean onMove(int oldPosition, int newPosition) {
        if (this.isSpanStarted) {
            return this.delegate.onMove(oldPosition, newPosition);
        }
        this.isSpanStarted = true;
        return ((Boolean) this.spanManager.m17328a(this.sql, new c(oldPosition, newPosition))).booleanValue();
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver p9) {
        this.delegate.registerContentObserver(p9);
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver p9) {
        this.delegate.registerDataSetObserver(p9);
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return this.delegate.requery();
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle p9) {
        return this.delegate.respond(p9);
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle p9) {
        this.delegate.setExtras(p9);
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver p9, Uri p10) {
        this.delegate.setNotificationUri(p9, p10);
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver p9) {
        this.delegate.unregisterContentObserver(p9);
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver p9) {
        this.delegate.unregisterDataSetObserver(p9);
    }
}
