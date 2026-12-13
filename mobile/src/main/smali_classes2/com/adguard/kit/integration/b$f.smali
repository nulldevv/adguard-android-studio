.class public final Lcom/adguard/kit/integration/b$f;
.super Lkotlin/jvm/internal/r;
.source "MegazordConnection.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/kit/integration/b;->l()Lcom/adguard/kit/integration/Megazord;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LC5/b<",
        "Lcom/adguard/kit/integration/Megazord;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC5/b;",
        "Lcom/adguard/kit/integration/Megazord;",
        "a",
        "()LC5/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/kit/integration/b;


# direct methods
.method public constructor <init>(Lcom/adguard/kit/integration/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/kit/integration/b$f;->e:Lcom/adguard/kit/integration/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LC5/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LC5/b<",
            "Lcom/adguard/kit/integration/Megazord;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/adguard/kit/integration/b;->e()LC3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Request \'provide actual megazord synchronously\' is starting to process..."

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, LC5/b;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/adguard/kit/integration/b$f;->e:Lcom/adguard/kit/integration/b;

    .line 13
    .line 14
    invoke-static {v1}, Lcom/adguard/kit/integration/b;->g(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/Megazord;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, LC5/b;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/kit/integration/b$f;->a()LC5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
