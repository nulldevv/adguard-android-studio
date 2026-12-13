.class public Ls8/d;
.super Ljava/lang/Object;
.source "SubstituteLoggingEvent.java"

# interfaces
.implements Ls8/c;


# instance fields
.field public a:Ls8/b;

.field public b:Lr8/f;

.field public c:Ljava/lang/String;

.field public d:Lt8/j;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:[Ljava/lang/Object;

.field public h:J

.field public i:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Lt8/j;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d;->d:Lt8/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public b([Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->g:[Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public c(Ls8/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->a:Ls8/b;

    .line 2
    .line 3
    return-void
.end method

.method public d(Lt8/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->d:Lt8/j;

    .line 2
    .line 3
    return-void
.end method

.method public e(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public f(Lr8/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->b:Lr8/f;

    .line 2
    .line 3
    return-void
.end method

.method public g(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public getArgumentArray()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d;->g:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLevel()Ls8/b;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d;->a:Ls8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMarker()Lr8/f;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d;->b:Lr8/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getThrowable()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d;->i:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public i(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls8/d;->i:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-void
.end method

.method public j(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Ls8/d;->h:J

    .line 2
    .line 3
    return-void
.end method
