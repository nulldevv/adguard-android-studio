.class public final Landroidx/work/impl/model/RawWorkInfoDao_Impl;
.super Ljava/lang/Object;
.source "RawWorkInfoDao_Impl.java"

# interfaces
.implements Landroidx/work/impl/model/RawWorkInfoDao;


# instance fields
.field private final __db:Landroidx/room/RoomDatabase;


# direct methods
.method public constructor <init>(Landroidx/room/RoomDatabase;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 5
    .line 6
    return-void
.end method

.method private __fetchRelationshipWorkProgressAsandroidxWorkData(Ljava/util/HashMap;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Landroidx/work/Data;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x3e7

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-le v1, v2, :cond_4

    .line 20
    .line 21
    new-instance v1, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    move v4, v3

    .line 31
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v1, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 53
    .line 54
    if-ne v4, v2, :cond_1

    .line 55
    .line 56
    invoke-direct {p0, v1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkProgressAsandroidxWorkData(Ljava/util/HashMap;)V

    .line 57
    .line 58
    .line 59
    new-instance v1, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    if-lez v4, :cond_3

    .line 66
    .line 67
    invoke-direct {p0, v1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkProgressAsandroidxWorkData(Ljava/util/HashMap;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void

    .line 71
    :cond_4
    invoke-static {}, Landroidx/room/util/StringUtil;->newStringBuilder()Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN ("

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-static {v1, v2}, Landroidx/room/util/StringUtil;->appendPlaceholders(Ljava/lang/StringBuilder;I)V

    .line 85
    .line 86
    .line 87
    const-string v4, ")"

    .line 88
    .line 89
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {v1, v2}, Landroidx/room/RoomSQLiteQuery;->acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const/4 v2, 0x1

    .line 105
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_6

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, Ljava/lang/String;

    .line 116
    .line 117
    if-nez v4, :cond_5

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Landroidx/room/RoomSQLiteQuery;->bindNull(I)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_5
    invoke-virtual {v1, v2, v4}, Landroidx/room/RoomSQLiteQuery;->bindString(ILjava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_6
    iget-object v0, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 130
    .line 131
    const/4 v2, 0x0

    .line 132
    invoke-static {v0, v1, v3, v2}, Landroidx/room/util/DBUtil;->query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    :try_start_0
    const-string/jumbo v1, "work_spec_id"

    .line 137
    .line 138
    .line 139
    invoke-static {v0, v1}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    const/4 v4, -0x1

    .line 144
    if-ne v1, v4, :cond_7

    .line 145
    .line 146
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_7
    :goto_3
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-eqz v4, :cond_9

    .line 155
    .line 156
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    check-cast v4, Ljava/util/ArrayList;

    .line 165
    .line 166
    if-eqz v4, :cond_7

    .line 167
    .line 168
    invoke-interface {v0, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-eqz v5, :cond_8

    .line 173
    .line 174
    move-object v5, v2

    .line 175
    goto :goto_4

    .line 176
    :cond_8
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    :goto_4
    invoke-static {v5}, Landroidx/work/Data;->fromByteArray([B)Landroidx/work/Data;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 185
    .line 186
    .line 187
    goto :goto_3

    .line 188
    :catchall_0
    move-exception p1

    .line 189
    goto :goto_5

    .line 190
    :cond_9
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :goto_5
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 195
    .line 196
    .line 197
    throw p1
.end method

.method private __fetchRelationshipWorkTagAsjavaLangString(Ljava/util/HashMap;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x3e7

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-le v1, v2, :cond_4

    .line 20
    .line 21
    new-instance v1, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    move v4, v3

    .line 31
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v1, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 53
    .line 54
    if-ne v4, v2, :cond_1

    .line 55
    .line 56
    invoke-direct {p0, v1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkTagAsjavaLangString(Ljava/util/HashMap;)V

    .line 57
    .line 58
    .line 59
    new-instance v1, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    if-lez v4, :cond_3

    .line 66
    .line 67
    invoke-direct {p0, v1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkTagAsjavaLangString(Ljava/util/HashMap;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void

    .line 71
    :cond_4
    invoke-static {}, Landroidx/room/util/StringUtil;->newStringBuilder()Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN ("

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-static {v1, v2}, Landroidx/room/util/StringUtil;->appendPlaceholders(Ljava/lang/StringBuilder;I)V

    .line 85
    .line 86
    .line 87
    const-string v4, ")"

    .line 88
    .line 89
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {v1, v2}, Landroidx/room/RoomSQLiteQuery;->acquire(Ljava/lang/String;I)Landroidx/room/RoomSQLiteQuery;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const/4 v2, 0x1

    .line 105
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_6

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, Ljava/lang/String;

    .line 116
    .line 117
    if-nez v4, :cond_5

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Landroidx/room/RoomSQLiteQuery;->bindNull(I)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_5
    invoke-virtual {v1, v2, v4}, Landroidx/room/RoomSQLiteQuery;->bindString(ILjava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_6
    iget-object v0, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 130
    .line 131
    const/4 v2, 0x0

    .line 132
    invoke-static {v0, v1, v3, v2}, Landroidx/room/util/DBUtil;->query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    :try_start_0
    const-string/jumbo v1, "work_spec_id"

    .line 137
    .line 138
    .line 139
    invoke-static {v0, v1}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    const/4 v4, -0x1

    .line 144
    if-ne v1, v4, :cond_7

    .line 145
    .line 146
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_7
    :goto_3
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-eqz v4, :cond_9

    .line 155
    .line 156
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    check-cast v4, Ljava/util/ArrayList;

    .line 165
    .line 166
    if-eqz v4, :cond_7

    .line 167
    .line 168
    invoke-interface {v0, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-eqz v5, :cond_8

    .line 173
    .line 174
    move-object v5, v2

    .line 175
    goto :goto_4

    .line 176
    :cond_8
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    :goto_4
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :catchall_0
    move-exception p1

    .line 185
    goto :goto_5

    .line 186
    :cond_9
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :goto_5
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 191
    .line 192
    .line 193
    throw p1
.end method

.method public static synthetic access$000(Landroidx/work/impl/model/RawWorkInfoDao_Impl;)Landroidx/room/RoomDatabase;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkTagAsjavaLangString(Ljava/util/HashMap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkProgressAsandroidxWorkData(Ljava/util/HashMap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getRequiredConverters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public getWorkInfoPojos(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;
    .locals 63
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/sqlite/db/SupportSQLiteQuery;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-static {}, Lio/sentry/r1;->q()Lio/sentry/a0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v3, "db"

    .line 11
    .line 12
    const-string v4, "androidx.work.impl.model.RawWorkInfoDao"

    .line 13
    .line 14
    invoke-interface {v0, v3, v4}, Lio/sentry/a0;->v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    move-object v3, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v3, v2

    .line 21
    :goto_0
    iget-object v0, v1, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->assertNotSuspendingTransaction()V

    .line 24
    .line 25
    .line 26
    iget-object v0, v1, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    move-object/from16 v5, p1

    .line 30
    .line 31
    invoke-static {v0, v5, v4, v2}, Landroidx/room/util/DBUtil;->query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    :try_start_0
    const-string v0, "id"

    .line 36
    .line 37
    invoke-static {v5, v0}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const-string/jumbo v6, "state"

    .line 42
    .line 43
    .line 44
    invoke-static {v5, v6}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    const-string v7, "output"

    .line 49
    .line 50
    invoke-static {v5, v7}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    const-string v8, "initial_delay"

    .line 55
    .line 56
    invoke-static {v5, v8}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    const-string v9, "interval_duration"

    .line 61
    .line 62
    invoke-static {v5, v9}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    const-string v10, "flex_duration"

    .line 67
    .line 68
    invoke-static {v5, v10}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    const-string v11, "run_attempt_count"

    .line 73
    .line 74
    invoke-static {v5, v11}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    const-string v12, "backoff_policy"

    .line 79
    .line 80
    invoke-static {v5, v12}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    move-result v12

    .line 84
    const-string v13, "backoff_delay_duration"

    .line 85
    .line 86
    invoke-static {v5, v13}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v13

    .line 90
    const-string v14, "last_enqueue_time"

    .line 91
    .line 92
    invoke-static {v5, v14}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v14

    .line 96
    const-string v15, "period_count"

    .line 97
    .line 98
    invoke-static {v5, v15}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v15

    .line 102
    const-string v2, "generation"

    .line 103
    .line 104
    invoke-static {v5, v2}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    const-string v4, "next_schedule_time_override"

    .line 109
    .line 110
    invoke-static {v5, v4}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 114
    move-object/from16 v16, v3

    .line 115
    .line 116
    :try_start_1
    const-string/jumbo v3, "stop_reason"

    .line 117
    .line 118
    .line 119
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    move/from16 p1, v3

    .line 124
    .line 125
    const-string v3, "required_network_type"

    .line 126
    .line 127
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    move/from16 v17, v3

    .line 132
    .line 133
    const-string v3, "requires_charging"

    .line 134
    .line 135
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    move/from16 v18, v3

    .line 140
    .line 141
    const-string v3, "requires_device_idle"

    .line 142
    .line 143
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    move/from16 v19, v3

    .line 148
    .line 149
    const-string v3, "requires_battery_not_low"

    .line 150
    .line 151
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    move/from16 v20, v3

    .line 156
    .line 157
    const-string v3, "requires_storage_not_low"

    .line 158
    .line 159
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    move/from16 v21, v3

    .line 164
    .line 165
    const-string/jumbo v3, "trigger_content_update_delay"

    .line 166
    .line 167
    .line 168
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    move/from16 v22, v3

    .line 173
    .line 174
    const-string/jumbo v3, "trigger_max_content_delay"

    .line 175
    .line 176
    .line 177
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    move/from16 v23, v3

    .line 182
    .line 183
    const-string v3, "content_uri_triggers"

    .line 184
    .line 185
    invoke-static {v5, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    move/from16 v24, v3

    .line 190
    .line 191
    new-instance v3, Ljava/util/HashMap;

    .line 192
    .line 193
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 194
    .line 195
    .line 196
    move/from16 v25, v4

    .line 197
    .line 198
    new-instance v4, Ljava/util/HashMap;

    .line 199
    .line 200
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 201
    .line 202
    .line 203
    :goto_1
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 204
    .line 205
    .line 206
    move-result v26

    .line 207
    if-eqz v26, :cond_3

    .line 208
    .line 209
    move/from16 v26, v2

    .line 210
    .line 211
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v27

    .line 219
    check-cast v27, Ljava/util/ArrayList;

    .line 220
    .line 221
    if-nez v27, :cond_1

    .line 222
    .line 223
    move/from16 v27, v15

    .line 224
    .line 225
    new-instance v15, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3, v2, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    goto :goto_2

    .line 234
    :catchall_0
    move-exception v0

    .line 235
    move-object/from16 v2, v16

    .line 236
    .line 237
    goto/16 :goto_2d

    .line 238
    .line 239
    :catch_0
    move-exception v0

    .line 240
    move-object/from16 v2, v16

    .line 241
    .line 242
    goto/16 :goto_2b

    .line 243
    .line 244
    :cond_1
    move/from16 v27, v15

    .line 245
    .line 246
    :goto_2
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v15

    .line 254
    check-cast v15, Ljava/util/ArrayList;

    .line 255
    .line 256
    if-nez v15, :cond_2

    .line 257
    .line 258
    new-instance v15, Ljava/util/ArrayList;

    .line 259
    .line 260
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v4, v2, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    :cond_2
    move/from16 v2, v26

    .line 267
    .line 268
    move/from16 v15, v27

    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_3
    move/from16 v26, v2

    .line 272
    .line 273
    move/from16 v27, v15

    .line 274
    .line 275
    const/4 v2, -0x1

    .line 276
    invoke-interface {v5, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 277
    .line 278
    .line 279
    invoke-direct {v1, v3}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkTagAsjavaLangString(Ljava/util/HashMap;)V

    .line 280
    .line 281
    .line 282
    invoke-direct {v1, v4}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__fetchRelationshipWorkProgressAsandroidxWorkData(Ljava/util/HashMap;)V

    .line 283
    .line 284
    .line 285
    new-instance v15, Ljava/util/ArrayList;

    .line 286
    .line 287
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    invoke-direct {v15, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 292
    .line 293
    .line 294
    :goto_3
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    if-eqz v2, :cond_23

    .line 299
    .line 300
    const/4 v2, -0x1

    .line 301
    if-ne v0, v2, :cond_4

    .line 302
    .line 303
    :goto_4
    const/16 v30, 0x0

    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_4
    invoke-interface {v5, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 307
    .line 308
    .line 309
    move-result v28

    .line 310
    if-eqz v28, :cond_5

    .line 311
    .line 312
    goto :goto_4

    .line 313
    :cond_5
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v28

    .line 317
    move-object/from16 v30, v28

    .line 318
    .line 319
    :goto_5
    if-ne v6, v2, :cond_6

    .line 320
    .line 321
    const/16 v31, 0x0

    .line 322
    .line 323
    goto :goto_6

    .line 324
    :cond_6
    invoke-interface {v5, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 325
    .line 326
    .line 327
    move-result v28

    .line 328
    invoke-static/range {v28 .. v28}, Landroidx/work/impl/model/WorkTypeConverters;->intToState(I)Landroidx/work/WorkInfo$State;

    .line 329
    .line 330
    .line 331
    move-result-object v28

    .line 332
    move-object/from16 v31, v28

    .line 333
    .line 334
    :goto_6
    if-ne v7, v2, :cond_7

    .line 335
    .line 336
    const/16 v32, 0x0

    .line 337
    .line 338
    goto :goto_8

    .line 339
    :cond_7
    invoke-interface {v5, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 340
    .line 341
    .line 342
    move-result v2

    .line 343
    if-eqz v2, :cond_8

    .line 344
    .line 345
    const/4 v2, 0x0

    .line 346
    goto :goto_7

    .line 347
    :cond_8
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getBlob(I)[B

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    :goto_7
    invoke-static {v2}, Landroidx/work/Data;->fromByteArray([B)Landroidx/work/Data;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    move-object/from16 v32, v2

    .line 356
    .line 357
    :goto_8
    const-wide/16 v33, 0x0

    .line 358
    .line 359
    const/4 v2, -0x1

    .line 360
    if-ne v8, v2, :cond_9

    .line 361
    .line 362
    move-wide/from16 v35, v33

    .line 363
    .line 364
    goto :goto_9

    .line 365
    :cond_9
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 366
    .line 367
    .line 368
    move-result-wide v28

    .line 369
    move-wide/from16 v35, v28

    .line 370
    .line 371
    :goto_9
    if-ne v9, v2, :cond_a

    .line 372
    .line 373
    move-wide/from16 v37, v33

    .line 374
    .line 375
    goto :goto_a

    .line 376
    :cond_a
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 377
    .line 378
    .line 379
    move-result-wide v28

    .line 380
    move-wide/from16 v37, v28

    .line 381
    .line 382
    :goto_a
    if-ne v10, v2, :cond_b

    .line 383
    .line 384
    move-wide/from16 v39, v33

    .line 385
    .line 386
    goto :goto_b

    .line 387
    :cond_b
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 388
    .line 389
    .line 390
    move-result-wide v28

    .line 391
    move-wide/from16 v39, v28

    .line 392
    .line 393
    :goto_b
    const/16 v28, 0x0

    .line 394
    .line 395
    if-ne v11, v2, :cond_c

    .line 396
    .line 397
    move/from16 v41, v28

    .line 398
    .line 399
    goto :goto_c

    .line 400
    :cond_c
    invoke-interface {v5, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 401
    .line 402
    .line 403
    move-result v29

    .line 404
    move/from16 v41, v29

    .line 405
    .line 406
    :goto_c
    if-ne v12, v2, :cond_d

    .line 407
    .line 408
    const/16 v42, 0x0

    .line 409
    .line 410
    goto :goto_d

    .line 411
    :cond_d
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 412
    .line 413
    .line 414
    move-result v29

    .line 415
    invoke-static/range {v29 .. v29}, Landroidx/work/impl/model/WorkTypeConverters;->intToBackoffPolicy(I)Landroidx/work/BackoffPolicy;

    .line 416
    .line 417
    .line 418
    move-result-object v29

    .line 419
    move-object/from16 v42, v29

    .line 420
    .line 421
    :goto_d
    if-ne v13, v2, :cond_e

    .line 422
    .line 423
    move-wide/from16 v43, v33

    .line 424
    .line 425
    goto :goto_e

    .line 426
    :cond_e
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 427
    .line 428
    .line 429
    move-result-wide v43

    .line 430
    :goto_e
    if-ne v14, v2, :cond_f

    .line 431
    .line 432
    move/from16 v1, v27

    .line 433
    .line 434
    move-wide/from16 v45, v33

    .line 435
    .line 436
    goto :goto_f

    .line 437
    :cond_f
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 438
    .line 439
    .line 440
    move-result-wide v45

    .line 441
    move/from16 v1, v27

    .line 442
    .line 443
    :goto_f
    if-ne v1, v2, :cond_10

    .line 444
    .line 445
    move/from16 v27, v28

    .line 446
    .line 447
    :goto_10
    move/from16 v62, v26

    .line 448
    .line 449
    move/from16 v26, v1

    .line 450
    .line 451
    move/from16 v1, v62

    .line 452
    .line 453
    goto :goto_11

    .line 454
    :cond_10
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 455
    .line 456
    .line 457
    move-result v27

    .line 458
    goto :goto_10

    .line 459
    :goto_11
    if-ne v1, v2, :cond_11

    .line 460
    .line 461
    move/from16 v47, v28

    .line 462
    .line 463
    :goto_12
    move/from16 v62, v25

    .line 464
    .line 465
    move/from16 v25, v1

    .line 466
    .line 467
    move/from16 v1, v62

    .line 468
    .line 469
    goto :goto_13

    .line 470
    :cond_11
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 471
    .line 472
    .line 473
    move-result v29

    .line 474
    move/from16 v47, v29

    .line 475
    .line 476
    goto :goto_12

    .line 477
    :goto_13
    if-ne v1, v2, :cond_12

    .line 478
    .line 479
    move-wide/from16 v48, v33

    .line 480
    .line 481
    :goto_14
    move/from16 v62, v1

    .line 482
    .line 483
    move/from16 v1, p1

    .line 484
    .line 485
    move/from16 p1, v62

    .line 486
    .line 487
    goto :goto_15

    .line 488
    :cond_12
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 489
    .line 490
    .line 491
    move-result-wide v48

    .line 492
    goto :goto_14

    .line 493
    :goto_15
    if-ne v1, v2, :cond_13

    .line 494
    .line 495
    move/from16 v50, v28

    .line 496
    .line 497
    :goto_16
    move/from16 v62, v17

    .line 498
    .line 499
    move/from16 v17, v1

    .line 500
    .line 501
    move/from16 v1, v62

    .line 502
    .line 503
    goto :goto_17

    .line 504
    :cond_13
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 505
    .line 506
    .line 507
    move-result v29

    .line 508
    move/from16 v50, v29

    .line 509
    .line 510
    goto :goto_16

    .line 511
    :goto_17
    if-ne v1, v2, :cond_14

    .line 512
    .line 513
    const/16 v52, 0x0

    .line 514
    .line 515
    :goto_18
    move/from16 v62, v18

    .line 516
    .line 517
    move/from16 v18, v1

    .line 518
    .line 519
    move/from16 v1, v62

    .line 520
    .line 521
    goto :goto_19

    .line 522
    :cond_14
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 523
    .line 524
    .line 525
    move-result v29

    .line 526
    invoke-static/range {v29 .. v29}, Landroidx/work/impl/model/WorkTypeConverters;->intToNetworkType(I)Landroidx/work/NetworkType;

    .line 527
    .line 528
    .line 529
    move-result-object v29

    .line 530
    move-object/from16 v52, v29

    .line 531
    .line 532
    goto :goto_18

    .line 533
    :goto_19
    if-ne v1, v2, :cond_15

    .line 534
    .line 535
    move/from16 v53, v28

    .line 536
    .line 537
    :goto_1a
    move/from16 v62, v19

    .line 538
    .line 539
    move/from16 v19, v1

    .line 540
    .line 541
    move/from16 v1, v62

    .line 542
    .line 543
    goto :goto_1c

    .line 544
    :cond_15
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 545
    .line 546
    .line 547
    move-result v29

    .line 548
    if-eqz v29, :cond_16

    .line 549
    .line 550
    const/16 v29, 0x1

    .line 551
    .line 552
    goto :goto_1b

    .line 553
    :cond_16
    move/from16 v29, v28

    .line 554
    .line 555
    :goto_1b
    move/from16 v53, v29

    .line 556
    .line 557
    goto :goto_1a

    .line 558
    :goto_1c
    if-ne v1, v2, :cond_17

    .line 559
    .line 560
    move/from16 v54, v28

    .line 561
    .line 562
    :goto_1d
    move/from16 v62, v20

    .line 563
    .line 564
    move/from16 v20, v1

    .line 565
    .line 566
    move/from16 v1, v62

    .line 567
    .line 568
    goto :goto_1f

    .line 569
    :cond_17
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 570
    .line 571
    .line 572
    move-result v29

    .line 573
    if-eqz v29, :cond_18

    .line 574
    .line 575
    const/16 v29, 0x1

    .line 576
    .line 577
    goto :goto_1e

    .line 578
    :cond_18
    move/from16 v29, v28

    .line 579
    .line 580
    :goto_1e
    move/from16 v54, v29

    .line 581
    .line 582
    goto :goto_1d

    .line 583
    :goto_1f
    if-ne v1, v2, :cond_19

    .line 584
    .line 585
    move/from16 v55, v28

    .line 586
    .line 587
    :goto_20
    move/from16 v62, v21

    .line 588
    .line 589
    move/from16 v21, v1

    .line 590
    .line 591
    move/from16 v1, v62

    .line 592
    .line 593
    goto :goto_22

    .line 594
    :cond_19
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 595
    .line 596
    .line 597
    move-result v29

    .line 598
    if-eqz v29, :cond_1a

    .line 599
    .line 600
    const/16 v29, 0x1

    .line 601
    .line 602
    goto :goto_21

    .line 603
    :cond_1a
    move/from16 v29, v28

    .line 604
    .line 605
    :goto_21
    move/from16 v55, v29

    .line 606
    .line 607
    goto :goto_20

    .line 608
    :goto_22
    if-ne v1, v2, :cond_1c

    .line 609
    .line 610
    :cond_1b
    :goto_23
    move/from16 v56, v28

    .line 611
    .line 612
    move/from16 v62, v22

    .line 613
    .line 614
    move/from16 v22, v1

    .line 615
    .line 616
    move/from16 v1, v62

    .line 617
    .line 618
    goto :goto_24

    .line 619
    :cond_1c
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 620
    .line 621
    .line 622
    move-result v29

    .line 623
    if-eqz v29, :cond_1b

    .line 624
    .line 625
    const/16 v28, 0x1

    .line 626
    .line 627
    goto :goto_23

    .line 628
    :goto_24
    if-ne v1, v2, :cond_1d

    .line 629
    .line 630
    move-wide/from16 v57, v33

    .line 631
    .line 632
    :goto_25
    move/from16 v62, v23

    .line 633
    .line 634
    move/from16 v23, v1

    .line 635
    .line 636
    move/from16 v1, v62

    .line 637
    .line 638
    goto :goto_26

    .line 639
    :cond_1d
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 640
    .line 641
    .line 642
    move-result-wide v28

    .line 643
    move-wide/from16 v57, v28

    .line 644
    .line 645
    goto :goto_25

    .line 646
    :goto_26
    if-ne v1, v2, :cond_1e

    .line 647
    .line 648
    :goto_27
    move-wide/from16 v59, v33

    .line 649
    .line 650
    move/from16 v62, v24

    .line 651
    .line 652
    move/from16 v24, v1

    .line 653
    .line 654
    move/from16 v1, v62

    .line 655
    .line 656
    goto :goto_28

    .line 657
    :cond_1e
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 658
    .line 659
    .line 660
    move-result-wide v33

    .line 661
    goto :goto_27

    .line 662
    :goto_28
    if-ne v1, v2, :cond_1f

    .line 663
    .line 664
    const/16 v61, 0x0

    .line 665
    .line 666
    goto :goto_2a

    .line 667
    :cond_1f
    invoke-interface {v5, v1}, Landroid/database/Cursor;->isNull(I)Z

    .line 668
    .line 669
    .line 670
    move-result v28

    .line 671
    if-eqz v28, :cond_20

    .line 672
    .line 673
    const/16 v28, 0x0

    .line 674
    .line 675
    goto :goto_29

    .line 676
    :cond_20
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 677
    .line 678
    .line 679
    move-result-object v28

    .line 680
    :goto_29
    invoke-static/range {v28 .. v28}, Landroidx/work/impl/model/WorkTypeConverters;->byteArrayToSetOfTriggers([B)Ljava/util/Set;

    .line 681
    .line 682
    .line 683
    move-result-object v28

    .line 684
    move-object/from16 v61, v28

    .line 685
    .line 686
    :goto_2a
    new-instance v28, Landroidx/work/Constraints;

    .line 687
    .line 688
    move-object/from16 v51, v28

    .line 689
    .line 690
    invoke-direct/range {v51 .. v61}, Landroidx/work/Constraints;-><init>(Landroidx/work/NetworkType;ZZZZJJLjava/util/Set;)V

    .line 691
    .line 692
    .line 693
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v2

    .line 701
    check-cast v2, Ljava/util/ArrayList;

    .line 702
    .line 703
    if-nez v2, :cond_21

    .line 704
    .line 705
    new-instance v2, Ljava/util/ArrayList;

    .line 706
    .line 707
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 708
    .line 709
    .line 710
    :cond_21
    move-object/from16 v51, v2

    .line 711
    .line 712
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v2

    .line 716
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v2

    .line 720
    check-cast v2, Ljava/util/ArrayList;

    .line 721
    .line 722
    if-nez v2, :cond_22

    .line 723
    .line 724
    new-instance v2, Ljava/util/ArrayList;

    .line 725
    .line 726
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 727
    .line 728
    .line 729
    :cond_22
    move-object/from16 v52, v2

    .line 730
    .line 731
    new-instance v2, Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;

    .line 732
    .line 733
    move-object/from16 v29, v2

    .line 734
    .line 735
    move-wide/from16 v33, v35

    .line 736
    .line 737
    move-wide/from16 v35, v37

    .line 738
    .line 739
    move-wide/from16 v37, v39

    .line 740
    .line 741
    move-object/from16 v39, v28

    .line 742
    .line 743
    move/from16 v40, v41

    .line 744
    .line 745
    move-object/from16 v41, v42

    .line 746
    .line 747
    move-wide/from16 v42, v43

    .line 748
    .line 749
    move-wide/from16 v44, v45

    .line 750
    .line 751
    move/from16 v46, v27

    .line 752
    .line 753
    invoke-direct/range {v29 .. v52}, Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;-><init>(Ljava/lang/String;Landroidx/work/WorkInfo$State;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 754
    .line 755
    .line 756
    invoke-interface {v15, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 757
    .line 758
    .line 759
    move/from16 v27, v26

    .line 760
    .line 761
    move/from16 v26, v25

    .line 762
    .line 763
    move/from16 v25, p1

    .line 764
    .line 765
    move/from16 p1, v17

    .line 766
    .line 767
    move/from16 v17, v18

    .line 768
    .line 769
    move/from16 v18, v19

    .line 770
    .line 771
    move/from16 v19, v20

    .line 772
    .line 773
    move/from16 v20, v21

    .line 774
    .line 775
    move/from16 v21, v22

    .line 776
    .line 777
    move/from16 v22, v23

    .line 778
    .line 779
    move/from16 v23, v24

    .line 780
    .line 781
    move/from16 v24, v1

    .line 782
    .line 783
    move-object/from16 v1, p0

    .line 784
    .line 785
    goto/16 :goto_3

    .line 786
    .line 787
    :cond_23
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 788
    .line 789
    .line 790
    if-eqz v16, :cond_24

    .line 791
    .line 792
    sget-object v0, Lio/sentry/P2;->OK:Lio/sentry/P2;

    .line 793
    .line 794
    move-object/from16 v2, v16

    .line 795
    .line 796
    invoke-interface {v2, v0}, Lio/sentry/a0;->h(Lio/sentry/P2;)V

    .line 797
    .line 798
    .line 799
    :cond_24
    return-object v15

    .line 800
    :catchall_1
    move-exception v0

    .line 801
    move-object v2, v3

    .line 802
    goto :goto_2d

    .line 803
    :catch_1
    move-exception v0

    .line 804
    move-object v2, v3

    .line 805
    :goto_2b
    if-eqz v2, :cond_25

    .line 806
    .line 807
    :try_start_2
    sget-object v1, Lio/sentry/P2;->INTERNAL_ERROR:Lio/sentry/P2;

    .line 808
    .line 809
    invoke-interface {v2, v1}, Lio/sentry/a0;->a(Lio/sentry/P2;)V

    .line 810
    .line 811
    .line 812
    invoke-interface {v2, v0}, Lio/sentry/a0;->g(Ljava/lang/Throwable;)V

    .line 813
    .line 814
    .line 815
    goto :goto_2c

    .line 816
    :catchall_2
    move-exception v0

    .line 817
    goto :goto_2d

    .line 818
    :cond_25
    :goto_2c
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 819
    :goto_2d
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 820
    .line 821
    .line 822
    if-eqz v2, :cond_26

    .line 823
    .line 824
    invoke-interface {v2}, Lio/sentry/a0;->j()V

    .line 825
    .line 826
    .line 827
    :cond_26
    throw v0
.end method

.method public getWorkInfoPojosFlow(Landroidx/sqlite/db/SupportSQLiteQuery;)La8/e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/sqlite/db/SupportSQLiteQuery;",
            ")",
            "La8/e<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 2
    .line 3
    const-string v1, "WorkProgress"

    .line 4
    .line 5
    const-string v2, "WorkSpec"

    .line 6
    .line 7
    const-string v3, "WorkTag"

    .line 8
    .line 9
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Landroidx/work/impl/model/RawWorkInfoDao_Impl$2;

    .line 14
    .line 15
    invoke-direct {v2, p0, p1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl$2;-><init>(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Landroidx/sqlite/db/SupportSQLiteQuery;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-static {v0, p1, v1, v2}, Landroidx/room/CoroutinesRoom;->createFlow(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)La8/e;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public getWorkInfoPojosLiveData(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroidx/lifecycle/LiveData;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/sqlite/db/SupportSQLiteQuery;",
            ")",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->__db:Landroidx/room/RoomDatabase;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/room/RoomDatabase;->getInvalidationTracker()Landroidx/room/InvalidationTracker;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "WorkProgress"

    .line 8
    .line 9
    const-string v2, "WorkSpec"

    .line 10
    .line 11
    const-string v3, "WorkTag"

    .line 12
    .line 13
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;

    .line 18
    .line 19
    invoke-direct {v2, p0, p1}, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;-><init>(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Landroidx/sqlite/db/SupportSQLiteQuery;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {v0, v1, p1, v2}, Landroidx/room/InvalidationTracker;->createLiveData([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
