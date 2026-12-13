.class public final Lv1/e$a$x;
.super Lkotlin/jvm/internal/r;
.source "PlatformRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/e$a;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LI2/b0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LI2/b0;",
        "a",
        "()LI2/b0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/e;


# direct methods
.method public constructor <init>(Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/e$a$x;->e:Lv3/e;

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
.method public final a()LI2/b0;
    .locals 7

    .line 1
    new-instance v0, LI2/b0;

    .line 2
    .line 3
    iget-object v1, p0, Lv1/e$a$x;->e:Lv3/e;

    .line 4
    .line 5
    const-class v2, LK0/a;

    .line 6
    .line 7
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LK0/a;

    .line 17
    .line 18
    iget-object v2, p0, Lv1/e$a$x;->e:Lv3/e;

    .line 19
    .line 20
    const-class v4, Lcom/adguard/android/management/filtering/a;

    .line 21
    .line 22
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v2, v4, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/adguard/android/management/filtering/a;

    .line 31
    .line 32
    iget-object v4, p0, Lv1/e$a$x;->e:Lv3/e;

    .line 33
    .line 34
    const-class v5, LJ3/t;

    .line 35
    .line 36
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v4, v5, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, LJ3/t;

    .line 45
    .line 46
    iget-object v5, p0, Lv1/e$a$x;->e:Lv3/e;

    .line 47
    .line 48
    const-class v6, Lm3/N;

    .line 49
    .line 50
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {v5, v6, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lm3/N;

    .line 59
    .line 60
    invoke-direct {v0, v1, v2, v4, v3}, LI2/b0;-><init>(LK0/a;Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V

    .line 61
    .line 62
    .line 63
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$x;->a()LI2/b0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
