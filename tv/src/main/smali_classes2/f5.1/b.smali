.class public abstract Lf5/b;
.super Ljava/lang/Object;
.source "KeyParser.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf5/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<SerializationT::",
        "Lf5/q;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ln5/a;

.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TSerializationT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ln5/a;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln5/a;",
            "Ljava/lang/Class<",
            "TSerializationT;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lf5/b;->a:Ln5/a;

    .line 4
    iput-object p2, p0, Lf5/b;->b:Ljava/lang/Class;

    return-void
.end method

.method public synthetic constructor <init>(Ln5/a;Ljava/lang/Class;Lf5/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf5/b;-><init>(Ln5/a;Ljava/lang/Class;)V

    return-void
.end method

.method public static a(Lf5/b$b;Ln5/a;Ljava/lang/Class;)Lf5/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<SerializationT::",
            "Lf5/q;",
            ">(",
            "Lf5/b$b<",
            "TSerializationT;>;",
            "Ln5/a;",
            "Ljava/lang/Class<",
            "TSerializationT;>;)",
            "Lf5/b<",
            "TSerializationT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lf5/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, Lf5/b$a;-><init>(Ln5/a;Ljava/lang/Class;Lf5/b$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final b()Ln5/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lf5/b;->a:Ln5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TSerializationT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf5/b;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract d(Lf5/q;LX4/y;)LX4/g;
    .param p2    # LX4/y;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TSerializationT;",
            "LX4/y;",
            ")",
            "LX4/g;"
        }
    .end annotation
.end method
