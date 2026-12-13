.class public abstract Ls7/i$b;
.super Ls7/a$a;
.source "GeneratedMessageLite.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls7/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Ls7/i;",
        "BuilderType:",
        "Ls7/i$b;",
        ">",
        "Ls7/a$a<",
        "TBuilderType;>;"
    }
.end annotation


# instance fields
.field public e:Ls7/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ls7/a$a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ls7/d;->e:Ls7/d;

    .line 5
    .line 6
    iput-object v0, p0, Ls7/i$b;->e:Ls7/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls7/i$b;->j()Ls7/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic g()Ls7/a$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls7/i$b;->j()Ls7/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public j()Ls7/i$b;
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

.method public final k()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ls7/i$b;->e:Ls7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract l(Ls7/i;)Ls7/i$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TMessageType;)TBuilderType;"
        }
    .end annotation
.end method

.method public final m(Ls7/d;)Ls7/i$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls7/d;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ls7/i$b;->e:Ls7/d;

    .line 2
    .line 3
    return-object p0
.end method
