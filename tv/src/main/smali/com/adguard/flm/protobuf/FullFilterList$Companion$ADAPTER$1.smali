.class public final Lcom/adguard/flm/protobuf/FullFilterList$Companion$ADAPTER$1;
.super Lcom/squareup/wire/q;
.source "FullFilterList.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/FullFilterList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/squareup/wire/q<",
        "Lcom/adguard/flm/protobuf/FullFilterList;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "com/adguard/flm/protobuf/FullFilterList$Companion$ADAPTER$1",
        "Lcom/squareup/wire/q;",
        "Lcom/adguard/flm/protobuf/FullFilterList;",
        "value",
        "",
        "encodedSize",
        "(Lcom/adguard/flm/protobuf/FullFilterList;)I",
        "Lcom/squareup/wire/u;",
        "writer",
        "Lm6/E;",
        "encode",
        "(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/FullFilterList;)V",
        "Lcom/squareup/wire/w;",
        "(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/FullFilterList;)V",
        "Lcom/squareup/wire/t;",
        "reader",
        "decode",
        "(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/FullFilterList;",
        "redact",
        "(Lcom/adguard/flm/protobuf/FullFilterList;)Lcom/adguard/flm/protobuf/FullFilterList;",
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
            "Lcom/adguard/flm/protobuf/FullFilterList;",
            ">;",
            "Lcom/squareup/wire/y;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const-string v6, "filters.proto"

    .line 3
    .line 4
    const-string/jumbo v3, "type.googleapis.com/filter_list_manager.FullFilterList"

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
.method public decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 33

    move-object/from16 v0, p1

    const-string v1, "reader"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/wire/t;->e()J

    move-result-wide v2

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const-string v7, ""

    const/4 v8, 0x0

    move/from16 v27, v4

    move/from16 v28, v27

    move/from16 v29, v28

    move/from16 v30, v29

    move/from16 v31, v30

    move/from16 v32, v31

    move-wide/from16 v16, v5

    move-object v10, v7

    move-object v11, v10

    move-object v12, v11

    move-object v14, v12

    move-object/from16 v18, v14

    move-object/from16 v19, v18

    move-object/from16 v20, v19

    move-object/from16 v24, v8

    move-object/from16 v8, v20

    move-wide/from16 v6, v16

    move/from16 v5, v32

    .line 5
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/wire/t;->j()I

    move-result v9

    const/4 v13, -0x1

    if-eq v9, v13, :cond_0

    packed-switch v9, :pswitch_data_0

    .line 6
    invoke-virtual {v0, v9}, Lcom/squareup/wire/t;->p(I)V

    goto :goto_0

    .line 7
    :pswitch_0
    sget-object v9, Lcom/adguard/flm/protobuf/FilterListRules;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v24, v9

    goto :goto_0

    .line 8
    :pswitch_1
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :pswitch_2
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v20, v9

    goto :goto_0

    .line 10
    :pswitch_3
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v19, v9

    goto :goto_0

    .line 11
    :pswitch_4
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v18, v9

    goto :goto_0

    .line 12
    :pswitch_5
    sget-object v9, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v32

    goto :goto_0

    .line 13
    :pswitch_6
    sget-object v9, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v31

    goto :goto_0

    .line 14
    :pswitch_7
    sget-object v9, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v30

    goto :goto_0

    .line 15
    :pswitch_8
    sget-object v9, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v29

    goto :goto_0

    .line 16
    :pswitch_9
    sget-object v9, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v28

    goto :goto_0

    .line 17
    :pswitch_a
    sget-object v9, Lcom/adguard/flm/protobuf/FilterTag;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v15, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 18
    :pswitch_b
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    goto/16 :goto_0

    .line 19
    :pswitch_c
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object v12, v9

    goto/16 :goto_0

    .line 20
    :pswitch_d
    sget-object v9, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v27

    goto/16 :goto_0

    .line 21
    :pswitch_e
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object v11, v9

    goto/16 :goto_0

    .line 22
    :pswitch_f
    sget-object v9, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    goto/16 :goto_0

    .line 23
    :pswitch_10
    sget-object v8, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v8, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v8

    goto/16 :goto_0

    .line 24
    :pswitch_11
    sget-object v9, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    invoke-virtual {v9, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->longValue()J

    move-result-wide v16

    goto/16 :goto_0

    .line 25
    :pswitch_12
    sget-object v6, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    invoke-virtual {v6, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    goto/16 :goto_0

    .line 26
    :pswitch_13
    sget-object v5, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v5, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    goto/16 :goto_0

    .line 27
    :pswitch_14
    sget-object v4, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v4, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    goto/16 :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0, v2, v3}, Lcom/squareup/wire/t;->f(J)Lh8/e;

    move-result-object v26

    .line 29
    new-instance v0, Lcom/adguard/flm/protobuf/FullFilterList;

    move-object v2, v0

    .line 30
    move-object v9, v8

    check-cast v9, Ljava/lang/String;

    .line 31
    check-cast v10, Ljava/lang/String;

    .line 32
    check-cast v11, Ljava/lang/String;

    .line 33
    move-object v13, v12

    check-cast v13, Ljava/lang/String;

    .line 34
    check-cast v14, Ljava/lang/String;

    .line 35
    move-object/from16 v21, v18

    check-cast v21, Ljava/lang/String;

    .line 36
    move-object/from16 v22, v19

    check-cast v22, Ljava/lang/String;

    .line 37
    move-object/from16 v23, v20

    check-cast v23, Ljava/lang/String;

    .line 38
    move-object/from16 v25, v24

    check-cast v25, Lcom/adguard/flm/protobuf/FilterListRules;

    move v3, v4

    move v4, v5

    move-wide v5, v6

    move-wide/from16 v7, v16

    move/from16 v12, v27

    move/from16 v16, v28

    move/from16 v17, v29

    move/from16 v18, v30

    move/from16 v19, v31

    move/from16 v20, v32

    move-object/from16 v24, v1

    .line 39
    invoke-direct/range {v2 .. v26}, Lcom/adguard/flm/protobuf/FullFilterList;-><init>(IIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;IZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/adguard/flm/protobuf/FilterListRules;Lh8/e;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_14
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
    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/FullFilterList$Companion$ADAPTER$1;->decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/FullFilterList;

    move-result-object p1

    return-object p1
.end method

.method public encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/FullFilterList;)V
    .locals 6

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 4
    :cond_0
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getGroup_id()I

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getGroup_id()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 5
    :cond_1
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTime_updated()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_2

    sget-object v0, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    .line 6
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTime_updated()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const/4 v4, 0x3

    .line 7
    invoke-virtual {v0, p1, v4, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 8
    :cond_2
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLast_download_time()J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_3

    sget-object v0, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    .line 9
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLast_download_time()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const/4 v2, 0x4

    .line 10
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 11
    :cond_3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTitle()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v2, 0x5

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTitle()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 12
    :cond_4
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDescription()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v2, 0x6

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDescription()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 13
    :cond_5
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getVersion()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v2, 0x7

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 14
    :cond_6
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDisplay_number()I

    move-result v0

    if-eqz v0, :cond_7

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 15
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDisplay_number()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x8

    .line 16
    invoke-virtual {v0, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 17
    :cond_7
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDownload_url()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v2, 0x9

    .line 18
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDownload_url()Ljava/lang/String;

    move-result-object v3

    .line 19
    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 20
    :cond_8
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getSubscription_url()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v2, 0xa

    .line 21
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getSubscription_url()Ljava/lang/String;

    move-result-object v3

    .line 22
    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 23
    :cond_9
    sget-object v0, Lcom/adguard/flm/protobuf/FilterTag;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v0}, Lcom/squareup/wire/q;->asRepeated()Lcom/squareup/wire/q;

    move-result-object v0

    const/16 v2, 0xb

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTags()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 24
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getExpires()I

    move-result v0

    if-eqz v0, :cond_a

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getExpires()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0xc

    invoke-virtual {v0, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 25
    :cond_a
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_trusted()Z

    move-result v0

    if-eqz v0, :cond_b

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_trusted()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v3, 0xd

    invoke-virtual {v0, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 26
    :cond_b
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_custom()Z

    move-result v0

    if-eqz v0, :cond_c

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_custom()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v3, 0xe

    invoke-virtual {v0, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 27
    :cond_c
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_enabled()Z

    move-result v0

    if-eqz v0, :cond_d

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_enabled()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v3, 0xf

    invoke-virtual {v0, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 28
    :cond_d
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_installed()Z

    move-result v0

    if-eqz v0, :cond_e

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 29
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_installed()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v3, 0x10

    .line 30
    invoke-virtual {v0, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 31
    :cond_e
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getHomepage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v2, 0x11

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getHomepage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 32
    :cond_f
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLicense()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v2, 0x12

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLicense()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 33
    :cond_10
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getChecksum()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v1, 0x13

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getChecksum()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 34
    :cond_11
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0}, Lcom/squareup/wire/q;->asRepeated()Lcom/squareup/wire/q;

    move-result-object v0

    const/16 v1, 0x14

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLanguages()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 35
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListRules;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x15

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getRules()Lcom/adguard/flm/protobuf/FilterListRules;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 36
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/u;->a(Lh8/e;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adguard/flm/protobuf/FullFilterList;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/FullFilterList$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/FullFilterList;)V

    return-void
.end method

.method public encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/FullFilterList;)V
    .locals 6

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/squareup/wire/w;->g(Lh8/e;)V

    .line 38
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListRules;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v1, 0x15

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getRules()Lcom/adguard/flm/protobuf/FilterListRules;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 39
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0}, Lcom/squareup/wire/q;->asRepeated()Lcom/squareup/wire/q;

    move-result-object v1

    const/16 v2, 0x14

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLanguages()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v1, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 40
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getChecksum()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const/16 v1, 0x13

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getChecksum()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 41
    :cond_0
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLicense()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const/16 v1, 0x12

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLicense()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 42
    :cond_1
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getHomepage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    const/16 v1, 0x11

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getHomepage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 43
    :cond_2
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_installed()Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 44
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_installed()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0x10

    .line 45
    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 46
    :cond_3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_enabled()Z

    move-result v1

    if-eqz v1, :cond_4

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_enabled()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0xf

    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 47
    :cond_4
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_custom()Z

    move-result v1

    if-eqz v1, :cond_5

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_custom()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0xe

    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 48
    :cond_5
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_trusted()Z

    move-result v1

    if-eqz v1, :cond_6

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->is_trusted()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0xd

    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 49
    :cond_6
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getExpires()I

    move-result v1

    if-eqz v1, :cond_7

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getExpires()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v4, 0xc

    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 50
    :cond_7
    sget-object v1, Lcom/adguard/flm/protobuf/FilterTag;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v1}, Lcom/squareup/wire/q;->asRepeated()Lcom/squareup/wire/q;

    move-result-object v1

    const/16 v3, 0xb

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTags()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v1, p1, v3, v4}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 51
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getSubscription_url()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    const/16 v1, 0xa

    .line 52
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getSubscription_url()Ljava/lang/String;

    move-result-object v3

    .line 53
    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 54
    :cond_8
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDownload_url()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    const/16 v1, 0x9

    .line 55
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDownload_url()Ljava/lang/String;

    move-result-object v3

    .line 56
    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 57
    :cond_9
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDisplay_number()I

    move-result v1

    if-eqz v1, :cond_a

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 58
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDisplay_number()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v4, 0x8

    .line 59
    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 60
    :cond_a
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getVersion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    const/4 v1, 0x7

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 61
    :cond_b
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDescription()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    const/4 v1, 0x6

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getDescription()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 62
    :cond_c
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    const/4 v1, 0x5

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 63
    :cond_d
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLast_download_time()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_e

    sget-object v0, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    .line 64
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getLast_download_time()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const/4 v4, 0x4

    .line 65
    invoke-virtual {v0, p1, v4, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 66
    :cond_e
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTime_updated()J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_f

    sget-object v0, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    .line 67
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getTime_updated()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const/4 v2, 0x3

    .line 68
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 69
    :cond_f
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getGroup_id()I

    move-result v0

    if-eqz v0, :cond_10

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getGroup_id()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 70
    :cond_10
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    move-result v0

    if-eqz v0, :cond_11

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1, p2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    :cond_11
    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/adguard/flm/protobuf/FullFilterList;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/FullFilterList$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/FullFilterList;)V

    return-void
.end method

.method public encodedSize(Lcom/adguard/flm/protobuf/FullFilterList;)I
    .locals 7

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {v0}, Lh8/e;->u()I

    move-result v0

    .line 3
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getGroup_id()I

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getGroup_id()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x2

    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 5
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getTime_updated()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-eqz v1, :cond_2

    sget-object v1, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    .line 6
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getTime_updated()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    const/4 v5, 0x3

    .line 7
    invoke-virtual {v1, v5, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 8
    :cond_2
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getLast_download_time()J

    move-result-wide v1

    cmp-long v1, v1, v3

    if-eqz v1, :cond_3

    sget-object v1, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    .line 9
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getLast_download_time()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    const/4 v3, 0x4

    .line 10
    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 11
    :cond_3
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getTitle()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v3, 0x5

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getTitle()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 12
    :cond_4
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getDescription()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v3, 0x6

    .line 13
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getDescription()Ljava/lang/String;

    move-result-object v4

    .line 14
    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 15
    :cond_5
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getVersion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v3, 0x7

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getVersion()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 16
    :cond_6
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getDisplay_number()I

    move-result v1

    if-eqz v1, :cond_7

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 17
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getDisplay_number()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v4, 0x8

    .line 18
    invoke-virtual {v1, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 19
    :cond_7
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getDownload_url()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v3, 0x9

    .line 20
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getDownload_url()Ljava/lang/String;

    move-result-object v4

    .line 21
    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 22
    :cond_8
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getSubscription_url()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v3, 0xa

    .line 23
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getSubscription_url()Ljava/lang/String;

    move-result-object v4

    .line 24
    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 25
    :cond_9
    sget-object v1, Lcom/adguard/flm/protobuf/FilterTag;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v1}, Lcom/squareup/wire/q;->asRepeated()Lcom/squareup/wire/q;

    move-result-object v1

    const/16 v3, 0xb

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getTags()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 26
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getExpires()I

    move-result v1

    if-eqz v1, :cond_a

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getExpires()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v4, 0xc

    invoke-virtual {v1, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 27
    :cond_a
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_trusted()Z

    move-result v1

    if-eqz v1, :cond_b

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 28
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_trusted()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0xd

    .line 29
    invoke-virtual {v1, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 30
    :cond_b
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_custom()Z

    move-result v1

    if-eqz v1, :cond_c

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 31
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_custom()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0xe

    .line 32
    invoke-virtual {v1, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 33
    :cond_c
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_enabled()Z

    move-result v1

    if-eqz v1, :cond_d

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 34
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_enabled()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0xf

    .line 35
    invoke-virtual {v1, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 36
    :cond_d
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_installed()Z

    move-result v1

    if-eqz v1, :cond_e

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 37
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->is_installed()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0x10

    .line 38
    invoke-virtual {v1, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 39
    :cond_e
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getHomepage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v3, 0x11

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getHomepage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 40
    :cond_f
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getLicense()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v3, 0x12

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getLicense()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 41
    :cond_10
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getChecksum()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v2, 0x13

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getChecksum()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 42
    :cond_11
    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v1}, Lcom/squareup/wire/q;->asRepeated()Lcom/squareup/wire/q;

    move-result-object v1

    const/16 v2, 0x14

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getLanguages()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 43
    sget-object v1, Lcom/adguard/flm/protobuf/FilterListRules;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v2, 0x15

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getRules()Lcom/adguard/flm/protobuf/FilterListRules;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result p1

    add-int/2addr v0, p1

    return v0
.end method

.method public bridge synthetic encodedSize(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/FullFilterList;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/FullFilterList$Companion$ADAPTER$1;->encodedSize(Lcom/adguard/flm/protobuf/FullFilterList;)I

    move-result p1

    return p1
.end method

.method public redact(Lcom/adguard/flm/protobuf/FullFilterList;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 28

    const-string/jumbo v0, "value"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getTags()Ljava/util/List;

    move-result-object v0

    sget-object v2, Lcom/adguard/flm/protobuf/FilterTag;->ADAPTER:Lcom/squareup/wire/q;

    invoke-static {v0, v2}, LM5/d;->a(Ljava/util/List;Lcom/squareup/wire/q;)Ljava/util/List;

    move-result-object v14

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/FullFilterList;->getRules()Lcom/adguard/flm/protobuf/FilterListRules;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v2, Lcom/adguard/flm/protobuf/FilterListRules;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v2, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/FilterListRules;

    :goto_0
    move-object/from16 v24, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 4
    :goto_1
    sget-object v25, Lh8/e;->l:Lh8/e;

    const v26, 0xffbff

    const/16 v27, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v1, p1

    .line 5
    invoke-static/range {v1 .. v27}, Lcom/adguard/flm/protobuf/FullFilterList;->copy$default(Lcom/adguard/flm/protobuf/FullFilterList;IIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;IZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/adguard/flm/protobuf/FilterListRules;Lh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/FullFilterList;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic redact(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/FullFilterList;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/FullFilterList$Companion$ADAPTER$1;->redact(Lcom/adguard/flm/protobuf/FullFilterList;)Lcom/adguard/flm/protobuf/FullFilterList;

    move-result-object p1

    return-object p1
.end method
