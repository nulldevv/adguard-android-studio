.class public abstract Lj6/j;
.super Ljava/lang/Object;
.source "ParametersParser.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj6/j$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<SerializationT::",
        "Lj6/q;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lr6/a;

.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TSerializationT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lr6/a;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr6/a;",
            "Ljava/lang/Class<",
            "TSerializationT;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lj6/j;->a:Lr6/a;

    .line 4
    iput-object p2, p0, Lj6/j;->b:Ljava/lang/Class;

    return-void
.end method

.method public synthetic constructor <init>(Lr6/a;Ljava/lang/Class;Lj6/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lj6/j;-><init>(Lr6/a;Ljava/lang/Class;)V

    return-void
.end method

.method public static a(Lj6/j$b;Lr6/a;Ljava/lang/Class;)Lj6/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<SerializationT::",
            "Lj6/q;",
            ">(",
            "Lj6/j$b<",
            "TSerializationT;>;",
            "Lr6/a;",
            "Ljava/lang/Class<",
            "TSerializationT;>;)",
            "Lj6/j<",
            "TSerializationT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lj6/j$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, Lj6/j$a;-><init>(Lr6/a;Ljava/lang/Class;Lj6/j$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final b()Lr6/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lj6/j;->a:Lr6/a;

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
    iget-object v0, p0, Lj6/j;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method
