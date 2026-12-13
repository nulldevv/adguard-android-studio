.class public final LQ8/b;
.super Lj7/a;
.source "AndroidExceptionPreHandler.kt"

# interfaces
.implements LP8/E;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LQ8/b;",
        "Lj7/a;",
        "LP8/E;",
        "<init>",
        "()V",
        "Lj7/g;",
        "context",
        "",
        "exception",
        "Le7/E;",
        "R",
        "(Lj7/g;Ljava/lang/Throwable;)V",
        "",
        "_preHandler",
        "Ljava/lang/Object;",
        "kotlinx-coroutines-android"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field private volatile _preHandler:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, LP8/E;->c:LP8/E$a;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lj7/a;-><init>(Lj7/g$c;)V

    .line 4
    .line 5
    .line 6
    iput-object p0, p0, LQ8/b;->_preHandler:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public R(Lj7/g;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
