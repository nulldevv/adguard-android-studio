.class public final LZ2/b$b;
.super Lkotlin/jvm/internal/r;
.source "AndroidRespawnConfigurator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ2/b;->b()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ly2/e;",
        "Ly2/g;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Ly2/e;",
        "Ly2/g;",
        "it",
        "Lm6/E;",
        "a",
        "(Ly2/e;Ly2/g;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LZ2/b$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZ2/b$b;

    .line 2
    .line 3
    invoke-direct {v0}, LZ2/b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZ2/b$b;->e:LZ2/b$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Ly2/e;Ly2/g;)V
    .locals 1

    .line 1
    const-string v0, "$this$inflate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, LZ2/b$b$a;

    .line 12
    .line 13
    invoke-direct {p2, p1}, LZ2/b$b$a;-><init>(Ly2/e;)V

    .line 14
    .line 15
    .line 16
    const-class v0, Lz4/a;

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0, p2}, Ly2/e;->a(Ljava/lang/Object;LB6/a;)V

    .line 23
    .line 24
    .line 25
    new-instance p2, LZ2/b$b$b;

    .line 26
    .line 27
    invoke-direct {p2, p1}, LZ2/b$b$b;-><init>(Ly2/e;)V

    .line 28
    .line 29
    .line 30
    const-class v0, Lz4/d;

    .line 31
    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1, v0, p2}, Ly2/e;->a(Ljava/lang/Object;LB6/a;)V

    .line 37
    .line 38
    .line 39
    new-instance p2, LZ2/b$b$c;

    .line 40
    .line 41
    invoke-direct {p2, p1}, LZ2/b$b$c;-><init>(Ly2/e;)V

    .line 42
    .line 43
    .line 44
    const-class v0, Lz4/c;

    .line 45
    .line 46
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p1, v0, p2}, Ly2/e;->a(Ljava/lang/Object;LB6/a;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly2/e;

    .line 2
    .line 3
    check-cast p2, Ly2/g;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LZ2/b$b;->a(Ly2/e;Ly2/g;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method
