.class public final Lh/b;
.super Ljava/lang/Object;
.source "ApplicationExitManagerImpl.kt"

# interfaces
.implements Lh/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 \u00a8\u0006#"
    }
    d2 = {
        "Lh/b;",
        "Lh/a;",
        "Ln/a;",
        "batteryManager",
        "LN0/g;",
        "protectionManager",
        "LW0/d;",
        "statisticsManager",
        "LE/l;",
        "filteringLogManager",
        "LB0/c;",
        "notificationManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Ln/a;LN0/g;LW0/d;LE/l;LB0/c;Lp2/M;)V",
        "Landroid/content/Context;",
        "context",
        "Lm6/E;",
        "a",
        "(Landroid/content/Context;)V",
        "Ln/a;",
        "b",
        "LN0/g;",
        "c",
        "LW0/d;",
        "d",
        "LE/l;",
        "e",
        "LB0/c;",
        "Lp2/K;",
        "f",
        "Lp2/K;",
        "singleThread",
        "g",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final g:Lh/b$a;

.field public static final h:LF2/n;


# instance fields
.field public final a:Ln/a;

.field public final b:LN0/g;

.field public final c:LW0/d;

.field public final d:LE/l;

.field public final e:LB0/c;

.field public final f:Lp2/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lh/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lh/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lh/b;->g:Lh/b$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lh/b;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lh/b;->h:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Ln/a;LN0/g;LW0/d;LE/l;LB0/c;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "batteryManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "protectionManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "statisticsManager"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "filteringLogManager"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "notificationManager"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string/jumbo v0, "threading"

    .line 28
    .line 29
    .line 30
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lh/b;->a:Ln/a;

    .line 37
    .line 38
    iput-object p2, p0, Lh/b;->b:LN0/g;

    .line 39
    .line 40
    iput-object p3, p0, Lh/b;->c:LW0/d;

    .line 41
    .line 42
    iput-object p4, p0, Lh/b;->d:LE/l;

    .line 43
    .line 44
    iput-object p5, p0, Lh/b;->e:LB0/c;

    .line 45
    .line 46
    const-string p1, "application-exit"

    .line 47
    .line 48
    invoke-interface {p6, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lh/b;->f:Lp2/K;

    .line 53
    .line 54
    return-void
.end method

.method public static final synthetic b(Lh/b;)Ln/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->a:Ln/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lh/b;)LE/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->d:LE/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lh/b;->h:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e(Lh/b;)LB0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->e:LB0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lh/b;)LN0/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->b:LN0/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lh/b;)LW0/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->c:LW0/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh/b;->f:Lp2/K;

    .line 7
    .line 8
    new-instance v1, Lh/b$b;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lh/b$b;-><init>(Lh/b;Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
