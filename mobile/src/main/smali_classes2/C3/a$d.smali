.class public final LC3/a$d;
.super Ljava/lang/Object;
.source "AsyncLoggerDecorator.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0082\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "LC3/a$d;",
        "",
        "",
        "threadName",
        "Lkotlin/Function1;",
        "Le7/E;",
        "block",
        "<init>",
        "(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V",
        "b",
        "()V",
        "",
        "a",
        "()Z",
        "Ljava/lang/String;",
        "Lkotlin/jvm/functions/Function1;",
        "Lm3/c;",
        "c",
        "Lm3/c;",
        "claimed",
        "logging_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lm3/c;

.field public final synthetic d:LC3/a;


# direct methods
.method public constructor <init>(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "threadName"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LC3/a$d;->d:LC3/a;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, LC3/a$d;->a:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p3, p0, LC3/a$d;->b:Lkotlin/jvm/functions/Function1;

    .line 19
    .line 20
    new-instance p1, Lm3/c;

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-direct {p1, p2}, Lm3/c;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LC3/a$d;->c:Lm3/c;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget-object v0, p0, LC3/a$d;->c:Lm3/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lm3/c;->c(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    return v1
.end method

.method public final b()V
    .locals 4

    .line 1
    iget-object v0, p0, LC3/a$d;->c:Lm3/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lm3/c;->c(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LC3/a$d;->d:LC3/a;

    .line 11
    .line 12
    iget-object v2, p0, LC3/a$d;->a:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v3, p0, LC3/a$d;->b:Lkotlin/jvm/functions/Function1;

    .line 15
    .line 16
    invoke-static {v0, v2, v3, v1}, LC3/a;->r(LC3/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
