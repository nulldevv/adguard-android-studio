.class public final LH/e;
.super Ljava/lang/Object;
.source "HttpCertificateAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/e$a;,
        LH/e$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0018\u0000 +2\u00020\u0001:\u0002-/B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJM\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u00142\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u00142\u0006\u0010\u0017\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ?\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u000e2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00180 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J%\u0010\'\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u00122\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00180$H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020\u0018\u00a2\u0006\u0004\u0008)\u0010*J\r\u0010+\u001a\u00020\u0018\u00a2\u0006\u0004\u0008+\u0010*J\r\u0010,\u001a\u00020\u0018\u00a2\u0006\u0004\u0008,\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u001a\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u0008018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u001a\u00105\u001a\u0008\u0012\u0004\u0012\u00020\u0012018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u00103R\u001a\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u0012018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u00103R\u0013\u00108\u001a\u0004\u0018\u00010\u00088F\u00a2\u0006\u0006\u001a\u0004\u00087\u0010\nR(\u0010>\u001a\u0004\u0018\u00010\u000e2\u0008\u00109\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008:\u0010;\"\u0004\u0008<\u0010=R(\u0010A\u001a\u0004\u0018\u00010\u000e2\u0008\u00109\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008?\u0010;\"\u0004\u0008@\u0010=\u00a8\u0006B"
    }
    d2 = {
        "LH/e;",
        "",
        "Lt1/B;",
        "storage",
        "Ls1/a;",
        "configurations",
        "<init>",
        "(Lt1/B;Ls1/a;)V",
        "LH/b;",
        "j",
        "()LH/b;",
        "LH/c;",
        "g",
        "()LH/c;",
        "",
        "alias",
        "Ljava/security/cert/X509Certificate;",
        "x509Certificate",
        "LH/a;",
        "certKeyPair",
        "Ly4/b;",
        "systemAliasOptionalHolder",
        "userAliasOptionalHolder",
        "certType",
        "Lm6/E;",
        "d",
        "(Ljava/lang/String;Ljava/security/cert/X509Certificate;LH/a;Ly4/b;Ly4/b;Ljava/lang/String;)V",
        "n",
        "()LH/a;",
        "m",
        "keyPair",
        "rootCaName",
        "Lkotlin/Function1;",
        "saveCertKeyPair",
        "l",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LH/a;",
        "Lkotlin/Function0;",
        "clearCertKeyPair",
        "",
        "r",
        "(LH/a;LB6/a;)Z",
        "o",
        "()V",
        "f",
        "e",
        "a",
        "Lt1/B;",
        "b",
        "Ls1/a;",
        "Lm2/a;",
        "c",
        "Lm2/a;",
        "certificateInfoBox",
        "personalCertKeyPairBox",
        "intermediateCertKeyPairBox",
        "i",
        "certificateInfo",
        "value",
        "h",
        "()Ljava/lang/String;",
        "p",
        "(Ljava/lang/String;)V",
        "certKeyPairInPem",
        "k",
        "q",
        "intermediateCertKeyPairInPem",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:LH/e$b;

.field public static final g:LF2/n;


# instance fields
.field public final a:Lt1/B;

.field public final b:Ls1/a;

.field public final c:Lm2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm2/a<",
            "LH/b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lm2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm2/a<",
            "LH/a;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lm2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm2/a<",
            "LH/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LH/e$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/e;->f:LH/e$b;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LH/e;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LH/e;->g:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lt1/B;Ls1/a;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string/jumbo v3, "storage"

    .line 8
    .line 9
    .line 10
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v3, "configurations"

    .line 14
    .line 15
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, LH/e;->a:Lt1/B;

    .line 22
    .line 23
    iput-object v2, v0, LH/e;->b:Ls1/a;

    .line 24
    .line 25
    new-instance v1, Lm2/a;

    .line 26
    .line 27
    new-instance v5, Lm2/b$a;

    .line 28
    .line 29
    const-wide/16 v2, 0x1388

    .line 30
    .line 31
    invoke-direct {v5, v2, v3}, Lm2/b$a;-><init>(J)V

    .line 32
    .line 33
    .line 34
    new-instance v8, LH/e$c;

    .line 35
    .line 36
    invoke-direct {v8, v0}, LH/e$c;-><init>(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 v9, 0x4

    .line 40
    const/4 v10, 0x0

    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    move-object v4, v1

    .line 44
    invoke-direct/range {v4 .. v10}, Lm2/a;-><init>(Lm2/b;ZZLB6/a;ILkotlin/jvm/internal/h;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, v0, LH/e;->c:Lm2/a;

    .line 48
    .line 49
    new-instance v1, Lm2/a;

    .line 50
    .line 51
    sget-object v3, Lm2/b$b;->b:Lm2/b$b;

    .line 52
    .line 53
    new-instance v15, LH/e$i;

    .line 54
    .line 55
    invoke-direct {v15, v0}, LH/e$i;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/16 v16, 0x6

    .line 59
    .line 60
    const/16 v17, 0x0

    .line 61
    .line 62
    const/4 v13, 0x0

    .line 63
    const/4 v14, 0x0

    .line 64
    move-object v11, v1

    .line 65
    move-object v12, v3

    .line 66
    invoke-direct/range {v11 .. v17}, Lm2/a;-><init>(Lm2/b;ZZLB6/a;ILkotlin/jvm/internal/h;)V

    .line 67
    .line 68
    .line 69
    iput-object v1, v0, LH/e;->d:Lm2/a;

    .line 70
    .line 71
    new-instance v1, Lm2/a;

    .line 72
    .line 73
    new-instance v6, LH/e$h;

    .line 74
    .line 75
    invoke-direct {v6, v0}, LH/e$h;-><init>(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const/4 v7, 0x6

    .line 79
    const/4 v8, 0x0

    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    move-object v2, v1

    .line 83
    invoke-direct/range {v2 .. v8}, Lm2/a;-><init>(Lm2/b;ZZLB6/a;ILkotlin/jvm/internal/h;)V

    .line 84
    .line 85
    .line 86
    iput-object v1, v0, LH/e;->e:Lm2/a;

    .line 87
    .line 88
    return-void
.end method

.method public static final synthetic a(LH/e;)LH/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LH/e;->j()LH/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LH/e;)LH/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LH/e;->m()LH/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(LH/e;)LH/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LH/e;->n()LH/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LH/a;Ly4/b;Ly4/b;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/security/cert/X509Certificate;",
            "LH/a;",
            "Ly4/b<",
            "Ljava/lang/String;",
            ">;",
            "Ly4/b<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    invoke-virtual {p3}, LH/a;->a()[B

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p3, v1

    .line 14
    :goto_0
    invoke-static {p3, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    sget-object p1, LH/e;->g:LF2/n;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-interface {p2}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance p3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string p4, "The encoded forms doesn\'t equals for "

    .line 36
    .line 37
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p4, " certificate "

    .line 44
    .line 45
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    sget-object p2, LH/e;->g:LF2/n;

    .line 60
    .line 61
    new-instance p3, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "The AdGuard "

    .line 67
    .line 68
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v0, " certificate is stored by alias: "

    .line 75
    .line 76
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    invoke-interface {p2, p3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const/4 p3, 0x0

    .line 90
    const/4 v0, 0x2

    .line 91
    const-string/jumbo v2, "system"

    .line 92
    .line 93
    .line 94
    invoke-static {p1, v2, p3, v0, v1}, LV7/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    const-string v0, "The "

    .line 99
    .line 100
    if-eqz p3, :cond_3

    .line 101
    .line 102
    invoke-virtual {p4}, Ly4/b;->a()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    if-eqz p3, :cond_2

    .line 107
    .line 108
    new-instance p3, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string p5, " certificate has already been stored in system certificates"

    .line 120
    .line 121
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p3

    .line 128
    invoke-interface {p2, p3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    :cond_2
    invoke-virtual {p4, p1}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    invoke-virtual {p5}, Ly4/b;->a()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p3

    .line 139
    if-eqz p3, :cond_4

    .line 140
    .line 141
    new-instance p3, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p3, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string p4, " certificate has already been stored in user certificates"

    .line 153
    .line 154
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    invoke-interface {p2, p3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    :cond_4
    invoke-virtual {p5, p1}, Ly4/b;->d(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :goto_1
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, LH/e;->e:Lm2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm2/a;->g()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH/e;->c:Lm2/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lm2/a;->g()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LH/e;->a:Lt1/B;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Lt1/B;->i(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, LH/e;->d:Lm2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm2/a;->g()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH/e;->c:Lm2/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lm2/a;->g()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LH/e;->a:Lt1/B;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Lt1/B;->d(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final g()LH/c;
    .locals 19

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    sget-object v0, LH/e;->g:LF2/n;

    .line 4
    .line 5
    const-string v1, "Request \'find a CA certificate in the Key store\' received"

    .line 6
    .line 7
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v8, LH/e;->d:Lm2/a;

    .line 11
    .line 12
    invoke-virtual {v1}, Lm2/a;->b()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    move-object v9, v1

    .line 17
    check-cast v9, LH/a;

    .line 18
    .line 19
    iget-object v1, v8, LH/e;->e:Lm2/a;

    .line 20
    .line 21
    invoke-virtual {v1}, Lm2/a;->b()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v10, v1

    .line 26
    check-cast v10, LH/a;

    .line 27
    .line 28
    :try_start_0
    const-string v1, "AndroidCAStore"

    .line 29
    .line 30
    invoke-static {v1}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 31
    .line 32
    .line 33
    move-result-object v11

    .line 34
    const/4 v12, 0x0

    .line 35
    invoke-virtual {v11, v12}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v11}, Ljava/security/KeyStore;->aliases()Ljava/util/Enumeration;

    .line 39
    .line 40
    .line 41
    move-result-object v13

    .line 42
    const-string v1, "aliases(...)"

    .line 43
    .line 44
    invoke-static {v13, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v11}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const-string v1, "Let\'s find system and user certificates"

    .line 51
    .line 52
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance v0, Ly4/b;

    .line 56
    .line 57
    const/4 v14, 0x1

    .line 58
    invoke-direct {v0, v12, v14, v12}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 59
    .line 60
    .line 61
    new-instance v15, Ly4/b;

    .line 62
    .line 63
    invoke-direct {v15, v12, v14, v12}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 64
    .line 65
    .line 66
    new-instance v7, Ly4/b;

    .line 67
    .line 68
    invoke-direct {v7, v12, v14, v12}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 69
    .line 70
    .line 71
    new-instance v6, Ly4/b;

    .line 72
    .line 73
    invoke-direct {v6, v12, v14, v12}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 74
    .line 75
    .line 76
    :goto_0
    invoke-interface {v13}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_0

    .line 81
    .line 82
    invoke-virtual {v0}, Ly4/b;->a()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_1

    .line 87
    .line 88
    invoke-virtual {v15}, Ly4/b;->a()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_1

    .line 93
    .line 94
    invoke-virtual {v7}, Ly4/b;->a()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_1

    .line 99
    .line 100
    invoke-virtual {v6}, Ly4/b;->a()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    if-nez v1, :cond_0

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_0
    move-object/from16 v17, v6

    .line 108
    .line 109
    move-object/from16 v18, v7

    .line 110
    .line 111
    goto/16 :goto_4

    .line 112
    .line 113
    :catchall_0
    move-exception v0

    .line 114
    goto/16 :goto_5

    .line 115
    .line 116
    :cond_1
    :goto_1
    invoke-interface {v13}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    move-object v2, v1

    .line 121
    check-cast v2, Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v11, v2}, Ljava/security/KeyStore;->getCertificate(Ljava/lang/String;)Ljava/security/cert/Certificate;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    instance-of v3, v1, Ljava/security/cert/X509Certificate;

    .line 128
    .line 129
    if-eqz v3, :cond_2

    .line 130
    .line 131
    check-cast v1, Ljava/security/cert/X509Certificate;

    .line 132
    .line 133
    move-object v3, v1

    .line 134
    goto :goto_2

    .line 135
    :cond_2
    move-object v3, v12

    .line 136
    :goto_2
    if-nez v3, :cond_3

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    invoke-virtual {v3}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-interface {v1}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v4, v8, LH/e;->b:Ls1/a;

    .line 151
    .line 152
    invoke-interface {v4}, Ls1/a;->f()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-static {v1, v4, v14}, LV7/o;->N(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-eqz v4, :cond_5

    .line 161
    .line 162
    invoke-static {v2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    const-string v16, "personal"

    .line 166
    .line 167
    move-object/from16 v1, p0

    .line 168
    .line 169
    move-object v4, v9

    .line 170
    move-object v5, v15

    .line 171
    move-object/from16 v17, v6

    .line 172
    .line 173
    move-object v6, v0

    .line 174
    move-object/from16 v18, v7

    .line 175
    .line 176
    move-object/from16 v7, v16

    .line 177
    .line 178
    invoke-virtual/range {v1 .. v7}, LH/e;->d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LH/a;Ly4/b;Ly4/b;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_4
    :goto_3
    move-object/from16 v6, v17

    .line 182
    .line 183
    move-object/from16 v7, v18

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_5
    move-object/from16 v17, v6

    .line 187
    .line 188
    move-object/from16 v18, v7

    .line 189
    .line 190
    iget-object v4, v8, LH/e;->b:Ls1/a;

    .line 191
    .line 192
    invoke-interface {v4}, Ls1/a;->j()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-static {v1, v4, v14}, LV7/o;->N(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_4

    .line 201
    .line 202
    invoke-static {v2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    const-string v7, "intermediate"

    .line 206
    .line 207
    move-object/from16 v1, p0

    .line 208
    .line 209
    move-object v4, v10

    .line 210
    move-object/from16 v5, v17

    .line 211
    .line 212
    move-object/from16 v6, v18

    .line 213
    .line 214
    invoke-virtual/range {v1 .. v7}, LH/e;->d(Ljava/lang/String;Ljava/security/cert/X509Certificate;LH/a;Ly4/b;Ly4/b;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    goto :goto_3

    .line 218
    :goto_4
    new-instance v1, LH/e$a;

    .line 219
    .line 220
    invoke-virtual {v0}, Ly4/b;->a()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual/range {v18 .. v18}, Ly4/b;->a()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    check-cast v2, Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {v15}, Ly4/b;->a()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    check-cast v3, Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual/range {v17 .. v17}, Ly4/b;->a()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    check-cast v4, Ljava/lang/String;

    .line 243
    .line 244
    invoke-direct {v1, v0, v2, v3, v4}, LH/e$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1}, LH/e$a;->a()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v1}, LH/e$a;->b()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v1}, LH/e$a;->c()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-virtual {v1}, LH/e$a;->d()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    sget-object v4, LH/e;->g:LF2/n;

    .line 264
    .line 265
    new-instance v5, Ljava/lang/StringBuilder;

    .line 266
    .line 267
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 268
    .line 269
    .line 270
    const-string v6, "Found certificate aliases: personalUser=["

    .line 271
    .line 272
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    const-string v6, "] intermediateUser=["

    .line 279
    .line 280
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    const-string v6, "] personalSystem=["

    .line 287
    .line 288
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    const-string v6, "] intermediateSystem=["

    .line 295
    .line 296
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const-string v6, "]"

    .line 303
    .line 304
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-interface {v4, v5}, LF2/n;->info(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    if-eqz v3, :cond_6

    .line 315
    .line 316
    if-eqz v0, :cond_6

    .line 317
    .line 318
    if-eqz v1, :cond_6

    .line 319
    .line 320
    if-eqz v2, :cond_6

    .line 321
    .line 322
    sget-object v0, LH/c;->PersonalInSystemAndUserStorageIntermediateInSystemAndUserStorage:LH/c;

    .line 323
    .line 324
    return-object v0

    .line 325
    :cond_6
    if-eqz v3, :cond_7

    .line 326
    .line 327
    if-eqz v1, :cond_7

    .line 328
    .line 329
    if-eqz v2, :cond_7

    .line 330
    .line 331
    sget-object v0, LH/c;->PersonalInSystemStorageIntermediateInSystemAndUserStorage:LH/c;

    .line 332
    .line 333
    return-object v0

    .line 334
    :cond_7
    if-eqz v0, :cond_8

    .line 335
    .line 336
    if-eqz v1, :cond_8

    .line 337
    .line 338
    if-eqz v2, :cond_8

    .line 339
    .line 340
    sget-object v0, LH/c;->PersonalInUserStorageIntermediateInSystemAndUserStorage:LH/c;

    .line 341
    .line 342
    return-object v0

    .line 343
    :cond_8
    if-eqz v3, :cond_9

    .line 344
    .line 345
    if-eqz v0, :cond_9

    .line 346
    .line 347
    if-eqz v1, :cond_9

    .line 348
    .line 349
    sget-object v0, LH/c;->PersonalInSystemAndUserStorageIntermediateInSystemStorage:LH/c;

    .line 350
    .line 351
    return-object v0

    .line 352
    :cond_9
    if-eqz v3, :cond_a

    .line 353
    .line 354
    if-eqz v0, :cond_a

    .line 355
    .line 356
    if-eqz v2, :cond_a

    .line 357
    .line 358
    sget-object v0, LH/c;->PersonalInSystemAndUserStorageIntermediateInUserStorage:LH/c;

    .line 359
    .line 360
    return-object v0

    .line 361
    :cond_a
    if-eqz v1, :cond_b

    .line 362
    .line 363
    if-eqz v2, :cond_b

    .line 364
    .line 365
    sget-object v0, LH/c;->PersonalNotInstalledIntermediateInSystemAndUserStorage:LH/c;

    .line 366
    .line 367
    return-object v0

    .line 368
    :cond_b
    if-eqz v3, :cond_c

    .line 369
    .line 370
    if-eqz v1, :cond_c

    .line 371
    .line 372
    sget-object v0, LH/c;->PersonalInSystemStorageIntermediateInSystemStorage:LH/c;

    .line 373
    .line 374
    return-object v0

    .line 375
    :cond_c
    if-eqz v0, :cond_d

    .line 376
    .line 377
    if-eqz v1, :cond_d

    .line 378
    .line 379
    sget-object v0, LH/c;->PersonalInUserStorageIntermediateInSystemStorage:LH/c;

    .line 380
    .line 381
    return-object v0

    .line 382
    :cond_d
    if-eqz v3, :cond_e

    .line 383
    .line 384
    if-eqz v2, :cond_e

    .line 385
    .line 386
    sget-object v0, LH/c;->PersonalInSystemStorageIntermediateInUserStorage:LH/c;

    .line 387
    .line 388
    return-object v0

    .line 389
    :cond_e
    if-eqz v0, :cond_f

    .line 390
    .line 391
    if-eqz v2, :cond_f

    .line 392
    .line 393
    sget-object v0, LH/c;->PersonalInUserStorageIntermediateInUserStorage:LH/c;

    .line 394
    .line 395
    return-object v0

    .line 396
    :cond_f
    if-eqz v3, :cond_10

    .line 397
    .line 398
    if-eqz v0, :cond_10

    .line 399
    .line 400
    sget-object v0, LH/c;->PersonalInSystemAndUserStorageIntermediateNotInstalled:LH/c;

    .line 401
    .line 402
    return-object v0

    .line 403
    :cond_10
    if-eqz v1, :cond_11

    .line 404
    .line 405
    sget-object v0, LH/c;->PersonalNotInstalledIntermediateInSystemStorage:LH/c;

    .line 406
    .line 407
    return-object v0

    .line 408
    :cond_11
    if-eqz v2, :cond_12

    .line 409
    .line 410
    sget-object v0, LH/c;->PersonalNotInstalledIntermediateInUserStorage:LH/c;

    .line 411
    .line 412
    return-object v0

    .line 413
    :cond_12
    if-eqz v3, :cond_13

    .line 414
    .line 415
    sget-object v0, LH/c;->PersonalInSystemStorageIntermediateNotInstalled:LH/c;

    .line 416
    .line 417
    return-object v0

    .line 418
    :cond_13
    if-eqz v0, :cond_14

    .line 419
    .line 420
    sget-object v0, LH/c;->PersonalInUserStorageIntermediateNotInstalled:LH/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 421
    .line 422
    return-object v0

    .line 423
    :goto_5
    sget-object v1, LH/e;->g:LF2/n;

    .line 424
    .line 425
    const-string v2, "The error occurred while finding a certificate store type"

    .line 426
    .line 427
    invoke-interface {v1, v2, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 428
    .line 429
    .line 430
    :cond_14
    sget-object v0, LH/c;->PersonalNotInstalledIntermediateNotInstalled:LH/c;

    .line 431
    .line 432
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LH/e;->a:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final i()LH/b;
    .locals 1

    .line 1
    iget-object v0, p0, LH/e;->c:Lm2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm2/a;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LH/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j()LH/b;
    .locals 10

    .line 1
    invoke-virtual {p0}, LH/e;->g()LH/c;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    sget-object v0, LH/c;->PersonalNotInstalledIntermediateNotInstalled:LH/c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    return-object v2

    .line 11
    :cond_0
    iget-object v0, p0, LH/e;->d:Lm2/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lm2/a;->b()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    move-object v4, v0

    .line 18
    check-cast v4, LH/a;

    .line 19
    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    return-object v2

    .line 23
    :cond_1
    iget-object v0, p0, LH/e;->e:Lm2/a;

    .line 24
    .line 25
    invoke-virtual {v0}, Lm2/a;->b()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v6, v0

    .line 30
    check-cast v6, LH/a;

    .line 31
    .line 32
    if-nez v6, :cond_2

    .line 33
    .line 34
    return-object v2

    .line 35
    :cond_2
    new-instance v0, LH/e$d;

    .line 36
    .line 37
    invoke-direct {v0, p0}, LH/e$d;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v4, v0}, LH/e;->r(LH/a;LB6/a;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_a

    .line 45
    .line 46
    new-instance v0, LH/e$e;

    .line 47
    .line 48
    invoke-direct {v0, p0}, LH/e$e;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v6, v0}, LH/e;->r(LH/a;LB6/a;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_3

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_3
    invoke-virtual {v4}, LH/a;->b()[[B

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToKeyStoreEntry([[B)Ljava/security/KeyStore$PrivateKeyEntry;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/security/KeyStore$PrivateKeyEntry;->getCertificate()Ljava/security/cert/Certificate;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    move-object v0, v2

    .line 74
    :goto_0
    instance-of v3, v0, Ljava/security/cert/X509Certificate;

    .line 75
    .line 76
    if-eqz v3, :cond_5

    .line 77
    .line 78
    check-cast v0, Ljava/security/cert/X509Certificate;

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_5
    move-object v0, v2

    .line 82
    :goto_1
    if-nez v0, :cond_6

    .line 83
    .line 84
    return-object v2

    .line 85
    :cond_6
    invoke-virtual {v6}, LH/a;->b()[[B

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-static {v3}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToKeyStoreEntry([[B)Ljava/security/KeyStore$PrivateKeyEntry;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-eqz v3, :cond_7

    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/security/KeyStore$PrivateKeyEntry;->getCertificate()Ljava/security/cert/Certificate;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    goto :goto_2

    .line 100
    :cond_7
    move-object v3, v2

    .line 101
    :goto_2
    instance-of v5, v3, Ljava/security/cert/X509Certificate;

    .line 102
    .line 103
    if-eqz v5, :cond_8

    .line 104
    .line 105
    check-cast v3, Ljava/security/cert/X509Certificate;

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_8
    move-object v3, v2

    .line 109
    :goto_3
    if-nez v3, :cond_9

    .line 110
    .line 111
    return-object v2

    .line 112
    :cond_9
    new-instance v8, LH/b;

    .line 113
    .line 114
    iget-object v2, p0, LH/e;->b:Ls1/a;

    .line 115
    .line 116
    invoke-interface {v2}, Ls1/a;->f()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    iget-object v5, p0, LH/e;->b:Ls1/a;

    .line 121
    .line 122
    invoke-interface {v5}, Ls1/a;->j()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->getNotAfter()Ljava/util/Date;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-virtual {v3}, Ljava/security/cert/X509Certificate;->getNotAfter()Ljava/util/Date;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    move-object v0, v8

    .line 135
    move-object v3, v5

    .line 136
    move-object v5, v7

    .line 137
    move-object v7, v9

    .line 138
    invoke-direct/range {v0 .. v7}, LH/b;-><init>(LH/c;Ljava/lang/String;Ljava/lang/String;LH/a;Ljava/util/Date;LH/a;Ljava/util/Date;)V

    .line 139
    .line 140
    .line 141
    return-object v8

    .line 142
    :cond_a
    :goto_4
    return-object v2
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LH/e;->a:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/B;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LH/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Lm6/E;",
            ">;)",
            "LH/a;"
        }
    .end annotation

    .line 1
    :try_start_0
    sget-object v0, LH/e;->g:LF2/n;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Let\'s get a "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, " CertKey pair from PEM"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    const-string v1, "The "

    .line 29
    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    :try_start_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v3, " CertKey pair is found in Storage, let\'s reuse it"

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v0, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p2}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairFromPEM(Ljava/lang/String;)[[B

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-eqz p2, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, " CertKey pair not found in Storage, let\'s generate it and use to extract date from PEM"

    .line 74
    .line 75
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-interface {v0, p2}, LF2/n;->info(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p3}, Lcom/adguard/corelibs/proxy/ProxyUtils;->generateCACertKeyPair(Ljava/lang/String;)[[B

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-static {p2}, Lcom/adguard/corelibs/proxy/ProxyUtils;->certKeyPairToPEM([[B)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    const-string v0, "certKeyPairToPEM(...)"

    .line 94
    .line 95
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p4, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    :goto_0
    new-instance p3, LH/a;

    .line 102
    .line 103
    invoke-static {p2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-direct {p3, p2}, LH/a;-><init>([[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    .line 108
    .line 109
    return-object p3

    .line 110
    :catchall_0
    sget-object p2, LH/e;->g:LF2/n;

    .line 111
    .line 112
    new-instance p3, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string p4, "The error occurred while generate "

    .line 118
    .line 119
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string p1, " CA certificate and private key"

    .line 126
    .line 127
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-interface {p2, p1}, LF2/n;->error(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const/4 p1, 0x0

    .line 138
    return-object p1
.end method

.method public final m()LH/a;
    .locals 4

    .line 1
    invoke-virtual {p0}, LH/e;->k()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LH/e;->b:Ls1/a;

    .line 6
    .line 7
    invoke-interface {v1}, Ls1/a;->j()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, LH/e$f;

    .line 12
    .line 13
    invoke-direct {v2, p0}, LH/e$f;-><init>(LH/e;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "intermediate"

    .line 17
    .line 18
    invoke-virtual {p0, v3, v0, v1, v2}, LH/e;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LH/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final n()LH/a;
    .locals 4

    .line 1
    invoke-virtual {p0}, LH/e;->h()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LH/e;->b:Ls1/a;

    .line 6
    .line 7
    invoke-interface {v1}, Ls1/a;->f()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, LH/e$g;

    .line 12
    .line 13
    invoke-direct {v2, p0}, LH/e$g;-><init>(LH/e;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "personal"

    .line 17
    .line 18
    invoke-virtual {p0, v3, v0, v1, v2}, LH/e;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LH/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final o()V
    .locals 1

    .line 1
    iget-object v0, p0, LH/e;->c:Lm2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm2/a;->g()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LH/e;->a:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt1/B;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final q(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LH/e;->a:Lt1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt1/B;->i(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r(LH/a;LB6/a;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/a;",
            "LB6/a<",
            "Lm6/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LH/a;->a()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LH/a;->c()[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, Lcom/adguard/corelibs/proxy/ProxyUtils;->validateCertKeyPair([B[B)Lcom/adguard/corelibs/proxy/ProxyUtils$CAValidationStatus;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lcom/adguard/corelibs/proxy/ProxyUtils$CAValidationStatus;->OK:Lcom/adguard/corelibs/proxy/ProxyUtils$CAValidationStatus;

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, LB6/a;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_1
    return p1
.end method
