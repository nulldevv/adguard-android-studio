.class public final Lm5/k;
.super Ljava/lang/Object;
.source "EngineFactory.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm5/k$b;,
        Lm5/k$d;,
        Lm5/k$c;,
        Lm5/k$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T_WRAPPER::",
        "Lm5/l<",
        "TJcePrimitiveT;>;JcePrimitiveT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final b:Lm5/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k<",
            "Lm5/l$a;",
            "Ljavax/crypto/Cipher;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Lm5/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k<",
            "Lm5/l$e;",
            "Ljavax/crypto/Mac;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Lm5/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k<",
            "Lm5/l$g;",
            "Ljava/security/Signature;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Lm5/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k<",
            "Lm5/l$f;",
            "Ljava/security/MessageDigest;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Lm5/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k<",
            "Lm5/l$b;",
            "Ljavax/crypto/KeyAgreement;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:Lm5/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k<",
            "Lm5/l$d;",
            "Ljava/security/KeyPairGenerator;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Lm5/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k<",
            "Lm5/l$c;",
            "Ljava/security/KeyFactory;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lm5/k$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/k$e<",
            "TJcePrimitiveT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm5/k;

    .line 2
    .line 3
    new-instance v1, Lm5/l$a;

    .line 4
    .line 5
    invoke-direct {v1}, Lm5/l$a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lm5/k;-><init>(Lm5/l;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lm5/k;->b:Lm5/k;

    .line 12
    .line 13
    new-instance v0, Lm5/k;

    .line 14
    .line 15
    new-instance v1, Lm5/l$e;

    .line 16
    .line 17
    invoke-direct {v1}, Lm5/l$e;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1}, Lm5/k;-><init>(Lm5/l;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lm5/k;->c:Lm5/k;

    .line 24
    .line 25
    new-instance v0, Lm5/k;

    .line 26
    .line 27
    new-instance v1, Lm5/l$g;

    .line 28
    .line 29
    invoke-direct {v1}, Lm5/l$g;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-direct {v0, v1}, Lm5/k;-><init>(Lm5/l;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lm5/k;->d:Lm5/k;

    .line 36
    .line 37
    new-instance v0, Lm5/k;

    .line 38
    .line 39
    new-instance v1, Lm5/l$f;

    .line 40
    .line 41
    invoke-direct {v1}, Lm5/l$f;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, v1}, Lm5/k;-><init>(Lm5/l;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lm5/k;->e:Lm5/k;

    .line 48
    .line 49
    new-instance v0, Lm5/k;

    .line 50
    .line 51
    new-instance v1, Lm5/l$b;

    .line 52
    .line 53
    invoke-direct {v1}, Lm5/l$b;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-direct {v0, v1}, Lm5/k;-><init>(Lm5/l;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lm5/k;->f:Lm5/k;

    .line 60
    .line 61
    new-instance v0, Lm5/k;

    .line 62
    .line 63
    new-instance v1, Lm5/l$d;

    .line 64
    .line 65
    invoke-direct {v1}, Lm5/l$d;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-direct {v0, v1}, Lm5/k;-><init>(Lm5/l;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lm5/k;->g:Lm5/k;

    .line 72
    .line 73
    new-instance v0, Lm5/k;

    .line 74
    .line 75
    new-instance v1, Lm5/l$c;

    .line 76
    .line 77
    invoke-direct {v1}, Lm5/l$c;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-direct {v0, v1}, Lm5/k;-><init>(Lm5/l;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lm5/k;->h:Lm5/k;

    .line 84
    .line 85
    return-void
.end method

.method public constructor <init>(Lm5/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT_WRAPPER;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lc5/b;->c()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lm5/k$d;

    .line 12
    .line 13
    invoke-direct {v0, p1, v1}, Lm5/k$d;-><init>(Lm5/l;Lm5/k$a;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lm5/k;->a:Lm5/k$e;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lm5/y;->b()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lm5/k$b;

    .line 26
    .line 27
    invoke-direct {v0, p1, v1}, Lm5/k$b;-><init>(Lm5/l;Lm5/k$a;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lm5/k;->a:Lm5/k$e;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance v0, Lm5/k$c;

    .line 34
    .line 35
    invoke-direct {v0, p1, v1}, Lm5/k$c;-><init>(Lm5/l;Lm5/k$a;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lm5/k;->a:Lm5/k$e;

    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public static varargs b([Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/security/Provider;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    aget-object v3, p0, v2

    .line 11
    .line 12
    invoke-static {v3}, Ljava/security/Security;->getProvider(Ljava/lang/String;)Ljava/security/Provider;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TJcePrimitiveT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm5/k;->a:Lm5/k$e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lm5/k$e;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
