.class public final LK0/b$c;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK0/b;->Y1(Ljava/lang/String;)LN0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LN0/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LN0/f;",
        "a",
        "()LN0/f;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LK0/b;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LK0/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK0/b$c;->e:LK0/b;

    .line 2
    .line 3
    iput-object p2, p0, LK0/b$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()LN0/f;
    .locals 5

    .line 1
    iget-object v0, p0, LK0/b$c;->e:LK0/b;

    .line 2
    .line 3
    invoke-static {v0}, LK0/b;->D(LK0/b;)LN0/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LK0/b$c;->i:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, LN0/g;->Y1(Ljava/lang/String;)LN0/f;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LK0/b$c;->e:LK0/b;

    .line 14
    .line 15
    instance-of v2, v0, LN0/f$e;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    sget-object v2, LK0/a$a$b$a;->a:LK0/a$a$b$a;

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static {v1, v2, v4, v3, v4}, LK0/b;->C7(LK0/b;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK0/b$c;->a()LN0/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
