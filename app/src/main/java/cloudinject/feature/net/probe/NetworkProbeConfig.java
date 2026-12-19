package com.cloudinject.feature.net.probe;

import cd.s4;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class NetworkProbeConfig {
    public static final String[] a;
    public static final String[] b;
    public static final b c;
    public static final b d;

    public enum Scope {
        API,
        JAR
    }

    public static final class b {
        public final Scope a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final String[] g;

        public String a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }

        public b(Scope scope, String str, String str2, String str3, String str4, String str5, String[] strArr) {
            this.a = scope;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
            this.g = strArr;
        }
    }

    static {
        String[] strArr = {"4c40b538fcf04fa033d20ac3435b6dc8360492b8e44b3f5cdbea7554f601cbbf3b58997564a1dbb6e5dc7805d7fecd63f7d4008038153c7bb48a2bb21b8b178c6f34ae7a6d4e0e11", "4c40b538fcf04fa045e5a480414aa52aeb5dbeab36ed218af31d179ed90c8b21d0d666a29236c89c790347222216660136ad74246682dcc014188215b226fead8be496c8279eaa09b4dbbf83d1f312c8"};
        a = strArr;
        String[] strArr2 = {"4c40b538fcf04fa041683c868a8c5de7360492b8e44b3f5cdbea7554f601cbbf3b58997564a1dbb6e5dc7805d7fecd63f7d4008038153c7bb48a2bb21b8b178c6f34ae7a6d4e0e11", "4c40b538fcf04fa063636ebce6f8718aeb5dbeab36ed218af31d179ed90c8b21d0d666a29236c89c790347222216660136ad74246682dcc014188215b226fead8be496c8279eaa09b4dbbf83d1f312c8"};
        b = strArr2;
        c = new b(Scope.API, "m", "api", "network_probe_api", "https://360mixup.com", "a34c85cf9497bf78a0921c96e85e3861551abb03b86739e3d62e8f373f665ebf5989cf883d0a9fc945635ce2ced045cb687efec116c3cc71b3eb83a9b66bcf4f8bf05385668e28e05e2e992ca58e921784e257df274109b864f168733e56625b80e24c161ba3cc2241ead47abe11cad8e629c4ca9e845d20524449374887613cf4018a7e79935e27f3be0d98c9b9d18d5e22bf07f8dc3258570e666186309364382821a20184defeb1af0c4912a97de77e3168c19fb9d57bc53130469c489e47a4a828ea72e743a9cbcccb80d432306e7ce2575fec3ff01e8aba3f12e424bac96ca8a3750406877c475f47057a81e6e009803ea5189bc84a0eea7fcfad3e7339411b61f40ba5ddf1469f185f00a69225692793a33db1cd7d33f32d8dafeaa4b11b0202d4ddc56d2c70d8550cb6733f022dd50464bdc743936524e87c522a71a3d980f34b8dbfadb55cc8fcba40602b4ebe56293115c14be2cc2def88072b7e399035e600e690863e3bc23cf6eeb1c91290562e053f280ce6d0baa5517dd3fbf323a839733b68d8af4408002f394b90e84592a449a24e0faf18714e4087c1c56e28ec2a50056d3f0feda8998caeb4b168ab74fe6bd2320b858b04b70cbe1cbfa9325e711ac09c3a9ae1b73b6cb20eec6daf23420627cd92784e5e360e95ae7427d111f764c64a2ad04cba1caddbfa46d9f0bc69cbc08df6833d6769fbecad2c8044f1586fb3bcb41373db03ea21040dc853d8b2fd8febb8841a95d274a003e59dcac879df82669969461be2490f448d4a574183541d2055accc009946548003b205c42c24bb0246437d3a6f25d4df472e", strArr);
        d = new b(Scope.JAR, s4.h, "jar", "network_probe_jar", "https://mkwindflow999.com", "a34c85cf9497bf788f166b4cffa8229f551abb03b86739e3d62e8f373f665ebfc0d5d5491d118156155af45c82ae6376987c93dee4d2b8b24c40b538fcf04fa02553da739fb2debe4da63f073fa14edc6ca8a3750406877ca28d15a143adcec870ca94ed7dd4f574e629c4ca9e845d200c8cb061e322f27c43fe19bf48841fbd1074947e93c418d095b5bbe5479f3b7476aca98d7182dfc0266d2d076d67cab06ee1f8fd247857be3c2c16a2cdd5ce0a7b06c0c13688f066f4018a7e79935e27f3be0d98c9b9d18d7ebc965f7cf92decf39a685be6da57a28549a7700ff98d37b63cfac971a9d970070caf8123c39b34b76b54d7bada4548f19b504ee8c7d3a757294ce5202fce643771002d3bd16f3dcd76d6e709ffb8b7a4a98ce6b97da68cc25d6534a0644f6883cd82d37f9053886e590f4bfff5b09b6f2839768fcc3dd15d88f19ad605d9c5dddb2143d0dfcd3be46105069f354bcb49375e8c8f703f22a8dee9de9e5bcf04a49bdad367fb1402604587f79ee39d67ba522a96e5c2fd0cf1d307120a18e4ce8aba30509e265c7bfa077ca5aa9b5de1ee426b0520d466261047e872bbf78c9d584cc29cdc3a4f765d91e6a33cef482ea0b6362eef43272c74b62cf42d2436b52c23fc6ea6937ac5e7094984b6cf8fb8e494daea4df69568f08b14911730a3a07101708de8349b8906e694c43298f5c810db326f5929cc91422d0fbe72127b2470f4b91d88746649e9b3cf7ed9a4f2901ef3e7c73ccbfea9788ba49f2afc96395a11d0e43fdb66f1bb2964b537b5faa9ca7f61988e7d7b892189a48c0a4876d397e4e3e21c5c8c22888540a42a5c0025", strArr2);
    }

    public static b a(Scope scope) {
        Objects.requireNonNull(scope, "scope");
        return scope == Scope.API ? c : d;
    }
}
