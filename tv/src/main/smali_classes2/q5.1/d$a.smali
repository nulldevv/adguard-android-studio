.class public Lq5/d$a;
.super Ljava/lang/Object;
.source "HighLevelEncoder.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq5/d;->a()Lr5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lq5/f;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lq5/d;


# direct methods
.method public constructor <init>(Lq5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq5/d$a;->e:Lq5/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lq5/f;Lq5/f;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Lq5/f;->f()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2}, Lq5/f;->f()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    sub-int/2addr p1, p2

    .line 10
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lq5/f;

    .line 2
    .line 3
    check-cast p2, Lq5/f;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lq5/d$a;->a(Lq5/f;Lq5/f;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
