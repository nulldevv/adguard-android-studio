.class public final Lg6/b$a;
.super LX5/g$b;
.source "ComputationScheduler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final e:Lb6/c;

.field public final i:LY5/a;

.field public final j:Lb6/c;

.field public final k:Lg6/b$c;

.field public volatile l:Z


# direct methods
.method public constructor <init>(Lg6/b$c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LX5/g$b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg6/b$a;->k:Lg6/b$c;

    .line 5
    .line 6
    new-instance p1, Lb6/c;

    .line 7
    .line 8
    invoke-direct {p1}, Lb6/c;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lg6/b$a;->e:Lb6/c;

    .line 12
    .line 13
    new-instance v0, LY5/a;

    .line 14
    .line 15
    invoke-direct {v0}, LY5/a;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lg6/b$a;->i:LY5/a;

    .line 19
    .line 20
    new-instance v1, Lb6/c;

    .line 21
    .line 22
    invoke-direct {v1}, Lb6/c;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lg6/b$a;->j:Lb6/c;

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Lb6/c;->b(LY5/b;)Z

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lb6/c;->b(LY5/b;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Runnable;)LY5/b;
    .locals 6

    .line 1
    iget-boolean v0, p0, Lg6/b$a;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lb6/b;->INSTANCE:Lb6/b;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Lg6/b$a;->k:Lg6/b$c;

    .line 9
    .line 10
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    iget-object v5, p0, Lg6/b$a;->e:Lb6/c;

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    move-object v1, p1

    .line 17
    invoke-virtual/range {v0 .. v5}, Lg6/g;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;LY5/c;)Lg6/j;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LY5/b;
    .locals 6

    .line 1
    iget-boolean v0, p0, Lg6/b$a;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lb6/b;->INSTANCE:Lb6/b;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Lg6/b$a;->k:Lg6/b$c;

    .line 9
    .line 10
    iget-object v5, p0, Lg6/b$a;->i:LY5/a;

    .line 11
    .line 12
    move-object v1, p1

    .line 13
    move-wide v2, p2

    .line 14
    move-object v4, p4

    .line 15
    invoke-virtual/range {v0 .. v5}, Lg6/g;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;LY5/c;)Lg6/j;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg6/b$a;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lg6/b$a;->l:Z

    .line 7
    .line 8
    iget-object v0, p0, Lg6/b$a;->j:Lb6/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Lb6/c;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
