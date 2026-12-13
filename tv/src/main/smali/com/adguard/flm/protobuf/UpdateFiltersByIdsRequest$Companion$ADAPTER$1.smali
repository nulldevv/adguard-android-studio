.class public final Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest$Companion$ADAPTER$1;
.super Lcom/squareup/wire/q;
.source "UpdateFiltersByIdsRequest.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/squareup/wire/q<",
        "Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "com/adguard/flm/protobuf/UpdateFiltersByIdsRequest$Companion$ADAPTER$1",
        "Lcom/squareup/wire/q;",
        "Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;",
        "value",
        "",
        "encodedSize",
        "(Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)I",
        "Lcom/squareup/wire/u;",
        "writer",
        "Lm6/E;",
        "encode",
        "(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)V",
        "Lcom/squareup/wire/w;",
        "(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)V",
        "Lcom/squareup/wire/t;",
        "reader",
        "decode",
        "(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;",
        "redact",
        "(Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;",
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
            "Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;",
            ">;",
            "Lcom/squareup/wire/y;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const-string v6, "flm_interface.proto"

    .line 3
    .line 4
    const-string/jumbo v3, "type.googleapis.com/filter_list_manager.UpdateFiltersByIdsRequest"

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
.method public decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;
    .locals 10

    const-string v0, "reader"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/t;->e()J

    move-result-wide v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v3

    move v6, v5

    move v7, v6

    .line 3
    :goto_0
    invoke-virtual {p1}, Lcom/squareup/wire/t;->j()I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_5

    const/4 v4, 0x1

    if-eq v3, v4, :cond_3

    const/4 v4, 0x2

    if-eq v3, v4, :cond_2

    const/4 v4, 0x3

    if-eq v3, v4, :cond_1

    const/4 v4, 0x4

    if-eq v3, v4, :cond_0

    .line 4
    invoke-virtual {p1, v3}, Lcom/squareup/wire/t;->p(I)V

    goto :goto_0

    .line 5
    :cond_0
    sget-object v3, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v3, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    move v7, v3

    goto :goto_0

    .line 6
    :cond_1
    sget-object v3, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v3, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    move v6, v3

    goto :goto_0

    .line 7
    :cond_2
    sget-object v3, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v3, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    move v5, v3

    goto :goto_0

    :cond_3
    if-nez v2, :cond_4

    .line 8
    invoke-virtual {p1}, Lcom/squareup/wire/t;->i()J

    move-result-wide v2

    int-to-long v8, v4

    div-long/2addr v2, v8

    const-wide/32 v8, 0x7fffffff

    .line 9
    invoke-static {v2, v3, v8, v9}, LH6/l;->f(JJ)J

    move-result-wide v2

    long-to-int v2, v2

    .line 10
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    move-object v2, v3

    .line 11
    :cond_4
    sget-object v3, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v3, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 12
    :cond_5
    invoke-virtual {p1, v0, v1}, Lcom/squareup/wire/t;->f(J)Lh8/e;

    move-result-object v8

    .line 13
    new-instance p1, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    if-nez v2, :cond_6

    .line 14
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object v2

    :cond_6
    move-object v4, v2

    move-object v3, p1

    .line 15
    invoke-direct/range {v3 .. v8}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;-><init>(Ljava/util/List;ZIZLh8/e;)V

    return-object p1
.end method

.method public bridge synthetic decode(Lcom/squareup/wire/t;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest$Companion$ADAPTER$1;->decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    move-result-object p1

    return-object p1
.end method

.method public encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)V
    .locals 4

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v0}, Lcom/squareup/wire/q;->asPacked()Lcom/squareup/wire/q;

    move-result-object v1

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIds()Ljava/util/List;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v1, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 4
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_expiration()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 5
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_expiration()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/4 v3, 0x2

    .line 6
    invoke-virtual {v1, p1, v3, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 7
    :cond_0
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getLoose_timeout()I

    move-result v1

    if-eqz v1, :cond_1

    .line 8
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getLoose_timeout()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x3

    .line 9
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 10
    :cond_1
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_status()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 11
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_status()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 13
    :cond_2
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/u;->a(Lh8/e;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)V

    return-void
.end method

.method public encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)V
    .locals 3

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/squareup/wire/w;->g(Lh8/e;)V

    .line 15
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_status()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 16
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_status()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x4

    .line 17
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 18
    :cond_0
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getLoose_timeout()I

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 19
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getLoose_timeout()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x3

    .line 20
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 21
    :cond_1
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_expiration()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 22
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_expiration()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x2

    .line 23
    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 24
    :cond_2
    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v0}, Lcom/squareup/wire/q;->asPacked()Lcom/squareup/wire/q;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIds()Ljava/util/List;

    move-result-object p2

    invoke-virtual {v0, p1, v1, p2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)V

    return-void
.end method

.method public encodedSize(Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)I
    .locals 5

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {v0}, Lh8/e;->u()I

    move-result v0

    .line 3
    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v1}, Lcom/squareup/wire/q;->asPacked()Lcom/squareup/wire/q;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIds()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 4
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_expiration()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    sget-object v2, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_expiration()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const/4 v4, 0x2

    invoke-virtual {v2, v4, v3}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v2

    add-int/2addr v0, v2

    .line 6
    :cond_0
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getLoose_timeout()I

    move-result v2

    if-eqz v2, :cond_1

    .line 7
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getLoose_timeout()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x3

    .line 8
    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_status()Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 10
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->getIgnore_filters_status()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    const/4 v2, 0x4

    .line 11
    invoke-virtual {v1, v2, p1}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result p1

    add-int/2addr v0, p1

    :cond_2
    return v0
.end method

.method public bridge synthetic encodedSize(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest$Companion$ADAPTER$1;->encodedSize(Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)I

    move-result p1

    return p1
.end method

.method public redact(Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;
    .locals 9

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v6, Lh8/e;->l:Lh8/e;

    const/16 v7, 0xf

    const/4 v8, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p1

    .line 3
    invoke-static/range {v1 .. v8}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;->copy$default(Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;Ljava/util/List;ZIZLh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic redact(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest$Companion$ADAPTER$1;->redact(Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;)Lcom/adguard/flm/protobuf/UpdateFiltersByIdsRequest;

    move-result-object p1

    return-object p1
.end method
