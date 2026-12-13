.class public final Ly/b;
.super Ljava/lang/Object;
.source "EventInfo.kt"

# interfaces
.implements La3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001d\u0018\u0000 -2\u00020\u0001:\u0001.BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0016\u001a\u0004\u0008\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0016\u001a\u0004\u0008\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\u00a8\u0006/"
    }
    d2 = {
        "Ly/b;",
        "La3/b;",
        "",
        "syntheticId",
        "appType",
        "version",
        "Ly/e;",
        "userAgent",
        "Ly/d;",
        "pageView",
        "Ly/a;",
        "event",
        "Ly/c;",
        "props",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ly/e;Ly/d;Ly/a;Ly/c;)V",
        "Lf3/b;",
        "view",
        "Lm6/E;",
        "serialize",
        "(Lf3/b;)V",
        "e",
        "Ljava/lang/String;",
        "getSyntheticId",
        "()Ljava/lang/String;",
        "i",
        "getAppType",
        "j",
        "getVersion",
        "k",
        "Ly/e;",
        "getUserAgent",
        "()Ly/e;",
        "l",
        "Ly/d;",
        "getPageView",
        "()Ly/d;",
        "m",
        "Ly/a;",
        "getEvent",
        "()Ly/a;",
        "n",
        "Ly/c;",
        "getProps",
        "()Ly/c;",
        "o",
        "a",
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
.field public static final o:Ly/b$a;


# instance fields
.field public final e:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:Ly/e;

.field public final l:Ly/d;

.field public final m:Ly/a;

.field public final n:Ly/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ly/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ly/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ly/b;->o:Ly/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ly/e;Ly/d;Ly/a;Ly/c;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "syntheticId"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "appType"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string/jumbo v0, "version"

    .line 13
    .line 14
    .line 15
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string/jumbo v0, "userAgent"

    .line 19
    .line 20
    .line 21
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Ly/b;->e:Ljava/lang/String;

    .line 28
    .line 29
    iput-object p2, p0, Ly/b;->i:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p3, p0, Ly/b;->j:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p4, p0, Ly/b;->k:Ly/e;

    .line 34
    .line 35
    iput-object p5, p0, Ly/b;->l:Ly/d;

    .line 36
    .line 37
    iput-object p6, p0, Ly/b;->m:Ly/a;

    .line 38
    .line 39
    iput-object p7, p0, Ly/b;->n:Ly/c;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public serialize(Lf3/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string/jumbo v0, "synthetic_id"

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Ly/b;->e:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p1, v0, v1}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "app_type"

    .line 16
    .line 17
    iget-object v1, p0, Ly/b;->i:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {p1, v0, v1}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string/jumbo v0, "version"

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Ly/b;->j:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {p1, v0, v1}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string/jumbo v0, "user_agent"

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Ly/b;->k:Ly/e;

    .line 34
    .line 35
    invoke-interface {p1, v0, v1}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Ly/b;->l:Ly/d;

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    const-string v1, "pageview"

    .line 43
    .line 44
    invoke-interface {p1, v1, v0}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v0, p0, Ly/b;->m:Ly/a;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    const-string v1, "event"

    .line 52
    .line 53
    invoke-interface {p1, v1, v0}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object v0, p0, Ly/b;->n:Ly/c;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    const-string v1, "props"

    .line 61
    .line 62
    invoke-interface {p1, v1, v0}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-void
.end method
