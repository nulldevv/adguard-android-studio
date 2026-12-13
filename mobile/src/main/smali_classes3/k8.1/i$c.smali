.class public abstract Lk8/i$c;
.super Lk8/i$b;
.source "GeneratedMessageLite.java"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk8/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lk8/i$d<",
        "TMessageType;>;BuilderType:",
        "Lk8/i$c<",
        "TMessageType;TBuilderType;>;>",
        "Lk8/i$b<",
        "TMessageType;TBuilderType;>;",
        "Lk8/r;"
    }
.end annotation


# instance fields
.field public i:Lk8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/h<",
            "Lk8/i$e;",
            ">;"
        }
    .end annotation
.end field

.field public j:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lk8/i$b;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lk8/h;->g()Lk8/h;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lk8/i$c;->i:Lk8/h;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic n(Lk8/i$c;)Lk8/h;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk8/i$c;->o()Lk8/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/i$c;->p()Lk8/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic g()Lk8/a$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/i$c;->p()Lk8/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic j()Lk8/i$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/i$c;->p()Lk8/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final o()Lk8/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk8/h<",
            "Lk8/i$e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk8/i$c;->i:Lk8/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk8/h;->q()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lk8/i$c;->j:Z

    .line 8
    .line 9
    iget-object v0, p0, Lk8/i$c;->i:Lk8/h;

    .line 10
    .line 11
    return-object v0
.end method

.method public p()Lk8/i$c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TBuilderType;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "This is supposed to be overridden by subclasses."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final q()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lk8/i$c;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lk8/i$c;->i:Lk8/h;

    .line 6
    .line 7
    invoke-virtual {v0}, Lk8/h;->b()Lk8/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lk8/i$c;->i:Lk8/h;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lk8/i$c;->j:Z

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final r(Lk8/i$d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TMessageType;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk8/i$c;->q()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lk8/i$c;->i:Lk8/h;

    .line 5
    .line 6
    invoke-static {p1}, Lk8/i$d;->q(Lk8/i$d;)Lk8/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lk8/h;->r(Lk8/h;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
