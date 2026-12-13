.class public final Ln0/c$k;
.super Lkotlin/jvm/internal/r;
.source "IntegrationManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln0/c;->u8()Ln0/d;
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
        "Ln0/d;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC5/b;",
        "Ln0/d;",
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
.field public final synthetic e:Ln0/c;


# direct methods
.method public constructor <init>(Ln0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln0/c$k;->e:Ln0/c;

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
            "Ln0/d;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Le3/b;->l:Le3/b$b;

    .line 2
    .line 3
    invoke-static {}, Ln0/c;->Ab()LC3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Request \'synchronize protection functionality state\' is starting to process..."

    .line 8
    .line 9
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LC5/b;

    .line 13
    .line 14
    iget-object v1, p0, Ln0/c$k;->e:Ln0/c;

    .line 15
    .line 16
    invoke-static {v1}, Ln0/c;->Gb(Ln0/c;)Ln0/d;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {v0, v1}, LC5/b;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ln0/c$k;->a()LC5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
