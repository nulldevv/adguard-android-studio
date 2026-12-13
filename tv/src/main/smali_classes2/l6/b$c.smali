.class public final Ll6/b$c;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ReplaySubject.java"

# interfaces
.implements LY5/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "LY5/b;"
    }
.end annotation


# instance fields
.field public final e:LX5/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LX5/f<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final i:Ll6/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll6/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public j:Ljava/lang/Object;

.field public volatile k:Z


# direct methods
.method public constructor <init>(LX5/f;Ll6/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX5/f<",
            "-TT;>;",
            "Ll6/b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll6/b$c;->e:LX5/f;

    .line 5
    .line 6
    iput-object p2, p0, Ll6/b$c;->i:Ll6/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll6/b$c;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ll6/b$c;->k:Z

    .line 7
    .line 8
    iget-object v0, p0, Ll6/b$c;->i:Ll6/b;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ll6/b;->n(Ll6/b$c;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
