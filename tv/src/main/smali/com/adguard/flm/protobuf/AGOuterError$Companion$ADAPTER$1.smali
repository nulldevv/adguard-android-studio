.class public final Lcom/adguard/flm/protobuf/AGOuterError$Companion$ADAPTER$1;
.super Lcom/squareup/wire/q;
.source "AGOuterError.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/AGOuterError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/squareup/wire/q<",
        "Lcom/adguard/flm/protobuf/AGOuterError;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "com/adguard/flm/protobuf/AGOuterError$Companion$ADAPTER$1",
        "Lcom/squareup/wire/q;",
        "Lcom/adguard/flm/protobuf/AGOuterError;",
        "value",
        "",
        "encodedSize",
        "(Lcom/adguard/flm/protobuf/AGOuterError;)I",
        "Lcom/squareup/wire/u;",
        "writer",
        "Lm6/E;",
        "encode",
        "(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/AGOuterError;)V",
        "Lcom/squareup/wire/w;",
        "(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/AGOuterError;)V",
        "Lcom/squareup/wire/t;",
        "reader",
        "decode",
        "(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/AGOuterError;",
        "redact",
        "(Lcom/adguard/flm/protobuf/AGOuterError;)Lcom/adguard/flm/protobuf/AGOuterError;",
        "flm_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Lkotlin/reflect/KClass<",
            "Lcom/adguard/flm/protobuf/AGOuterError;",
            ">;",
            "Lcom/squareup/wire/y;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const-string v6, "outer_error.proto"

    .line 3
    .line 4
    const-string/jumbo v3, "type.googleapis.com/filter_list_manager.AGOuterError"

    .line 5
    .line 6
    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v4, p3

    .line 11
    invoke-direct/range {v0 .. v6}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/AGOuterError;
    .locals 47

    move-object/from16 v0, p1

    const-string v1, "reader"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/wire/t;->e()J

    move-result-wide v1

    const-string v3, ""

    const/4 v4, 0x0

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object/from16 v16, v14

    move-object/from16 v17, v16

    move-object/from16 v18, v17

    move-object/from16 v19, v18

    move-object/from16 v20, v19

    move-object/from16 v21, v20

    move-object/from16 v22, v21

    move-object/from16 v23, v22

    .line 3
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/wire/t;->j()I

    move-result v15

    move-object/from16 v24, v14

    const/4 v14, -0x1

    if-eq v15, v14, :cond_0

    packed-switch v15, :pswitch_data_0

    .line 4
    invoke-virtual {v0, v15}, Lcom/squareup/wire/t;->p(I)V

    :goto_1
    move-object/from16 v14, v24

    goto :goto_0

    .line 5
    :pswitch_0
    sget-object v14, Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v22, v14

    goto :goto_1

    .line 6
    :pswitch_1
    sget-object v14, Lcom/adguard/flm/protobuf/Other;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v21, v14

    goto :goto_1

    .line 7
    :pswitch_2
    sget-object v14, Lcom/adguard/flm/protobuf/InvalidConfiguration;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v20, v14

    goto :goto_1

    .line 8
    :pswitch_3
    sget-object v14, Lcom/adguard/flm/protobuf/Mutex;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v19, v14

    goto :goto_1

    .line 9
    :pswitch_4
    sget-object v14, Lcom/adguard/flm/protobuf/FieldIsEmpty;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v18, v14

    goto :goto_1

    .line 10
    :pswitch_5
    sget-object v14, Lcom/adguard/flm/protobuf/FilterParserError;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v17, v14

    goto :goto_1

    .line 11
    :pswitch_6
    sget-object v14, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v16, v14

    goto :goto_1

    .line 12
    :pswitch_7
    sget-object v14, Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v23, v14

    goto :goto_1

    .line 13
    :pswitch_8
    sget-object v14, Lcom/adguard/flm/protobuf/HttpStrict200Response;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v14

    goto :goto_0

    .line 14
    :pswitch_9
    sget-object v13, Lcom/adguard/flm/protobuf/HttpClientNetworkError;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v13, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v13

    goto :goto_1

    .line 15
    :pswitch_a
    sget-object v12, Lcom/adguard/flm/protobuf/TimedOut;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v12, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v12

    goto :goto_1

    .line 16
    :pswitch_b
    sget-object v11, Lcom/adguard/flm/protobuf/PathAlreadyExists;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v11, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v11

    goto :goto_1

    .line 17
    :pswitch_c
    sget-object v10, Lcom/adguard/flm/protobuf/PathHasDeniedPermission;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v10, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v10

    goto :goto_1

    .line 18
    :pswitch_d
    sget-object v9, Lcom/adguard/flm/protobuf/PathNotFound;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    goto :goto_1

    .line 19
    :pswitch_e
    sget-object v8, Lcom/adguard/flm/protobuf/EntityNotFound;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v8, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v8

    goto :goto_1

    .line 20
    :pswitch_f
    sget-object v7, Lcom/adguard/flm/protobuf/DiskFull;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v7, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v7

    goto/16 :goto_1

    .line 21
    :pswitch_10
    sget-object v6, Lcom/adguard/flm/protobuf/DatabaseBusy;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v6, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v6

    goto/16 :goto_1

    .line 22
    :pswitch_11
    sget-object v5, Lcom/adguard/flm/protobuf/NotADatabase;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v5, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v5

    goto/16 :goto_1

    .line 23
    :pswitch_12
    sget-object v4, Lcom/adguard/flm/protobuf/CannotOpenDatabase;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v4, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v4

    goto/16 :goto_1

    .line 24
    :pswitch_13
    sget-object v3, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v3, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v3

    goto/16 :goto_1

    .line 25
    :cond_0
    invoke-virtual {v0, v1, v2}, Lcom/squareup/wire/t;->f(J)Lh8/e;

    move-result-object v46

    .line 26
    new-instance v0, Lcom/adguard/flm/protobuf/AGOuterError;

    move-object/from16 v25, v0

    .line 27
    move-object/from16 v26, v3

    check-cast v26, Ljava/lang/String;

    .line 28
    move-object/from16 v27, v4

    check-cast v27, Lcom/adguard/flm/protobuf/CannotOpenDatabase;

    .line 29
    move-object/from16 v28, v5

    check-cast v28, Lcom/adguard/flm/protobuf/NotADatabase;

    .line 30
    move-object/from16 v29, v6

    check-cast v29, Lcom/adguard/flm/protobuf/DatabaseBusy;

    .line 31
    move-object/from16 v30, v7

    check-cast v30, Lcom/adguard/flm/protobuf/DiskFull;

    .line 32
    move-object/from16 v31, v8

    check-cast v31, Lcom/adguard/flm/protobuf/EntityNotFound;

    .line 33
    move-object/from16 v32, v9

    check-cast v32, Lcom/adguard/flm/protobuf/PathNotFound;

    .line 34
    move-object/from16 v33, v10

    check-cast v33, Lcom/adguard/flm/protobuf/PathHasDeniedPermission;

    .line 35
    move-object/from16 v34, v11

    check-cast v34, Lcom/adguard/flm/protobuf/PathAlreadyExists;

    .line 36
    move-object/from16 v35, v12

    check-cast v35, Lcom/adguard/flm/protobuf/TimedOut;

    .line 37
    move-object/from16 v36, v13

    check-cast v36, Lcom/adguard/flm/protobuf/HttpClientNetworkError;

    .line 38
    move-object/from16 v37, v24

    check-cast v37, Lcom/adguard/flm/protobuf/HttpStrict200Response;

    .line 39
    move-object/from16 v38, v23

    check-cast v38, Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;

    .line 40
    move-object/from16 v39, v16

    check-cast v39, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    .line 41
    move-object/from16 v40, v17

    check-cast v40, Lcom/adguard/flm/protobuf/FilterParserError;

    .line 42
    move-object/from16 v41, v18

    check-cast v41, Lcom/adguard/flm/protobuf/FieldIsEmpty;

    .line 43
    move-object/from16 v42, v19

    check-cast v42, Lcom/adguard/flm/protobuf/Mutex;

    .line 44
    move-object/from16 v43, v20

    check-cast v43, Lcom/adguard/flm/protobuf/InvalidConfiguration;

    .line 45
    move-object/from16 v44, v21

    check-cast v44, Lcom/adguard/flm/protobuf/Other;

    .line 46
    move-object/from16 v45, v22

    check-cast v45, Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;

    .line 47
    invoke-direct/range {v25 .. v46}, Lcom/adguard/flm/protobuf/AGOuterError;-><init>(Ljava/lang/String;Lcom/adguard/flm/protobuf/CannotOpenDatabase;Lcom/adguard/flm/protobuf/NotADatabase;Lcom/adguard/flm/protobuf/DatabaseBusy;Lcom/adguard/flm/protobuf/DiskFull;Lcom/adguard/flm/protobuf/EntityNotFound;Lcom/adguard/flm/protobuf/PathNotFound;Lcom/adguard/flm/protobuf/PathHasDeniedPermission;Lcom/adguard/flm/protobuf/PathAlreadyExists;Lcom/adguard/flm/protobuf/TimedOut;Lcom/adguard/flm/protobuf/HttpClientNetworkError;Lcom/adguard/flm/protobuf/HttpStrict200Response;Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;Lcom/adguard/flm/protobuf/FilterParserError;Lcom/adguard/flm/protobuf/FieldIsEmpty;Lcom/adguard/flm/protobuf/Mutex;Lcom/adguard/flm/protobuf/InvalidConfiguration;Lcom/adguard/flm/protobuf/Other;Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;Lh8/e;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic decode(Lcom/squareup/wire/t;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/AGOuterError$Companion$ADAPTER$1;->decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/AGOuterError;

    move-result-object p1

    return-object p1
.end method

.method public encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/AGOuterError;)V
    .locals 3

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v1, 0x1

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 4
    :cond_0
    sget-object v0, Lcom/adguard/flm/protobuf/CannotOpenDatabase;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x2

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getCannot_open_database()Lcom/adguard/flm/protobuf/CannotOpenDatabase;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 5
    sget-object v0, Lcom/adguard/flm/protobuf/NotADatabase;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x3

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getNot_a_database()Lcom/adguard/flm/protobuf/NotADatabase;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 6
    sget-object v0, Lcom/adguard/flm/protobuf/DatabaseBusy;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x4

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getDatabase_busy()Lcom/adguard/flm/protobuf/DatabaseBusy;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 7
    sget-object v0, Lcom/adguard/flm/protobuf/DiskFull;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x5

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getDisk_full()Lcom/adguard/flm/protobuf/DiskFull;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 8
    sget-object v0, Lcom/adguard/flm/protobuf/EntityNotFound;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x6

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getEntity_not_found()Lcom/adguard/flm/protobuf/EntityNotFound;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 9
    sget-object v0, Lcom/adguard/flm/protobuf/PathNotFound;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x7

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_not_found()Lcom/adguard/flm/protobuf/PathNotFound;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 10
    sget-object v0, Lcom/adguard/flm/protobuf/PathHasDeniedPermission;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x8

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_has_denied_permission()Lcom/adguard/flm/protobuf/PathHasDeniedPermission;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 11
    sget-object v0, Lcom/adguard/flm/protobuf/PathAlreadyExists;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x9

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_already_exists()Lcom/adguard/flm/protobuf/PathAlreadyExists;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 12
    sget-object v0, Lcom/adguard/flm/protobuf/TimedOut;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xa

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getTimed_out()Lcom/adguard/flm/protobuf/TimedOut;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 13
    sget-object v0, Lcom/adguard/flm/protobuf/HttpClientNetworkError;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xb

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_network_error()Lcom/adguard/flm/protobuf/HttpClientNetworkError;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 14
    sget-object v0, Lcom/adguard/flm/protobuf/HttpStrict200Response;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xc

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_strict_200_response()Lcom/adguard/flm/protobuf/HttpStrict200Response;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 15
    sget-object v0, Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xd

    .line 16
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_body_recovery_failed()Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;

    move-result-object v2

    .line 17
    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 18
    sget-object v0, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xe

    .line 19
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_content_is_likely_not_a_filter()Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-result-object v2

    .line 20
    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 21
    sget-object v0, Lcom/adguard/flm/protobuf/FilterParserError;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xf

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_parser_error()Lcom/adguard/flm/protobuf/FilterParserError;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 22
    sget-object v0, Lcom/adguard/flm/protobuf/FieldIsEmpty;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x10

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getField_is_empty()Lcom/adguard/flm/protobuf/FieldIsEmpty;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 23
    sget-object v0, Lcom/adguard/flm/protobuf/Mutex;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x11

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getMutex()Lcom/adguard/flm/protobuf/Mutex;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 24
    sget-object v0, Lcom/adguard/flm/protobuf/InvalidConfiguration;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x12

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getInvalid_configuration()Lcom/adguard/flm/protobuf/InvalidConfiguration;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 25
    sget-object v0, Lcom/adguard/flm/protobuf/Other;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x13

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getOther()Lcom/adguard/flm/protobuf/Other;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 26
    sget-object v0, Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x14

    .line 27
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_integrity_check_failed()Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;

    move-result-object v2

    .line 28
    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 29
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/u;->a(Lh8/e;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adguard/flm/protobuf/AGOuterError;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/AGOuterError$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/AGOuterError;)V

    return-void
.end method

.method public encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/AGOuterError;)V
    .locals 3

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/squareup/wire/w;->g(Lh8/e;)V

    .line 31
    sget-object v0, Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x14

    .line 32
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_integrity_check_failed()Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;

    move-result-object v2

    .line 33
    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 34
    sget-object v0, Lcom/adguard/flm/protobuf/Other;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x13

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getOther()Lcom/adguard/flm/protobuf/Other;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 35
    sget-object v0, Lcom/adguard/flm/protobuf/InvalidConfiguration;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x12

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getInvalid_configuration()Lcom/adguard/flm/protobuf/InvalidConfiguration;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 36
    sget-object v0, Lcom/adguard/flm/protobuf/Mutex;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x11

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getMutex()Lcom/adguard/flm/protobuf/Mutex;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 37
    sget-object v0, Lcom/adguard/flm/protobuf/FieldIsEmpty;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x10

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getField_is_empty()Lcom/adguard/flm/protobuf/FieldIsEmpty;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 38
    sget-object v0, Lcom/adguard/flm/protobuf/FilterParserError;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xf

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_parser_error()Lcom/adguard/flm/protobuf/FilterParserError;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 39
    sget-object v0, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xe

    .line 40
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_content_is_likely_not_a_filter()Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-result-object v2

    .line 41
    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 42
    sget-object v0, Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xd

    .line 43
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_body_recovery_failed()Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;

    move-result-object v2

    .line 44
    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 45
    sget-object v0, Lcom/adguard/flm/protobuf/HttpStrict200Response;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xc

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_strict_200_response()Lcom/adguard/flm/protobuf/HttpStrict200Response;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 46
    sget-object v0, Lcom/adguard/flm/protobuf/HttpClientNetworkError;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xb

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_network_error()Lcom/adguard/flm/protobuf/HttpClientNetworkError;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 47
    sget-object v0, Lcom/adguard/flm/protobuf/TimedOut;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0xa

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getTimed_out()Lcom/adguard/flm/protobuf/TimedOut;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 48
    sget-object v0, Lcom/adguard/flm/protobuf/PathAlreadyExists;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x9

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_already_exists()Lcom/adguard/flm/protobuf/PathAlreadyExists;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 49
    sget-object v0, Lcom/adguard/flm/protobuf/PathHasDeniedPermission;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x8

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_has_denied_permission()Lcom/adguard/flm/protobuf/PathHasDeniedPermission;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 50
    sget-object v0, Lcom/adguard/flm/protobuf/PathNotFound;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x7

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_not_found()Lcom/adguard/flm/protobuf/PathNotFound;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 51
    sget-object v0, Lcom/adguard/flm/protobuf/EntityNotFound;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x6

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getEntity_not_found()Lcom/adguard/flm/protobuf/EntityNotFound;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 52
    sget-object v0, Lcom/adguard/flm/protobuf/DiskFull;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x5

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getDisk_full()Lcom/adguard/flm/protobuf/DiskFull;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 53
    sget-object v0, Lcom/adguard/flm/protobuf/DatabaseBusy;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x4

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getDatabase_busy()Lcom/adguard/flm/protobuf/DatabaseBusy;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 54
    sget-object v0, Lcom/adguard/flm/protobuf/NotADatabase;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x3

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getNot_a_database()Lcom/adguard/flm/protobuf/NotADatabase;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 55
    sget-object v0, Lcom/adguard/flm/protobuf/CannotOpenDatabase;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x2

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getCannot_open_database()Lcom/adguard/flm/protobuf/CannotOpenDatabase;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 56
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v1, 0x1

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/AGOuterError;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p1, v1, p2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/adguard/flm/protobuf/AGOuterError;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/AGOuterError$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/AGOuterError;)V

    return-void
.end method

.method public encodedSize(Lcom/adguard/flm/protobuf/AGOuterError;)I
    .locals 4

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {v0}, Lh8/e;->u()I

    move-result v0

    .line 3
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v2, 0x1

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 4
    :cond_0
    sget-object v1, Lcom/adguard/flm/protobuf/CannotOpenDatabase;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x2

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getCannot_open_database()Lcom/adguard/flm/protobuf/CannotOpenDatabase;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 5
    sget-object v1, Lcom/adguard/flm/protobuf/NotADatabase;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x3

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getNot_a_database()Lcom/adguard/flm/protobuf/NotADatabase;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 6
    sget-object v1, Lcom/adguard/flm/protobuf/DatabaseBusy;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x4

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getDatabase_busy()Lcom/adguard/flm/protobuf/DatabaseBusy;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 7
    sget-object v1, Lcom/adguard/flm/protobuf/DiskFull;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x5

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getDisk_full()Lcom/adguard/flm/protobuf/DiskFull;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 8
    sget-object v1, Lcom/adguard/flm/protobuf/EntityNotFound;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x6

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getEntity_not_found()Lcom/adguard/flm/protobuf/EntityNotFound;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 9
    sget-object v1, Lcom/adguard/flm/protobuf/PathNotFound;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x7

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_not_found()Lcom/adguard/flm/protobuf/PathNotFound;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 10
    sget-object v1, Lcom/adguard/flm/protobuf/PathHasDeniedPermission;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x8

    .line 11
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_has_denied_permission()Lcom/adguard/flm/protobuf/PathHasDeniedPermission;

    move-result-object v3

    .line 12
    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 13
    sget-object v1, Lcom/adguard/flm/protobuf/PathAlreadyExists;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x9

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_already_exists()Lcom/adguard/flm/protobuf/PathAlreadyExists;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 14
    sget-object v1, Lcom/adguard/flm/protobuf/TimedOut;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0xa

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getTimed_out()Lcom/adguard/flm/protobuf/TimedOut;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 15
    sget-object v1, Lcom/adguard/flm/protobuf/HttpClientNetworkError;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0xb

    .line 16
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_network_error()Lcom/adguard/flm/protobuf/HttpClientNetworkError;

    move-result-object v3

    .line 17
    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 18
    sget-object v1, Lcom/adguard/flm/protobuf/HttpStrict200Response;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0xc

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_strict_200_response()Lcom/adguard/flm/protobuf/HttpStrict200Response;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 19
    sget-object v1, Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0xd

    .line 20
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_body_recovery_failed()Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;

    move-result-object v3

    .line 21
    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 22
    sget-object v1, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0xe

    .line 23
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_content_is_likely_not_a_filter()Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-result-object v3

    .line 24
    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 25
    sget-object v1, Lcom/adguard/flm/protobuf/FilterParserError;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0xf

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_parser_error()Lcom/adguard/flm/protobuf/FilterParserError;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 26
    sget-object v1, Lcom/adguard/flm/protobuf/FieldIsEmpty;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x10

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getField_is_empty()Lcom/adguard/flm/protobuf/FieldIsEmpty;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 27
    sget-object v1, Lcom/adguard/flm/protobuf/Mutex;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x11

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getMutex()Lcom/adguard/flm/protobuf/Mutex;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 28
    sget-object v1, Lcom/adguard/flm/protobuf/InvalidConfiguration;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x12

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getInvalid_configuration()Lcom/adguard/flm/protobuf/InvalidConfiguration;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 29
    sget-object v1, Lcom/adguard/flm/protobuf/Other;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x13

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getOther()Lcom/adguard/flm/protobuf/Other;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 30
    sget-object v1, Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x14

    .line 31
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_integrity_check_failed()Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;

    move-result-object p1

    .line 32
    invoke-virtual {v1, v2, p1}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result p1

    add-int/2addr v0, p1

    return v0
.end method

.method public bridge synthetic encodedSize(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/AGOuterError;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/AGOuterError$Companion$ADAPTER$1;->encodedSize(Lcom/adguard/flm/protobuf/AGOuterError;)I

    move-result p1

    return p1
.end method

.method public redact(Lcom/adguard/flm/protobuf/AGOuterError;)Lcom/adguard/flm/protobuf/AGOuterError;
    .locals 25

    const-string/jumbo v0, "value"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getCannot_open_database()Lcom/adguard/flm/protobuf/CannotOpenDatabase;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v3, Lcom/adguard/flm/protobuf/CannotOpenDatabase;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v3, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/CannotOpenDatabase;

    move-object v3, v0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    .line 3
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getNot_a_database()Lcom/adguard/flm/protobuf/NotADatabase;

    move-result-object v0

    if-eqz v0, :cond_1

    sget-object v4, Lcom/adguard/flm/protobuf/NotADatabase;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v4, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/NotADatabase;

    move-object v4, v0

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    .line 4
    :goto_1
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getDatabase_busy()Lcom/adguard/flm/protobuf/DatabaseBusy;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v5, Lcom/adguard/flm/protobuf/DatabaseBusy;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v5, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/DatabaseBusy;

    move-object v5, v0

    goto :goto_2

    :cond_2
    const/4 v5, 0x0

    .line 5
    :goto_2
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getDisk_full()Lcom/adguard/flm/protobuf/DiskFull;

    move-result-object v0

    if-eqz v0, :cond_3

    sget-object v6, Lcom/adguard/flm/protobuf/DiskFull;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v6, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/DiskFull;

    move-object v6, v0

    goto :goto_3

    :cond_3
    const/4 v6, 0x0

    .line 6
    :goto_3
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getEntity_not_found()Lcom/adguard/flm/protobuf/EntityNotFound;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object v7, Lcom/adguard/flm/protobuf/EntityNotFound;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v7, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/EntityNotFound;

    move-object v7, v0

    goto :goto_4

    :cond_4
    const/4 v7, 0x0

    .line 7
    :goto_4
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_not_found()Lcom/adguard/flm/protobuf/PathNotFound;

    move-result-object v0

    if-eqz v0, :cond_5

    sget-object v8, Lcom/adguard/flm/protobuf/PathNotFound;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v8, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/PathNotFound;

    move-object v8, v0

    goto :goto_5

    :cond_5
    const/4 v8, 0x0

    .line 8
    :goto_5
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_has_denied_permission()Lcom/adguard/flm/protobuf/PathHasDeniedPermission;

    move-result-object v0

    if-eqz v0, :cond_6

    sget-object v9, Lcom/adguard/flm/protobuf/PathHasDeniedPermission;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/PathHasDeniedPermission;

    move-object v9, v0

    goto :goto_6

    :cond_6
    const/4 v9, 0x0

    .line 9
    :goto_6
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getPath_already_exists()Lcom/adguard/flm/protobuf/PathAlreadyExists;

    move-result-object v0

    if-eqz v0, :cond_7

    sget-object v10, Lcom/adguard/flm/protobuf/PathAlreadyExists;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v10, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/PathAlreadyExists;

    move-object v10, v0

    goto :goto_7

    :cond_7
    const/4 v10, 0x0

    .line 10
    :goto_7
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getTimed_out()Lcom/adguard/flm/protobuf/TimedOut;

    move-result-object v0

    if-eqz v0, :cond_8

    sget-object v11, Lcom/adguard/flm/protobuf/TimedOut;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v11, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/TimedOut;

    move-object v11, v0

    goto :goto_8

    :cond_8
    const/4 v11, 0x0

    .line 11
    :goto_8
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_network_error()Lcom/adguard/flm/protobuf/HttpClientNetworkError;

    move-result-object v0

    if-eqz v0, :cond_9

    sget-object v12, Lcom/adguard/flm/protobuf/HttpClientNetworkError;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v12, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/HttpClientNetworkError;

    move-object v12, v0

    goto :goto_9

    :cond_9
    const/4 v12, 0x0

    .line 12
    :goto_9
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_strict_200_response()Lcom/adguard/flm/protobuf/HttpStrict200Response;

    move-result-object v0

    if-eqz v0, :cond_a

    sget-object v13, Lcom/adguard/flm/protobuf/HttpStrict200Response;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v13, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/HttpStrict200Response;

    move-object v13, v0

    goto :goto_a

    :cond_a
    const/4 v13, 0x0

    .line 13
    :goto_a
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getHttp_client_body_recovery_failed()Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;

    move-result-object v0

    if-eqz v0, :cond_b

    sget-object v14, Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v14, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;

    move-object v14, v0

    goto :goto_b

    :cond_b
    const/4 v14, 0x0

    .line 14
    :goto_b
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_content_is_likely_not_a_filter()Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-result-object v0

    if-eqz v0, :cond_c

    sget-object v15, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v15, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-object v15, v0

    goto :goto_c

    :cond_c
    const/4 v15, 0x0

    .line 15
    :goto_c
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_parser_error()Lcom/adguard/flm/protobuf/FilterParserError;

    move-result-object v0

    if-eqz v0, :cond_d

    sget-object v2, Lcom/adguard/flm/protobuf/FilterParserError;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v2, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/FilterParserError;

    goto :goto_d

    :cond_d
    const/4 v0, 0x0

    .line 16
    :goto_d
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getField_is_empty()Lcom/adguard/flm/protobuf/FieldIsEmpty;

    move-result-object v2

    if-eqz v2, :cond_e

    sget-object v1, Lcom/adguard/flm/protobuf/FieldIsEmpty;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v1, v2}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adguard/flm/protobuf/FieldIsEmpty;

    move-object/from16 v17, v1

    goto :goto_e

    :cond_e
    const/16 v17, 0x0

    .line 17
    :goto_e
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getMutex()Lcom/adguard/flm/protobuf/Mutex;

    move-result-object v1

    if-eqz v1, :cond_f

    sget-object v2, Lcom/adguard/flm/protobuf/Mutex;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v2, v1}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adguard/flm/protobuf/Mutex;

    move-object/from16 v18, v1

    goto :goto_f

    :cond_f
    const/16 v18, 0x0

    .line 18
    :goto_f
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getInvalid_configuration()Lcom/adguard/flm/protobuf/InvalidConfiguration;

    move-result-object v1

    if-eqz v1, :cond_10

    sget-object v2, Lcom/adguard/flm/protobuf/InvalidConfiguration;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v2, v1}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adguard/flm/protobuf/InvalidConfiguration;

    move-object/from16 v19, v1

    goto :goto_10

    :cond_10
    const/16 v19, 0x0

    .line 19
    :goto_10
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getOther()Lcom/adguard/flm/protobuf/Other;

    move-result-object v1

    if-eqz v1, :cond_11

    sget-object v2, Lcom/adguard/flm/protobuf/Other;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v2, v1}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adguard/flm/protobuf/Other;

    move-object/from16 v20, v1

    goto :goto_11

    :cond_11
    const/16 v20, 0x0

    .line 20
    :goto_11
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/AGOuterError;->getFilter_integrity_check_failed()Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;

    move-result-object v1

    if-eqz v1, :cond_12

    sget-object v2, Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v2, v1}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;

    move-object/from16 v21, v1

    goto :goto_12

    :cond_12
    const/16 v21, 0x0

    .line 21
    :goto_12
    sget-object v22, Lh8/e;->l:Lh8/e;

    const/16 v23, 0x1

    const/16 v24, 0x0

    const/4 v2, 0x0

    move-object/from16 v1, p1

    move-object/from16 v16, v0

    .line 22
    invoke-static/range {v1 .. v24}, Lcom/adguard/flm/protobuf/AGOuterError;->copy$default(Lcom/adguard/flm/protobuf/AGOuterError;Ljava/lang/String;Lcom/adguard/flm/protobuf/CannotOpenDatabase;Lcom/adguard/flm/protobuf/NotADatabase;Lcom/adguard/flm/protobuf/DatabaseBusy;Lcom/adguard/flm/protobuf/DiskFull;Lcom/adguard/flm/protobuf/EntityNotFound;Lcom/adguard/flm/protobuf/PathNotFound;Lcom/adguard/flm/protobuf/PathHasDeniedPermission;Lcom/adguard/flm/protobuf/PathAlreadyExists;Lcom/adguard/flm/protobuf/TimedOut;Lcom/adguard/flm/protobuf/HttpClientNetworkError;Lcom/adguard/flm/protobuf/HttpStrict200Response;Lcom/adguard/flm/protobuf/HttpClientBodyRecoveryFailed;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;Lcom/adguard/flm/protobuf/FilterParserError;Lcom/adguard/flm/protobuf/FieldIsEmpty;Lcom/adguard/flm/protobuf/Mutex;Lcom/adguard/flm/protobuf/InvalidConfiguration;Lcom/adguard/flm/protobuf/Other;Lcom/adguard/flm/protobuf/FilterIntegrityCheckFailed;Lh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/AGOuterError;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic redact(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/AGOuterError;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/AGOuterError$Companion$ADAPTER$1;->redact(Lcom/adguard/flm/protobuf/AGOuterError;)Lcom/adguard/flm/protobuf/AGOuterError;

    move-result-object p1

    return-object p1
.end method
