.class public abstract Lf5/j;
.super Ljava/lang/Object;
.source "ParametersParser.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf5/j$b;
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
    iput-object p1, p0, Lf5/j;->a:Ln5/a;

    .line 4
    iput-object p2, p0, Lf5/j;->b:Ljava/lang/Class;

    return-void
.end method

.method public synthetic constructor <init>(Ln5/a;Ljava/lang/Class;Lf5/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf5/j;-><init>(Ln5/a;Ljava/lang/Class;)V

    return-void
.end method

.method public static a(Lf5/j$b;Ln5/a;Ljava/lang/Class;)Lf5/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<SerializationT::",
            "Lf5/q;",
            ">(",
            "Lf5/j$b<",
            "TSerializationT;>;",
            "Ln5/a;",
            "Ljava/lang/Class<",
            "TSerializationT;>;)",
            "Lf5/j<",
            "TSerializationT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lf5/j$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, Lf5/j$a;-><init>(Ln5/a;Ljava/lang/Class;Lf5/j$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final b()Ln5/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lf5/j;->a:Ln5/a;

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
    iget-object v0, p0, Lf5/j;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method
