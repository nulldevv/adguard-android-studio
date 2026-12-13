.class public Lj6/b$a;
.super Lj6/b;
.source "KeyParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj6/b;->a(Lj6/b$b;Lr6/a;Ljava/lang/Class;)Lj6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/b<",
        "TSerializationT;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lj6/b$b;


# direct methods
.method public constructor <init>(Lr6/a;Ljava/lang/Class;Lj6/b$b;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lj6/b$a;->c:Lj6/b$b;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lj6/b;-><init>(Lr6/a;Ljava/lang/Class;Lj6/b$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public d(Lj6/q;Lb6/y;)Lb6/g;
    .locals 1
    .param p2    # Lb6/y;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TSerializationT;",
            "Lb6/y;",
            ")",
            "Lb6/g;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj6/b$a;->c:Lj6/b$b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lj6/b$b;->a(Lj6/q;Lb6/y;)Lb6/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
