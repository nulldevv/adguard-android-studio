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
        "Lp/a;",
        "batteryManager",
        "LT0/g;",
        "protectionManager",
        "Lc1/n;",
        "statisticsManager",
        "LG/n;",
        "filteringLogManager",
        "LG0/c;",
        "notificationManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lp/a;LT0/g;Lc1/n;LG/n;LG0/c;Lm3/N;)V",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "a",
        "(Landroid/content/Context;)V",
        "Lp/a;",
        "b",
        "LT0/g;",
        "c",
        "Lc1/n;",
        "d",
        "LG/n;",
        "e",
        "LG0/c;",
        "Lm3/L;",
        "f",
        "Lm3/L;",
        "singleThread",
        "g",
        "base_mobileRelease"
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

.field public static final h:LC3/n;


# instance fields
.field public final a:Lp/a;

.field public final b:LT0/g;

.field public final c:Lc1/n;

.field public final d:LG/n;

.field public final e:LG0/c;

.field public final f:Lm3/L;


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
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lh/b;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lh/b;->h:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lp/a;LT0/g;Lc1/n;LG/n;LG0/c;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "batteryManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "protectionManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "statisticsManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "filteringLogManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "notificationManager"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "threading"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lh/b;->a:Lp/a;

    .line 35
    .line 36
    iput-object p2, p0, Lh/b;->b:LT0/g;

    .line 37
    .line 38
    iput-object p3, p0, Lh/b;->c:Lc1/n;

    .line 39
    .line 40
    iput-object p4, p0, Lh/b;->d:LG/n;

    .line 41
    .line 42
    iput-object p5, p0, Lh/b;->e:LG0/c;

    .line 43
    .line 44
    const-string p1, "application-exit"

    .line 45
    .line 46
    invoke-interface {p6, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lh/b;->f:Lm3/L;

    .line 51
    .line 52
    return-void
.end method

.method public static final synthetic b(Lh/b;)Lp/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->a:Lp/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lh/b;)LG/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->d:LG/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Lh/b;->h:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e(Lh/b;)LG0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->e:LG0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lh/b;)LT0/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->b:LT0/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lh/b;)Lc1/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lh/b;->c:Lc1/n;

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh/b;->f:Lm3/L;

    .line 7
    .line 8
    new-instance v1, Lh/b$b;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Lh/b$b;-><init>(Lh/b;Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
