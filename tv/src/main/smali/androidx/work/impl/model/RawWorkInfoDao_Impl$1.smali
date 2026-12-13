.class Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;
.super Ljava/lang/Object;
.source "RawWorkInfoDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/model/RawWorkInfoDao_Impl;->getWorkInfoPojosLiveData(Landroidx/sqlite/db/SupportSQLiteQuery;)Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Landroidx/work/impl/model/RawWorkInfoDao_Impl;

.field final synthetic val$_internalQuery:Landroidx/sqlite/db/SupportSQLiteQuery;


# direct methods
.method public constructor <init>(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Landroidx/sqlite/db/SupportSQLiteQuery;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;->this$0:Landroidx/work/impl/model/RawWorkInfoDao_Impl;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;->val$_internalQuery:Landroidx/sqlite/db/SupportSQLiteQuery;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 64
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    .line 2
    invoke-static {}, Lio/sentry/r1;->q()Lio/sentry/a0;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const-string v3, "db"

    const-string v4, "androidx.work.impl.model.RawWorkInfoDao"

    invoke-interface {v0, v3, v4}, Lio/sentry/a0;->v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0;

    move-result-object v0

    move-object v3, v0

    goto :goto_0

    :cond_0
    move-object v3, v2

    .line 3
    :goto_0
    iget-object v0, v1, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;->this$0:Landroidx/work/impl/model/RawWorkInfoDao_Impl;

    invoke-static {v0}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->access$000(Landroidx/work/impl/model/RawWorkInfoDao_Impl;)Landroidx/room/RoomDatabase;

    move-result-object v0

    iget-object v4, v1, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;->val$_internalQuery:Landroidx/sqlite/db/SupportSQLiteQuery;

    const/4 v5, 0x1

    invoke-static {v0, v4, v5, v2}, Landroidx/room/util/DBUtil;->query(Landroidx/room/RoomDatabase;Landroidx/sqlite/db/SupportSQLiteQuery;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v4

    :try_start_0
    const-string v0, "id"

    invoke-static {v4, v0}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    .line 4
    const-string/jumbo v6, "state"

    invoke-static {v4, v6}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    .line 5
    const-string v7, "output"

    invoke-static {v4, v7}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 6
    const-string v8, "initial_delay"

    invoke-static {v4, v8}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 7
    const-string v9, "interval_duration"

    invoke-static {v4, v9}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    .line 8
    const-string v10, "flex_duration"

    invoke-static {v4, v10}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    .line 9
    const-string v11, "run_attempt_count"

    invoke-static {v4, v11}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    .line 10
    const-string v12, "backoff_policy"

    invoke-static {v4, v12}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    .line 11
    const-string v13, "backoff_delay_duration"

    invoke-static {v4, v13}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    .line 12
    const-string v14, "last_enqueue_time"

    invoke-static {v4, v14}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    .line 13
    const-string v15, "period_count"

    invoke-static {v4, v15}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    .line 14
    const-string v2, "generation"

    invoke-static {v4, v2}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2

    .line 15
    const-string v5, "next_schedule_time_override"

    invoke-static {v4, v5}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object/from16 v16, v3

    .line 16
    :try_start_1
    const-string/jumbo v3, "stop_reason"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v17, v3

    .line 17
    const-string v3, "required_network_type"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v18, v3

    .line 18
    const-string v3, "requires_charging"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v19, v3

    .line 19
    const-string v3, "requires_device_idle"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v20, v3

    .line 20
    const-string v3, "requires_battery_not_low"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v21, v3

    .line 21
    const-string v3, "requires_storage_not_low"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v22, v3

    .line 22
    const-string/jumbo v3, "trigger_content_update_delay"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v23, v3

    .line 23
    const-string/jumbo v3, "trigger_max_content_delay"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v24, v3

    .line 24
    const-string v3, "content_uri_triggers"

    invoke-static {v4, v3}, Landroidx/room/util/CursorUtil;->getColumnIndex(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move/from16 v25, v3

    .line 25
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    move/from16 v26, v5

    .line 26
    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 27
    :goto_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    move-result v27

    if-eqz v27, :cond_3

    move/from16 v27, v2

    .line 28
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 29
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v28

    check-cast v28, Ljava/util/ArrayList;

    if-nez v28, :cond_1

    move/from16 v28, v15

    .line 30
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 31
    invoke-virtual {v3, v2, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object/from16 v2, v16

    goto/16 :goto_2d

    :catch_0
    move-exception v0

    move-object/from16 v2, v16

    goto/16 :goto_2b

    :cond_1
    move/from16 v28, v15

    .line 32
    :goto_2
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 33
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/util/ArrayList;

    if-nez v15, :cond_2

    .line 34
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 35
    invoke-virtual {v5, v2, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    move/from16 v2, v27

    move/from16 v15, v28

    goto :goto_1

    :cond_3
    move/from16 v27, v2

    move/from16 v28, v15

    const/4 v2, -0x1

    .line 36
    invoke-interface {v4, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 37
    iget-object v15, v1, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;->this$0:Landroidx/work/impl/model/RawWorkInfoDao_Impl;

    invoke-static {v15, v3}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->access$100(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Ljava/util/HashMap;)V

    .line 38
    iget-object v15, v1, Landroidx/work/impl/model/RawWorkInfoDao_Impl$1;->this$0:Landroidx/work/impl/model/RawWorkInfoDao_Impl;

    invoke-static {v15, v5}, Landroidx/work/impl/model/RawWorkInfoDao_Impl;->access$200(Landroidx/work/impl/model/RawWorkInfoDao_Impl;Ljava/util/HashMap;)V

    .line 39
    new-instance v15, Ljava/util/ArrayList;

    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    move-result v2

    invoke-direct {v15, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 40
    :goto_3
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    move-result v2

    if-eqz v2, :cond_23

    const/4 v2, -0x1

    if-ne v0, v2, :cond_4

    :goto_4
    const/16 v31, 0x0

    goto :goto_5

    .line 41
    :cond_4
    invoke-interface {v4, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v29

    if-eqz v29, :cond_5

    goto :goto_4

    .line 42
    :cond_5
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    move-object/from16 v31, v29

    :goto_5
    if-ne v6, v2, :cond_6

    const/16 v32, 0x0

    goto :goto_6

    .line 43
    :cond_6
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    .line 44
    invoke-static/range {v29 .. v29}, Landroidx/work/impl/model/WorkTypeConverters;->intToState(I)Landroidx/work/WorkInfo$State;

    move-result-object v29

    move-object/from16 v32, v29

    :goto_6
    if-ne v7, v2, :cond_7

    const/16 v33, 0x0

    goto :goto_8

    .line 45
    :cond_7
    invoke-interface {v4, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v2

    if-eqz v2, :cond_8

    const/4 v2, 0x0

    goto :goto_7

    .line 46
    :cond_8
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v2

    .line 47
    :goto_7
    invoke-static {v2}, Landroidx/work/Data;->fromByteArray([B)Landroidx/work/Data;

    move-result-object v2

    move-object/from16 v33, v2

    :goto_8
    const-wide/16 v34, 0x0

    const/4 v2, -0x1

    if-ne v8, v2, :cond_9

    move-wide/from16 v36, v34

    goto :goto_9

    .line 48
    :cond_9
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v29

    move-wide/from16 v36, v29

    :goto_9
    if-ne v9, v2, :cond_a

    move-wide/from16 v38, v34

    goto :goto_a

    .line 49
    :cond_a
    invoke-interface {v4, v9}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v29

    move-wide/from16 v38, v29

    :goto_a
    if-ne v10, v2, :cond_b

    move-wide/from16 v40, v34

    goto :goto_b

    .line 50
    :cond_b
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v29

    move-wide/from16 v40, v29

    :goto_b
    const/16 v29, 0x0

    if-ne v11, v2, :cond_c

    move/from16 v42, v29

    goto :goto_c

    .line 51
    :cond_c
    invoke-interface {v4, v11}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    move/from16 v42, v30

    :goto_c
    if-ne v12, v2, :cond_d

    const/16 v43, 0x0

    goto :goto_d

    .line 52
    :cond_d
    invoke-interface {v4, v12}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    .line 53
    invoke-static/range {v30 .. v30}, Landroidx/work/impl/model/WorkTypeConverters;->intToBackoffPolicy(I)Landroidx/work/BackoffPolicy;

    move-result-object v30

    move-object/from16 v43, v30

    :goto_d
    if-ne v13, v2, :cond_e

    move-wide/from16 v44, v34

    goto :goto_e

    .line 54
    :cond_e
    invoke-interface {v4, v13}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v44

    :goto_e
    if-ne v14, v2, :cond_f

    move/from16 v1, v28

    move-wide/from16 v46, v34

    goto :goto_f

    .line 55
    :cond_f
    invoke-interface {v4, v14}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v46

    move/from16 v1, v28

    :goto_f
    if-ne v1, v2, :cond_10

    move/from16 v28, v29

    :goto_10
    move/from16 v63, v27

    move/from16 v27, v1

    move/from16 v1, v63

    goto :goto_11

    .line 56
    :cond_10
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    goto :goto_10

    :goto_11
    if-ne v1, v2, :cond_11

    move/from16 v48, v29

    :goto_12
    move/from16 v63, v26

    move/from16 v26, v1

    move/from16 v1, v63

    goto :goto_13

    .line 57
    :cond_11
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    move/from16 v48, v30

    goto :goto_12

    :goto_13
    if-ne v1, v2, :cond_12

    move-wide/from16 v49, v34

    :goto_14
    move/from16 v63, v17

    move/from16 v17, v1

    move/from16 v1, v63

    goto :goto_15

    .line 58
    :cond_12
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v49

    goto :goto_14

    :goto_15
    if-ne v1, v2, :cond_13

    move/from16 v51, v29

    :goto_16
    move/from16 v63, v18

    move/from16 v18, v1

    move/from16 v1, v63

    goto :goto_17

    .line 59
    :cond_13
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    move/from16 v51, v30

    goto :goto_16

    :goto_17
    if-ne v1, v2, :cond_14

    const/16 v53, 0x0

    :goto_18
    move/from16 v63, v19

    move/from16 v19, v1

    move/from16 v1, v63

    goto :goto_19

    .line 60
    :cond_14
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    .line 61
    invoke-static/range {v30 .. v30}, Landroidx/work/impl/model/WorkTypeConverters;->intToNetworkType(I)Landroidx/work/NetworkType;

    move-result-object v30

    move-object/from16 v53, v30

    goto :goto_18

    :goto_19
    if-ne v1, v2, :cond_15

    move/from16 v54, v29

    :goto_1a
    move/from16 v63, v20

    move/from16 v20, v1

    move/from16 v1, v63

    goto :goto_1c

    .line 62
    :cond_15
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_16

    const/16 v30, 0x1

    goto :goto_1b

    :cond_16
    move/from16 v30, v29

    :goto_1b
    move/from16 v54, v30

    goto :goto_1a

    :goto_1c
    if-ne v1, v2, :cond_17

    move/from16 v55, v29

    :goto_1d
    move/from16 v63, v21

    move/from16 v21, v1

    move/from16 v1, v63

    goto :goto_1f

    .line 63
    :cond_17
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_18

    const/16 v30, 0x1

    goto :goto_1e

    :cond_18
    move/from16 v30, v29

    :goto_1e
    move/from16 v55, v30

    goto :goto_1d

    :goto_1f
    if-ne v1, v2, :cond_19

    move/from16 v56, v29

    :goto_20
    move/from16 v63, v22

    move/from16 v22, v1

    move/from16 v1, v63

    goto :goto_22

    .line 64
    :cond_19
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_1a

    const/16 v30, 0x1

    goto :goto_21

    :cond_1a
    move/from16 v30, v29

    :goto_21
    move/from16 v56, v30

    goto :goto_20

    :goto_22
    if-ne v1, v2, :cond_1c

    :cond_1b
    :goto_23
    move/from16 v57, v29

    move/from16 v63, v23

    move/from16 v23, v1

    move/from16 v1, v63

    goto :goto_24

    .line 65
    :cond_1c
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_1b

    const/16 v29, 0x1

    goto :goto_23

    :goto_24
    if-ne v1, v2, :cond_1d

    move-wide/from16 v58, v34

    :goto_25
    move/from16 v63, v24

    move/from16 v24, v1

    move/from16 v1, v63

    goto :goto_26

    .line 66
    :cond_1d
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v29

    move-wide/from16 v58, v29

    goto :goto_25

    :goto_26
    if-ne v1, v2, :cond_1e

    :goto_27
    move-wide/from16 v60, v34

    move/from16 v63, v25

    move/from16 v25, v1

    move/from16 v1, v63

    goto :goto_28

    .line 67
    :cond_1e
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v34

    goto :goto_27

    :goto_28
    if-ne v1, v2, :cond_1f

    const/16 v62, 0x0

    goto :goto_2a

    .line 68
    :cond_1f
    invoke-interface {v4, v1}, Landroid/database/Cursor;->isNull(I)Z

    move-result v29

    if-eqz v29, :cond_20

    const/16 v29, 0x0

    goto :goto_29

    .line 69
    :cond_20
    invoke-interface {v4, v1}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v29

    .line 70
    :goto_29
    invoke-static/range {v29 .. v29}, Landroidx/work/impl/model/WorkTypeConverters;->byteArrayToSetOfTriggers([B)Ljava/util/Set;

    move-result-object v29

    move-object/from16 v62, v29

    .line 71
    :goto_2a
    new-instance v29, Landroidx/work/Constraints;

    move-object/from16 v52, v29

    invoke-direct/range {v52 .. v62}, Landroidx/work/Constraints;-><init>(Landroidx/work/NetworkType;ZZZZJJLjava/util/Set;)V

    .line 72
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 73
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/ArrayList;

    if-nez v2, :cond_21

    .line 74
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    :cond_21
    move-object/from16 v52, v2

    .line 75
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 76
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/ArrayList;

    if-nez v2, :cond_22

    .line 77
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    :cond_22
    move-object/from16 v53, v2

    .line 78
    new-instance v2, Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;

    move-object/from16 v30, v2

    move-wide/from16 v34, v36

    move-wide/from16 v36, v38

    move-wide/from16 v38, v40

    move-object/from16 v40, v29

    move/from16 v41, v42

    move-object/from16 v42, v43

    move-wide/from16 v43, v44

    move-wide/from16 v45, v46

    move/from16 v47, v28

    invoke-direct/range {v30 .. v53}, Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;-><init>(Ljava/lang/String;Landroidx/work/WorkInfo$State;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 79
    invoke-interface {v15, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move/from16 v28, v27

    move/from16 v27, v26

    move/from16 v26, v17

    move/from16 v17, v18

    move/from16 v18, v19

    move/from16 v19, v20

    move/from16 v20, v21

    move/from16 v21, v22

    move/from16 v22, v23

    move/from16 v23, v24

    move/from16 v24, v25

    move/from16 v25, v1

    move-object/from16 v1, p0

    goto/16 :goto_3

    .line 80
    :cond_23
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_24

    sget-object v0, Lio/sentry/P2;->OK:Lio/sentry/P2;

    move-object/from16 v2, v16

    invoke-interface {v2, v0}, Lio/sentry/a0;->h(Lio/sentry/P2;)V

    :cond_24
    return-object v15

    :catchall_1
    move-exception v0

    move-object v2, v3

    goto :goto_2d

    :catch_1
    move-exception v0

    move-object v2, v3

    :goto_2b
    if-eqz v2, :cond_25

    :try_start_2
    sget-object v1, Lio/sentry/P2;->INTERNAL_ERROR:Lio/sentry/P2;

    invoke-interface {v2, v1}, Lio/sentry/a0;->a(Lio/sentry/P2;)V

    invoke-interface {v2, v0}, Lio/sentry/a0;->g(Ljava/lang/Throwable;)V

    goto :goto_2c

    :catchall_2
    move-exception v0

    goto :goto_2d

    :cond_25
    :goto_2c
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :goto_2d
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    if-eqz v2, :cond_26

    invoke-interface {v2}, Lio/sentry/a0;->j()V

    .line 81
    :cond_26
    throw v0
.end method
