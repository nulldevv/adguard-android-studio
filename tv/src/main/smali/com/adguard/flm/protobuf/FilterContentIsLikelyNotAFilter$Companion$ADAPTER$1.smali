.class public final Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1;
.super Lcom/squareup/wire/q;
.source "FilterContentIsLikelyNotAFilter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/squareup/wire/q<",
        "Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u000c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "com/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1",
        "Lcom/squareup/wire/q;",
        "Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;",
        "value",
        "",
        "encodedSize",
        "(Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)I",
        "Lcom/squareup/wire/u;",
        "writer",
        "Lm6/E;",
        "encode",
        "(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)V",
        "Lcom/squareup/wire/w;",
        "(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)V",
        "Lcom/squareup/wire/t;",
        "reader",
        "decode",
        "(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;",
        "redact",
        "(Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;",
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
            "Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;",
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
    const-string/jumbo v3, "type.googleapis.com/filter_list_manager.FilterContentIsLikelyNotAFilter"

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
.method public decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;
    .locals 4

    const-string v0, "reader"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/t;->e()J

    move-result-wide v0

    .line 3
    :goto_0
    invoke-virtual {p1}, Lcom/squareup/wire/t;->j()I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_0

    .line 4
    invoke-virtual {p1, v2}, Lcom/squareup/wire/t;->p(I)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1, v0, v1}, Lcom/squareup/wire/t;->f(J)Lh8/e;

    move-result-object p1

    .line 6
    new-instance v0, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    invoke-direct {v0, p1}, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;-><init>(Lh8/e;)V

    return-object v0
.end method

.method public bridge synthetic decode(Lcom/squareup/wire/t;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1;->decode(Lcom/squareup/wire/t;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-result-object p1

    return-object p1
.end method

.method public encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)V
    .locals 1

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/u;->a(Lh8/e;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/u;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)V

    return-void
.end method

.method public encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)V
    .locals 1

    const-string/jumbo v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p2}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/w;->g(Lh8/e;)V

    return-void
.end method

.method public bridge synthetic encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    invoke-virtual {p0, p1, p2}, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1;->encode(Lcom/squareup/wire/w;Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)V

    return-void
.end method

.method public encodedSize(Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)I
    .locals 1

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/squareup/wire/m;->unknownFields()Lh8/e;

    move-result-object p1

    invoke-virtual {p1}, Lh8/e;->u()I

    move-result p1

    return p1
.end method

.method public bridge synthetic encodedSize(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1;->encodedSize(Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)I

    move-result p1

    return p1
.end method

.method public redact(Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;
    .locals 1

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lh8/e;->l:Lh8/e;

    .line 3
    invoke-virtual {p1, v0}, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;->copy(Lh8/e;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic redact(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    invoke-virtual {p0, p1}, Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter$Companion$ADAPTER$1;->redact(Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;)Lcom/adguard/flm/protobuf/FilterContentIsLikelyNotAFilter;

    move-result-object p1

    return-object p1
.end method
