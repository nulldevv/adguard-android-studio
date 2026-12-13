.class public final LM3/c$a;
.super Lkotlin/jvm/internal/r;
.source "UpdateManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM3/c;-><init>(Lm3/N;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ln3/c<",
        "Le7/E;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Ln3/c;",
        "Le7/E;",
        "a",
        "()Ln3/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lm3/N;


# direct methods
.method public constructor <init>(Lm3/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM3/c$a;->e:Lm3/N;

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
.method public final a()Ln3/c;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ln3/c<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ln3/c;

    .line 2
    .line 3
    iget-object v1, p0, LM3/c$a;->e:Lm3/N;

    .line 4
    .line 5
    sget-object v2, Lj3/b$c;->b:Lj3/b$c;

    .line 6
    .line 7
    sget-object v3, Ln3/a;->Default:Ln3/a;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Ln3/c;-><init>(Lm3/N;Lj3/b;Ln3/a;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM3/c$a;->a()Ln3/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
