.class public final Lv1/e$a$w0;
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
        "LU2/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LU2/b;",
        "a",
        "()LU2/b;"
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
    iput-object p1, p0, Lv1/e$a$w0;->e:Lv3/e;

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
.method public final a()LU2/b;
    .locals 12

    .line 1
    new-instance v10, LU2/b;

    .line 2
    .line 3
    new-instance v1, Lv1/e$a$w0$a;

    .line 4
    .line 5
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lv1/e$a$w0$a;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lv1/e$a$w0$b;

    .line 11
    .line 12
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 13
    .line 14
    invoke-direct {v2, v0}, Lv1/e$a$w0$b;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 18
    .line 19
    const-class v3, Lv1/a;

    .line 20
    .line 21
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-virtual {v0, v3, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v3, v0

    .line 31
    check-cast v3, Lv1/a;

    .line 32
    .line 33
    new-instance v5, Lv1/e$a$w0$c;

    .line 34
    .line 35
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 36
    .line 37
    invoke-direct {v5, v0}, Lv1/e$a$w0$c;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v6, Lv1/e$a$w0$d;

    .line 41
    .line 42
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 43
    .line 44
    invoke-direct {v6, v0}, Lv1/e$a$w0$d;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance v7, Lv1/e$a$w0$e;

    .line 48
    .line 49
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 50
    .line 51
    invoke-direct {v7, v0}, Lv1/e$a$w0$e;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance v8, Lv1/e$a$w0$f;

    .line 55
    .line 56
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 57
    .line 58
    invoke-direct {v8, v0}, Lv1/e$a$w0$f;-><init>(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lv1/e$a$w0;->e:Lv3/e;

    .line 62
    .line 63
    const-class v9, Lm3/N;

    .line 64
    .line 65
    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    invoke-virtual {v0, v9, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    move-object v9, v0

    .line 74
    check-cast v9, Lm3/N;

    .line 75
    .line 76
    const/4 v11, 0x0

    .line 77
    move-object v0, v10

    .line 78
    move-object v4, v5

    .line 79
    move-object v5, v6

    .line 80
    move-object v6, v7

    .line 81
    move-object v7, v8

    .line 82
    move v8, v11

    .line 83
    invoke-direct/range {v0 .. v9}, LU2/b;-><init>(Lt7/a;Lt7/a;Lv1/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ZLm3/N;)V

    .line 84
    .line 85
    .line 86
    return-object v10
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$w0;->a()LU2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
