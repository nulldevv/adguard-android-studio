.class public final LK0/b$f;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK0/b;->l7(LK0/a$a;LK0/a$e;)LN0/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LN0/k;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LN0/k;",
        "a",
        "()LN0/k;"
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

.field public final synthetic i:LK0/a$a;

.field public final synthetic j:LK0/a$e;


# direct methods
.method public constructor <init>(LK0/b;LK0/a$a;LK0/a$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK0/b$f;->e:LK0/b;

    .line 2
    .line 3
    iput-object p2, p0, LK0/b$f;->i:LK0/a$a;

    .line 4
    .line 5
    iput-object p3, p0, LK0/b$f;->j:LK0/a$e;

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
.method public final a()LN0/k;
    .locals 3

    .line 1
    iget-object v0, p0, LK0/b$f;->e:LK0/b;

    .line 2
    .line 3
    iget-object v1, p0, LK0/b$f;->i:LK0/a$a;

    .line 4
    .line 5
    iget-object v2, p0, LK0/b$f;->j:LK0/a$e;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LK0/b;->c2(LK0/b;LK0/a$a;LK0/a$e;)LN0/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK0/b$f;->a()LN0/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
