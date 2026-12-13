.class public final Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw$Companion$ADAPTER$1;
.super Lcom/squareup/wire/q;
.source "ActiveRulesInfoRaw.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/squareup/wire/q<",
        "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "com/adguard/flm/protobuf/ActiveRulesInfoRaw$Companion$ADAPTER$1",
        "Lcom/squareup/wire/q;",
        "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
        "value",
        "",
        "encodedSize",
        "(Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)I",
        "Lcom/squareup/wire/u;",
        "writer",
        "Lm6/E;",
        "encode",
        "(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)V",
        "Lcom/squareup/wire/w;",
        "(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)V",
        "Lcom/squareup/wire/t;",
        "reader",
        "decode",
        "(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
        "redact",
        "(Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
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
            "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
            ">;",
            "Lcom/squareup/wire/y;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const-string v6, "misc_models.proto"

    .line 3
    .line 4
    const-string/jumbo v3, "type.googleapis.com/filter_list_manager.ActiveRulesInfoRaw"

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
.method public decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;
    .locals 10

    const-string v0, "reader"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/t;->e()J

    move-result-wide v0

    const/4 v2, 0x0

    const-string v3, ""

    move v5, v2

    move v6, v5

    move v7, v6

    .line 3
    :goto_0
    invoke-virtual {p1}, Lcom/squareup/wire/t;->j()I

    move-result v2

    const/4 v4, -0x1

    if-eq v2, v4, :cond_4

    const/4 v4, 0x1

    if-eq v2, v4, :cond_3

    const/4 v4, 0x2

    if-eq v2, v4, :cond_2

    const/4 v4, 0x3

    if-eq v2, v4, :cond_1

    const/4 v4, 0x4

    if-eq v2, v4, :cond_0

    .line 4
    invoke-virtual {p1, v2}, Lcom/squareup/wire/t;->p(I)V

    goto :goto_0

    .line 5
    :cond_0
    sget-object v2, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    invoke-virtual {v2, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    goto :goto_0

    .line 6
    :cond_1
    sget-object v2, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {v2, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    move v7, v2

    goto :goto_0

    .line 7
    :cond_2
    sget-object v2, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v2, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    move v6, v2

    goto :goto_0

    .line 8
    :cond_3
    sget-object v2, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {v2, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    move v5, v2

    goto :goto_0

    .line 9
    :cond_4
    invoke-virtual {p1, v0, v1}, Lcom/squareup/wire/t;->f(J)Lh8/e;

    move-result-object v9

    .line 10
    new-instance p1, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    .line 11
    move-object v8, v3

    check-cast v8, Ljava/lang/String;

    move-object v4, p1

    .line 12
    invoke-direct/range {v4 .. v9}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;-><init>(IIZLjava/lang/String;Lh8/e;)V

    return-object p1
.end method

.method public bridge synthetic decode(Lcom/squareup/wire/t;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw$Companion$ADAPTER$1;->decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    move-result-object p1

    return-object p1
.end method

.method public encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)V
    .locals 3

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getFilter_id()I

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getFilter_id()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 4
    :cond_0
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getGroup_id()I

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getGroup_id()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 5
    :cond_1
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->is_trusted()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->is_trusted()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x3

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 6
    :cond_2
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getRules()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v1, 0x4

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getRules()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V

    .line 7
    :cond_3
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/u;->a(Lh8/e;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)V

    return-void
.end method

.method public encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)V
    .locals 3

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/squareup/wire/w;->g(Lh8/e;)V

    .line 9
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getRules()Ljava/lang/String;

    move-result-object v0

    const-string v1, ""

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v1, 0x4

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getRules()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v1, v2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 10
    :cond_0
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->is_trusted()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->is_trusted()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x3

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 11
    :cond_1
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getGroup_id()I

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getGroup_id()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, p1, v2, v1}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    .line 12
    :cond_2
    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getFilter_id()I

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getFilter_id()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1, p2}, Lcom/squareup/wire/q;->encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V

    :cond_3
    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)V

    return-void
.end method

.method public encodedSize(Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)I
    .locals 4

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object v0

    invoke-virtual {v0}, Lh8/e;->u()I

    move-result v0

    .line 3
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getFilter_id()I

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getFilter_id()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getGroup_id()I

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getGroup_id()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x2

    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 5
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->is_trusted()Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 6
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->is_trusted()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/4 v3, 0x3

    .line 7
    invoke-virtual {v1, v3, v2}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result v1

    add-int/2addr v0, v1

    .line 8
    :cond_2
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getRules()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    const/4 v2, 0x4

    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->getRules()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Lcom/squareup/wire/q;->encodedSizeWithTag(ILjava/lang/Object;)I

    move-result p1

    add-int/2addr v0, p1

    :cond_3
    return v0
.end method

.method public bridge synthetic encodedSize(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw$Companion$ADAPTER$1;->encodedSize(Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)I

    move-result p1

    return p1
.end method

.method public redact(Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;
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
    invoke-static/range {v1 .. v8}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;->copy$default(Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;IIZLjava/lang/String;Lh8/e;ILjava/lang/Object;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic redact(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw$Companion$ADAPTER$1;->redact(Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;)Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;

    move-result-object p1

    return-object p1
.end method
