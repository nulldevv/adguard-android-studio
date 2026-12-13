.class public Lm5/k$c;
.super Ljava/lang/Object;
.source "EngineFactory.java"

# interfaces
.implements Lm5/k$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm5/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<JcePrimitiveT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lm5/k$e<",
        "TJcePrimitiveT;>;"
    }
.end annotation


# instance fields
.field public final a:Lm5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/l<",
            "TJcePrimitiveT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lm5/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm5/l<",
            "TJcePrimitiveT;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lm5/k$c;->a:Lm5/l;

    return-void
.end method

.method public synthetic constructor <init>(Lm5/l;Lm5/k$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm5/k$c;-><init>(Lm5/l;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TJcePrimitiveT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm5/k$c;->a:Lm5/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, p1, v1}, Lm5/l;->a(Ljava/lang/String;Ljava/security/Provider;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method
