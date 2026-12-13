.class public final LE0/b$c;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE0/b;->O(Ljava/lang/String;)LH0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LH0/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LH0/d;",
        "a",
        "()LH0/d;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LE0/b;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LE0/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE0/b$c;->e:LE0/b;

    .line 2
    .line 3
    iput-object p2, p0, LE0/b$c;->i:Ljava/lang/String;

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
.method public final a()LH0/d;
    .locals 5

    .line 1
    iget-object v0, p0, LE0/b$c;->e:LE0/b;

    .line 2
    .line 3
    invoke-static {v0}, LE0/b;->z0(LE0/b;)LH0/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LE0/b$c;->i:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, LH0/e;->O(Ljava/lang/String;)LH0/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LE0/b$c;->e:LE0/b;

    .line 14
    .line 15
    instance-of v2, v0, LH0/d$e;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    sget-object v2, LE0/a$a$b$a;->a:LE0/a$a$b$a;

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static {v1, v2, v4, v3, v4}, LE0/b;->Z1(LE0/b;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE0/b$c;->a()LH0/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
