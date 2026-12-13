.class public final Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;
.super Lcom/squareup/wire/q;
.source "Configuration.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/Configuration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/squareup/wire/q<",
        "Lcom/adguard/flm/protobuf/Configuration;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "com/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1",
        "Lcom/squareup/wire/q;",
        "Lcom/adguard/flm/protobuf/Configuration;",
        "value",
        "",
        "encodedSize",
        "(Lcom/adguard/flm/protobuf/Configuration;)I",
        "Lcom/squareup/wire/u;",
        "writer",
        "Lm6/E;",
        "encode",
        "(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/Configuration;)V",
        "Lcom/squareup/wire/w;",
        "(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/Configuration;)V",
        "Lcom/squareup/wire/t;",
        "reader",
        "decode",
        "(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/Configuration;",
        "redact",
        "(Lcom/adguard/flm/protobuf/Configuration;)Lcom/adguard/flm/protobuf/Configuration;",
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
            "Lcom/adguard/flm/protobuf/Configuration;",
            ">;",
            "Lcom/squareup/wire/y;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const-string v6, "configuration.proto"

    .line 3
    .line 4
    const-string/jumbo v3, "type.googleapis.com/filter_list_manager.Configuration"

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
.method public decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/Configuration;
    .locals 36

    move-object/from16 v1, p1

    const-string v0, "reader"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->STANDARD:Lcom/adguard/flm/protobuf/FilterListType;

    .line 3
    sget-object v2, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->USE_SYSTEM_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 4
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/wire/t;->e()J

    move-result-wide v3

    const/4 v5, 0x0

    const-string v6, ""

    const/4 v7, 0x0

    move-object v8, v5

    move-object/from16 v34, v8

    move-object v10, v6

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move/from16 v20, v7

    move/from16 v24, v20

    move/from16 v25, v24

    move/from16 v30, v25

    move/from16 v32, v30

    move/from16 v33, v32

    move-object v5, v2

    move-object/from16 v6, v34

    move-object v7, v6

    move-object v2, v0

    .line 5
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/wire/t;->j()I

    move-result v9

    const/4 v0, -0x1

    if-eq v9, v0, :cond_0

    packed-switch v9, :pswitch_data_0

    .line 6
    invoke-virtual {v1, v9}, Lcom/squareup/wire/t;->p(I)V

    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    goto/16 :goto_1

    .line 7
    :pswitch_0
    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v34, v0

    goto :goto_0

    .line 8
    :pswitch_1
    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move/from16 v33, v0

    goto :goto_0

    .line 9
    :pswitch_2
    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move/from16 v32, v0

    goto :goto_0

    .line 10
    :pswitch_3
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    goto :goto_0

    .line 11
    :pswitch_4
    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move/from16 v30, v0

    goto :goto_0

    .line 12
    :pswitch_5
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v15, v0

    goto :goto_0

    .line 13
    :pswitch_6
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    goto :goto_0

    .line 14
    :pswitch_7
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v13, v0

    goto :goto_0

    .line 15
    :pswitch_8
    :try_start_0
    sget-object v0, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Lcom/squareup/wire/q$b; {:try_start_0 .. :try_end_0} :catch_0

    move-object v5, v0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object/from16 v31, v8

    .line 16
    sget-object v8, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    iget v0, v0, Lcom/squareup/wire/q$b;->e:I

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    int-to-long v14, v0

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v1, v9, v8, v0}, Lcom/squareup/wire/t;->a(ILcom/squareup/wire/d;Ljava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_9
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 17
    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move/from16 v25, v0

    goto/16 :goto_0

    :pswitch_a
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 18
    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move/from16 v24, v0

    goto/16 :goto_0

    :pswitch_b
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 19
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    goto/16 :goto_0

    :pswitch_c
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 20
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    goto/16 :goto_0

    :pswitch_d
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 21
    sget-object v0, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    goto/16 :goto_0

    :pswitch_e
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 22
    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    move/from16 v20, v0

    goto/16 :goto_0

    :pswitch_f
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 23
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    goto/16 :goto_0

    :pswitch_10
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 24
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    goto/16 :goto_0

    :pswitch_11
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 25
    :try_start_1
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v0, v1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Lcom/squareup/wire/q$b; {:try_start_1 .. :try_end_1} :catch_1

    move-object v2, v0

    :goto_1
    move-object/from16 v14, v28

    move-object/from16 v15, v29

    move-object/from16 v8, v31

    goto/16 :goto_0

    :catch_1
    move-exception v0

    .line 26
    sget-object v8, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    iget v0, v0, Lcom/squareup/wire/q$b;->e:I

    int-to-long v14, v0

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v1, v9, v8, v0}, Lcom/squareup/wire/t;->a(ILcom/squareup/wire/d;Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    move-object/from16 v31, v8

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .line 27
    invoke-virtual {v1, v3, v4}, Lcom/squareup/wire/t;->f(J)Lh8/e;

    move-result-object v35

    .line 28
    new-instance v0, Lcom/adguard/flm/protobuf/Configuration;

    move-object/from16 v16, v0

    .line 29
    move-object/from16 v17, v2

    check-cast v17, Lcom/adguard/flm/protobuf/FilterListType;

    .line 30
    move-object/from16 v18, v6

    check-cast v18, Ljava/lang/String;

    .line 31
    move-object/from16 v19, v10

    check-cast v19, Ljava/lang/String;

    .line 32
    move-object/from16 v21, v7

    check-cast v21, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    .line 33
    move-object/from16 v22, v11

    check-cast v22, Ljava/lang/String;

    .line 34
    move-object/from16 v23, v12

    check-cast v23, Ljava/lang/String;

    .line 35
    move-object/from16 v26, v5

    check-cast v26, Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    .line 36
    move-object/from16 v27, v13

    check-cast v27, Ljava/lang/String;

    .line 37
    check-cast v28, Ljava/lang/String;

    .line 38
    check-cast v29, Ljava/lang/String;

    .line 39
    check-cast v31, Ljava/lang/String;

    .line 40
    check-cast v34, Ljava/lang/Boolean;

    .line 41
    invoke-direct/range {v16 .. v35}, Lcom/adguard/flm/protobuf/Configuration;-><init>(Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;Lh8/e;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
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
    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;->decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/Configuration;

    move-result-object p1

    return-object p1
.end method

.method public encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/Configuration;)V
    .locals 5

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_list_type()Lcom/adguard/flm/protobuf/FilterListType;

    move-result-object v0

    sget-object v1, Lcom/adguard/flm/protobuf/FilterListType;->STANDARD:Lcom/adguard/flm/protobuf/FilterListType;

    if-eq v0, v1, :cond_0

    .line 4
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x1

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_list_type()Lcom/adguard/flm/protobuf/FilterListType;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 5
    :cond_0
    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v1, 0x2

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getWorking_directory()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 6
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getLocale()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const/4 v1, 0x3

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getLocale()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 7
    :cond_1
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getDefault_filter_list_expires_period_sec()I

    move-result v1

    if-eqz v1, :cond_2

    .line 8
    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 9
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getDefault_filter_list_expires_period_sec()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x4

    .line 10
    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 11
    :cond_2
    sget-object v1, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v3, 0x5

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilters_compilation_policy()Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    move-result-object v4

    invoke-virtual {v1, p1, v3, v4}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 12
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_url()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const/4 v1, 0x6

    .line 13
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_url()Ljava/lang/String;

    move-result-object v3

    .line 14
    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 15
    :cond_3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_locales_url()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const/4 v1, 0x7

    .line 16
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_locales_url()Ljava/lang/String;

    move-result-object v3

    .line 17
    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 18
    :cond_4
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_timeout_ms()I

    move-result v1

    if-eqz v1, :cond_5

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 19
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_timeout_ms()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v4, 0x8

    .line 20
    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 21
    :cond_5
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getAuto_lift_up_database()Z

    move-result v1

    if-eqz v1, :cond_6

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 22
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getAuto_lift_up_database()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0x9

    .line 23
    invoke-virtual {v1, p1, v4, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 24
    :cond_6
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_proxy_mode()Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object v1

    sget-object v3, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->USE_SYSTEM_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    if-eq v1, v3, :cond_7

    .line 25
    sget-object v1, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v3, 0xa

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_proxy_mode()Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object v4

    invoke-virtual {v1, p1, v3, v4}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 26
    :cond_7
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_custom_proxy_addr()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    const/16 v1, 0xb

    .line 27
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_custom_proxy_addr()Ljava/lang/String;

    move-result-object v3

    .line 28
    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 29
    :cond_8
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getApp_name()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    const/16 v1, 0xc

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getApp_name()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v1, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 30
    :cond_9
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getVersion()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    const/16 v1, 0xd

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getVersion()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 31
    :cond_a
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getShould_ignore_expires_for_local_urls()Z

    move-result v1

    if-eqz v1, :cond_b

    .line 32
    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getShould_ignore_expires_for_local_urls()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v3, 0xe

    invoke-virtual {v1, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    :cond_b
    const/16 v1, 0xf

    .line 33
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getIntegrity_key()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 34
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_concurrency()I

    move-result v0

    if-eqz v0, :cond_c

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 35
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_concurrency()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x10

    .line 36
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 37
    :cond_c
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_dispatch_delay_ms()I

    move-result v0

    if-eqz v0, :cond_d

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 38
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_dispatch_delay_ms()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x11

    .line 39
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 40
    :cond_d
    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    const/16 v1, 0x12

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getAlways_compare_filters_hashes_on_update()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 41
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/u;->a(Lh8/e;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adguard/flm/protobuf/Configuration;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/Configuration;)V

    return-void
.end method

.method public encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/Configuration;)V
    .locals 6

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/squareup/wire/w;->g(Lh8/e;)V

    .line 43
    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    const/16 v1, 0x12

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getAlways_compare_filters_hashes_on_update()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 44
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_dispatch_delay_ms()I

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 45
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_dispatch_delay_ms()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x11

    .line 46
    invoke-virtual {v1, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 47
    :cond_0
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_concurrency()I

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 48
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_concurrency()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x10

    .line 49
    invoke-virtual {v1, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 50
    :cond_1
    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/16 v2, 0xf

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getIntegrity_key()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, p1, v2, v3}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 51
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getShould_ignore_expires_for_local_urls()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 52
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getShould_ignore_expires_for_local_urls()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v3, 0xe

    invoke-virtual {v0, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 53
    :cond_2
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getVersion()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    const/16 v2, 0xd

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getVersion()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, p1, v2, v4}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 54
    :cond_3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getApp_name()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    const/16 v2, 0xc

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getApp_name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, p1, v2, v4}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 55
    :cond_4
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_custom_proxy_addr()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    const/16 v2, 0xb

    .line 56
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_custom_proxy_addr()Ljava/lang/String;

    move-result-object v4

    .line 57
    invoke-virtual {v1, p1, v2, v4}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 58
    :cond_5
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_proxy_mode()Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object v2

    sget-object v4, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->USE_SYSTEM_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    if-eq v2, v4, :cond_6

    .line 59
    sget-object v2, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v4, 0xa

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_proxy_mode()Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object v5

    invoke-virtual {v2, p1, v4, v5}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 60
    :cond_6
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getAuto_lift_up_database()Z

    move-result v2

    if-eqz v2, :cond_7

    .line 61
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getAuto_lift_up_database()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/16 v4, 0x9

    .line 62
    invoke-virtual {v0, p1, v4, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 63
    :cond_7
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_timeout_ms()I

    move-result v0

    if-eqz v0, :cond_8

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 64
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_timeout_ms()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v4, 0x8

    .line 65
    invoke-virtual {v0, p1, v4, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 66
    :cond_8
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_locales_url()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    const/4 v0, 0x7

    .line 67
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_locales_url()Ljava/lang/String;

    move-result-object v2

    .line 68
    invoke-virtual {v1, p1, v0, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 69
    :cond_9
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_url()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    const/4 v0, 0x6

    .line 70
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_url()Ljava/lang/String;

    move-result-object v2

    .line 71
    invoke-virtual {v1, p1, v0, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 72
    :cond_a
    sget-object v0, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x5

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilters_compilation_policy()Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    move-result-object v4

    invoke-virtual {v0, p1, v2, v4}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 73
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getDefault_filter_list_expires_period_sec()I

    move-result v0

    if-eqz v0, :cond_b

    .line 74
    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 75
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getDefault_filter_list_expires_period_sec()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v4, 0x4

    .line 76
    invoke-virtual {v0, p1, v4, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 77
    :cond_b
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getLocale()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    const/4 v0, 0x3

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getLocale()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, p1, v0, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    :cond_c
    const/4 v0, 0x2

    .line 78
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getWorking_directory()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, p1, v0, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 79
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_list_type()Lcom/adguard/flm/protobuf/FilterListType;

    move-result-object v0

    sget-object v1, Lcom/adguard/flm/protobuf/FilterListType;->STANDARD:Lcom/adguard/flm/protobuf/FilterListType;

    if-eq v0, v1, :cond_d

    .line 80
    sget-object v0, Lcom/adguard/flm/protobuf/FilterListType;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v1, 0x1

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_list_type()Lcom/adguard/flm/protobuf/FilterListType;

    move-result-object p2

    invoke-virtual {v0, p1, v1, p2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    :cond_d
    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/adguard/flm/protobuf/Configuration;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/Configuration;)V

    return-void
.end method

.method public encodedSize(Lcom/adguard/flm/protobuf/Configuration;)I
    .locals 6

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {v0}, Lh8/e;->u()I

    move-result v0

    .line 3
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_list_type()Lcom/adguard/flm/protobuf/FilterListType;

    move-result-object v1

    sget-object v2, Lcom/adguard/flm/protobuf/FilterListType;->STANDARD:Lcom/adguard/flm/protobuf/FilterListType;

    if-eq v1, v2, :cond_0

    .line 4
    sget-object v1, Lcom/adguard/flm/protobuf/FilterListType;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v2, 0x1

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_list_type()Lcom/adguard/flm/protobuf/FilterListType;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 5
    :cond_0
    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v2, 0x2

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getWorking_directory()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 6
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getLocale()Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    const/4 v2, 0x3

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getLocale()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 7
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getDefault_filter_list_expires_period_sec()I

    move-result v2

    if-eqz v2, :cond_2

    .line 8
    sget-object v2, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getDefault_filter_list_expires_period_sec()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v5, 0x4

    invoke-virtual {v2, v5, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 9
    :cond_2
    sget-object v2, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;->ADAPTER:Lcom/squareup/wire/q;

    const/4 v4, 0x5

    .line 10
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilters_compilation_policy()Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    move-result-object v5

    .line 11
    invoke-virtual {v2, v4, v5}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 12
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_url()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    const/4 v2, 0x6

    .line 13
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_url()Ljava/lang/String;

    move-result-object v4

    .line 14
    invoke-virtual {v1, v2, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 15
    :cond_3
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_locales_url()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    const/4 v2, 0x7

    .line 16
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getMetadata_locales_url()Ljava/lang/String;

    move-result-object v4

    .line 17
    invoke-virtual {v1, v2, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 18
    :cond_4
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_timeout_ms()I

    move-result v2

    if-eqz v2, :cond_5

    sget-object v2, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 19
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_timeout_ms()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v5, 0x8

    .line 20
    invoke-virtual {v2, v5, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 21
    :cond_5
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getAuto_lift_up_database()Z

    move-result v2

    if-eqz v2, :cond_6

    sget-object v2, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 22
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getAuto_lift_up_database()Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    const/16 v5, 0x9

    .line 23
    invoke-virtual {v2, v5, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 24
    :cond_6
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_proxy_mode()Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object v2

    sget-object v4, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->USE_SYSTEM_PROXY:Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    if-eq v2, v4, :cond_7

    .line 25
    sget-object v2, Lcom/adguard/flm/protobuf/RawRequestProxyMode;->ADAPTER:Lcom/squareup/wire/q;

    const/16 v4, 0xa

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_proxy_mode()Lcom/adguard/flm/protobuf/RawRequestProxyMode;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 26
    :cond_7
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_custom_proxy_addr()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    const/16 v2, 0xb

    .line 27
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getRequest_custom_proxy_addr()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 28
    :cond_8
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getApp_name()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    const/16 v2, 0xc

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getApp_name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 29
    :cond_9
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getVersion()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    const/16 v2, 0xd

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 30
    :cond_a
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getShould_ignore_expires_for_local_urls()Z

    move-result v2

    if-eqz v2, :cond_b

    .line 31
    sget-object v2, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getShould_ignore_expires_for_local_urls()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/16 v4, 0xe

    invoke-virtual {v2, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    :cond_b
    const/16 v2, 0xf

    .line 32
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getIntegrity_key()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 33
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_concurrency()I

    move-result v1

    if-eqz v1, :cond_c

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 34
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_concurrency()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x10

    .line 35
    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 36
    :cond_c
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_dispatch_delay_ms()I

    move-result v1

    if-eqz v1, :cond_d

    .line 37
    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilter_update_dispatch_delay_ms()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x11

    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 38
    :cond_d
    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    const/16 v2, 0x12

    .line 39
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/Configuration;->getAlways_compare_filters_hashes_on_update()Ljava/lang/Boolean;

    move-result-object p1

    .line 40
    invoke-virtual {v1, v2, p1}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result p1

    add-int/2addr v0, p1

    return v0
.end method

.method public bridge synthetic encodedSize(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/Configuration;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;->encodedSize(Lcom/adguard/flm/protobuf/Configuration;)I

    move-result p1

    return p1
.end method

.method public redact(Lcom/adguard/flm/protobuf/Configuration;)Lcom/adguard/flm/protobuf/Configuration;
    .locals 23

    const-string/jumbo v0, "value"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/flm/protobuf/Configuration;->getFilters_compilation_policy()Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v2, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;->ADAPTER:Lcom/squareup/wire/q;

    invoke-virtual {v2, v0}, Lcom/squareup/wire/q;->redact(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/flm/protobuf/FiltersCompilationPolicy;

    :goto_0
    move-object v6, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 3
    :goto_1
    sget-object v20, Lh8/e;->l:Lh8/e;

    const v21, 0x3ffef

    const/16 v22, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v1, p1

    .line 4
    invoke-static/range {v1 .. v22}, Lcom/adguard/flm/protobuf/Configuration;->copy$default(Lcom/adguard/flm/protobuf/Configuration;Lcom/adguard/flm/protobuf/FilterListType;Ljava/lang/String;Ljava/lang/String;ILcom/adguard/flm/protobuf/FiltersCompilationPolicy;Ljava/lang/String;Ljava/lang/String;IZLcom/adguard/flm/protobuf/RawRequestProxyMode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Boolean;Lh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/Configuration;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic redact(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/Configuration;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/Configuration$Companion$ADAPTER$1;->redact(Lcom/adguard/flm/protobuf/Configuration;)Lcom/adguard/flm/protobuf/Configuration;

    move-result-object p1

    return-object p1
.end method
