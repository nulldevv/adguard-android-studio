.class public final LA/b;
.super Ljava/lang/Object;
.source "EventInfo.kt"

# interfaces
.implements LX3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001d\u0018\u0000 -2\u00020\u0001:\u0001.BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0016\u001a\u0004\u0008\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0016\u001a\u0004\u0008\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\u00a8\u0006/"
    }
    d2 = {
        "LA/b;",
        "LX3/b;",
        "",
        "syntheticId",
        "appType",
        "version",
        "LA/e;",
        "userAgent",
        "LA/d;",
        "pageView",
        "LA/a;",
        "event",
        "LA/c;",
        "props",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA/e;LA/d;LA/a;LA/c;)V",
        "Lc4/b;",
        "view",
        "Le7/E;",
        "serialize",
        "(Lc4/b;)V",
        "e",
        "Ljava/lang/String;",
        "getSyntheticId",
        "()Ljava/lang/String;",
        "i",
        "getAppType",
        "j",
        "getVersion",
        "k",
        "LA/e;",
        "getUserAgent",
        "()LA/e;",
        "l",
        "LA/d;",
        "getPageView",
        "()LA/d;",
        "m",
        "LA/a;",
        "getEvent",
        "()LA/a;",
        "n",
        "LA/c;",
        "getProps",
        "()LA/c;",
        "o",
        "a",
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
.field public static final o:LA/b$a;


# instance fields
.field public final e:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:LA/e;

.field public final l:LA/d;

.field public final m:LA/a;

.field public final n:LA/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LA/b;->o:LA/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LA/e;LA/d;LA/a;LA/c;)V
    .locals 1

    .line 1
    const-string v0, "syntheticId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "version"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string/jumbo v0, "userAgent"

    .line 18
    .line 19
    .line 20
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LA/b;->e:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p2, p0, LA/b;->i:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p3, p0, LA/b;->j:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p4, p0, LA/b;->k:LA/e;

    .line 33
    .line 34
    iput-object p5, p0, LA/b;->l:LA/d;

    .line 35
    .line 36
    iput-object p6, p0, LA/b;->m:LA/a;

    .line 37
    .line 38
    iput-object p7, p0, LA/b;->n:LA/c;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public serialize(Lc4/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "synthetic_id"

    .line 8
    .line 9
    iget-object v1, p0, LA/b;->e:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "app_type"

    .line 15
    .line 16
    iget-object v1, p0, LA/b;->i:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string/jumbo v0, "version"

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LA/b;->j:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {p1, v0, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string/jumbo v0, "user_agent"

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LA/b;->k:LA/e;

    .line 33
    .line 34
    invoke-interface {p1, v0, v1}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LA/b;->l:LA/d;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const-string v1, "pageview"

    .line 42
    .line 43
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, LA/b;->m:LA/a;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    const-string v1, "event"

    .line 51
    .line 52
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, LA/b;->n:LA/c;

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    const-string v1, "props"

    .line 60
    .line 61
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void
.end method
