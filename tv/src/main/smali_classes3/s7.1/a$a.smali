.class public abstract Ls7/a$a;
.super Ljava/lang/Object;
.source "AbstractMessageLite.java"

# interfaces
.implements Ls7/q$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls7/a$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<BuilderType:",
        "Ls7/a$a;",
        ">",
        "Ljava/lang/Object;",
        "Ls7/q$a;"
    }
.end annotation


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

.method public static i(Ls7/q;)Ls7/w;
    .locals 1

    .line 1
    new-instance v0, Ls7/w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls7/w;-><init>(Ls7/q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public bridge synthetic W(Ls7/e;Ls7/g;)Ls7/q$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ls7/a$a;->h(Ls7/e;Ls7/g;)Ls7/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls7/a$a;->g()Ls7/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract g()Ls7/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TBuilderType;"
        }
    .end annotation
.end method

.method public abstract h(Ls7/e;Ls7/g;)Ls7/a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls7/e;",
            "Ls7/g;",
            ")TBuilderType;"
        }
    .end annotation
.end method
