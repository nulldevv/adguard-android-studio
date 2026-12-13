.class public interface abstract LP3/r;
.super Ljava/lang/Object;
.source "HttpBuilder.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP3/r$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B::",
        "LP3/r<",
        "*+TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008g\u0018\u0000 \t*\u0004\u0008\u0000\u0010\u0001*\u0014\u0008\u0001\u0010\u0002 \u0001*\u000c\u0012\u0002\u0008\u0003\u0012\u0004\u0012\u00028\u00010\u00002\u00020\u0003:\u0001\tJ\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\u0008\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\t\u0010\u0007J\u0017\u0010\u000c\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u000f\u0010\rJ\u001f\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "LP3/r;",
        "T",
        "B",
        "",
        "",
        "baseUrl",
        "c",
        "(Ljava/lang/String;)LP3/r;",
        "fallbackDomain",
        "a",
        "",
        "readTimeout",
        "f",
        "(I)LP3/r;",
        "socketTimeout",
        "e",
        "name",
        "value",
        "d",
        "(Ljava/lang/String;Ljava/lang/String;)LP3/r;",
        "",
        "onlyOnSuccess",
        "b",
        "(Z)LP3/r;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LP3/r$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LP3/r$a;->a:LP3/r$a;

    .line 2
    .line 3
    sput-object v0, LP3/r;->a:LP3/r$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/String;)LP3/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TB;"
        }
    .end annotation
.end method

.method public abstract b(Z)LP3/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TB;"
        }
    .end annotation
.end method

.method public abstract c(Ljava/lang/String;)LP3/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TB;"
        }
    .end annotation
.end method

.method public abstract d(Ljava/lang/String;Ljava/lang/String;)LP3/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")TB;"
        }
    .end annotation
.end method

.method public abstract e(I)LP3/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation
.end method

.method public abstract f(I)LP3/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation
.end method
