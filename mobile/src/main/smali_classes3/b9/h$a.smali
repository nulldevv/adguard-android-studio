.class public Lb9/h$a;
.super Ljava/lang/Object;
.source "DocumentParser.java"

# interfaces
.implements Lg9/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb9/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lg9/d;


# direct methods
.method public constructor <init>(Lg9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/h$a;->a:Lg9/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Lg9/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/h$a;->a:Lg9/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/CharSequence;
    .locals 3

    .line 1
    iget-object v0, p0, Lb9/h$a;->a:Lg9/d;

    .line 2
    .line 3
    instance-of v1, v0, Lb9/r;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    check-cast v0, Lb9/r;

    .line 9
    .line 10
    invoke-virtual {v0}, Lb9/r;->i()Ljava/lang/CharSequence;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    return-object v2

    .line 21
    :cond_0
    return-object v0

    .line 22
    :cond_1
    return-object v2
.end method
