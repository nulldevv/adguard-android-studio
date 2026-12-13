.class public final LI1/c$a$a;
.super Ljava/lang/Object;
.source "OptionalHolder_N90_53d8b62d.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI1/c$a;->a(LX3/a;)LX3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LI1/c<",
        "TT;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00020\u0001J\u001d\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "I1/c$a$a",
        "LX3/a;",
        "LI1/c;",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LI1/c;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LX3/a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LX3/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI1/c$a$a;->e:LX3/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI1/c$a$a;->b(Lc4/a;)LI1/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LI1/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc4/a;",
            ")",
            "LI1/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LI1/c$a$a$a;

    .line 8
    .line 9
    iget-object v1, p0, LI1/c$a$a;->e:LX3/a;

    .line 10
    .line 11
    invoke-direct {v0, v1}, LI1/c$a$a$a;-><init>(LX3/a;)V

    .line 12
    .line 13
    .line 14
    const-string/jumbo v1, "value"

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v1, v0}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LX3/b;

    .line 22
    .line 23
    new-instance v0, LI1/c;

    .line 24
    .line 25
    invoke-direct {v0, p1}, LI1/c;-><init>(LX3/b;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method
