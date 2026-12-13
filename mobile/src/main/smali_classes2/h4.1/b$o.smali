.class public final Lh4/b$o;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh4/b;->A(Lh4/d;Ljava/lang/String;)Le4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lh4/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lh4/g;",
        "a",
        "()Lh4/g;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lh4/b;

.field public final synthetic i:Lh4/d;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lh4/b;Lh4/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh4/b$o;->e:Lh4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lh4/b$o;->i:Lh4/d;

    .line 4
    .line 5
    iput-object p3, p0, Lh4/b$o;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lh4/g;
    .locals 4

    .line 1
    invoke-static {}, Lh4/b;->D()LC3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lh4/b$o$a;

    .line 6
    .line 7
    iget-object v2, p0, Lh4/b$o;->i:Lh4/d;

    .line 8
    .line 9
    iget-object v3, p0, Lh4/b$o;->j:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v1, v2, v3}, Lh4/b$o$a;-><init>(Lh4/d;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, LC3/n;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lh4/b$o;->e:Lh4/b;

    .line 18
    .line 19
    iget-object v1, p0, Lh4/b$o;->i:Lh4/d;

    .line 20
    .line 21
    iget-object v2, p0, Lh4/b$o;->j:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v0, v1, v2}, Lh4/b;->N(Lh4/b;Lh4/d;Ljava/lang/String;)Lh4/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh4/b$o;->a()Lh4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
