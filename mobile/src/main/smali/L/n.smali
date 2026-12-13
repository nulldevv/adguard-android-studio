.class public final LL/n;
.super Ljava/lang/Object;
.source "ImpExTimelineTerminalsProviderImpl.kt"

# interfaces
.implements LL/e;
.implements LL/o;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "LL/n;",
        "LL/e;",
        "LL/o;",
        "Landroid/content/Context;",
        "context",
        "Lq4/a;",
        "ufsAdapter",
        "Lr4/b;",
        "zipperFactory",
        "LX3/c;",
        "jsonSerializer",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;Lq4/a;Lr4/b;LX3/c;Lm3/N;)V",
        "",
        "Lk0/g;",
        "a",
        "Ljava/util/List;",
        "terminals",
        "Lk0/b;",
        "c",
        "()Lk0/b;",
        "exportTerminal",
        "b",
        "()Ljava/util/List;",
        "importTerminals",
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
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lk0/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lq4/a;Lr4/b;LX3/c;Lm3/N;)V
    .locals 10

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "ufsAdapter"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string/jumbo v0, "zipperFactory"

    .line 13
    .line 14
    .line 15
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "jsonSerializer"

    .line 19
    .line 20
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "threading"

    .line 24
    .line 25
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lk0/f;

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    move-object v2, p1

    .line 35
    move-object v3, p2

    .line 36
    move-object v4, p3

    .line 37
    move-object v5, p4

    .line 38
    move-object v6, p5

    .line 39
    invoke-direct/range {v1 .. v6}, Lk0/f;-><init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V

    .line 40
    .line 41
    .line 42
    new-instance v7, Lk0/e;

    .line 43
    .line 44
    move-object v1, v7

    .line 45
    invoke-direct/range {v1 .. v6}, Lk0/e;-><init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V

    .line 46
    .line 47
    .line 48
    new-instance v8, Lk0/d;

    .line 49
    .line 50
    move-object v1, v8

    .line 51
    invoke-direct/range {v1 .. v6}, Lk0/d;-><init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V

    .line 52
    .line 53
    .line 54
    new-instance v9, Lk0/c;

    .line 55
    .line 56
    move-object v1, v9

    .line 57
    invoke-direct/range {v1 .. v6}, Lk0/c;-><init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V

    .line 58
    .line 59
    .line 60
    const/4 p1, 0x4

    .line 61
    new-array p1, p1, [Lk0/g;

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    aput-object v0, p1, p2

    .line 65
    .line 66
    const/4 p2, 0x1

    .line 67
    aput-object v7, p1, p2

    .line 68
    .line 69
    const/4 p2, 0x2

    .line 70
    aput-object v8, p1, p2

    .line 71
    .line 72
    const/4 p2, 0x3

    .line 73
    aput-object v9, p1, p2

    .line 74
    .line 75
    invoke-static {p1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iput-object p1, p0, LL/n;->a:Ljava/util/List;

    .line 80
    .line 81
    return-void
.end method


# virtual methods
.method public a(I)Lk0/b;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL/o$a;->a(LL/o;I)Lk0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lk0/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL/n;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Lk0/b;
    .locals 1

    .line 1
    iget-object v0, p0, LL/n;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lk0/b;

    .line 8
    .line 9
    return-object v0
.end method
