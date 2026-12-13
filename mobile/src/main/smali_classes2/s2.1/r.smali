.class public abstract Ls2/r;
.super Ljava/lang/Object;
.source "StoryArgs.kt"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls2/r$a;,
        Ls2/r$b;,
        Ls2/r$c;,
        Ls2/r$d;,
        Ls2/r$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001:\u0005\u0008\n\u000b\u000c\u0006B\u0011\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u0082\u0001\u0004\r\u000e\u000f\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Ls2/r;",
        "Ljava/io/Serializable;",
        "Ls2/r$b;",
        "key",
        "<init>",
        "(Ls2/r$b;)V",
        "e",
        "Ls2/r$b;",
        "a",
        "()Ls2/r$b;",
        "b",
        "c",
        "d",
        "Ls2/r$a;",
        "Ls2/r$c;",
        "Ls2/r$d;",
        "Ls2/r$e;",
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
.field public final e:Ls2/r$b;


# direct methods
.method public constructor <init>(Ls2/r$b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ls2/r;->e:Ls2/r$b;

    return-void
.end method

.method public synthetic constructor <init>(Ls2/r$b;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ls2/r;-><init>(Ls2/r$b;)V

    return-void
.end method


# virtual methods
.method public final a()Ls2/r$b;
    .locals 1

    .line 1
    iget-object v0, p0, Ls2/r;->e:Ls2/r$b;

    .line 2
    .line 3
    return-object v0
.end method
