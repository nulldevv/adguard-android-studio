.class public final LA/e;
.super Ljava/lang/Object;
.source "EventUserAgent.kt"

# interfaces
.implements LX3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0019\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0017"
    }
    d2 = {
        "LA/e;",
        "LX3/b;",
        "LA/f;",
        "device",
        "LA/g;",
        "os",
        "<init>",
        "(LA/f;LA/g;)V",
        "Lc4/b;",
        "view",
        "Le7/E;",
        "serialize",
        "(Lc4/b;)V",
        "e",
        "LA/f;",
        "getDevice",
        "()LA/f;",
        "i",
        "LA/g;",
        "getOs",
        "()LA/g;",
        "j",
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
.field public static final j:LA/e$a;


# instance fields
.field public final e:LA/f;

.field public final i:LA/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LA/e;->j:LA/e$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LA/f;LA/g;)V
    .locals 1

    .line 1
    const-string v0, "os"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LA/e;->e:LA/f;

    .line 10
    .line 11
    iput-object p2, p0, LA/e;->i:LA/g;

    .line 12
    .line 13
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
    iget-object v0, p0, LA/e;->e:LA/f;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v1, "device"

    .line 12
    .line 13
    invoke-interface {p1, v1, v0}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    const-string v0, "os"

    .line 17
    .line 18
    iget-object v1, p0, LA/e;->i:LA/g;

    .line 19
    .line 20
    invoke-interface {p1, v0, v1}, Lc4/b;->c(Ljava/lang/String;LX3/b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
