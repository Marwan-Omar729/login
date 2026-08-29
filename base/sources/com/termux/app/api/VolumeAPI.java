package com.termux.app.api;

import android.content.Intent;
import android.media.AudioManager;
import android.security.keystore.KeyInfo;
import android.text.TextUtils;
import android.util.JsonWriter;
import android.util.SparseArray;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Enumeration;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class VolumeAPI {
    public static final SparseArray streamMap;

    /* JADX INFO: renamed from: com.termux.app.api.VolumeAPI$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass1 extends SAFAPI {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object val$audioManager;

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.val$audioManager = obj;
        }

        @Override // com.termux.app.api.SAFAPI
        public final void writeJson(JsonWriter jsonWriter) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
            int i = this.$r8$classId;
            int i2 = 0;
            Object obj = this.val$audioManager;
            switch (i) {
                case 0:
                    AudioManager audioManager = (AudioManager) obj;
                    jsonWriter.beginArray();
                    while (true) {
                        SparseArray sparseArray = VolumeAPI.streamMap;
                        if (i2 >= sparseArray.size()) {
                            jsonWriter.endArray();
                            jsonWriter.close();
                        } else {
                            int iKeyAt = sparseArray.keyAt(i2);
                            jsonWriter.beginObject();
                            jsonWriter.name("stream").value((String) sparseArray.get(iKeyAt));
                            jsonWriter.name("volume").value(audioManager.getStreamVolume(iKeyAt));
                            jsonWriter.name("max_volume").value(audioManager.getStreamMaxVolume(iKeyAt));
                            jsonWriter.endObject();
                            i2++;
                        }
                        break;
                    }
                    break;
                case 1:
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    Enumeration<String> enumerationAliases = keyStore.aliases();
                    boolean booleanExtra = ((Intent) obj).getBooleanExtra("detailed", false);
                    jsonWriter.beginArray();
                    while (enumerationAliases.hasMoreElements()) {
                        jsonWriter.beginObject();
                        String strNextElement = enumerationAliases.nextElement();
                        jsonWriter.name("alias").value(strNextElement);
                        KeyStore.Entry entry = keyStore.getEntry(strNextElement, null);
                        if (entry instanceof KeyStore.PrivateKeyEntry) {
                            KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) entry;
                            PrivateKey privateKey = privateKeyEntry.getPrivateKey();
                            String algorithm = privateKey.getAlgorithm();
                            KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(algorithm).getKeySpec(privateKey, KeyInfo.class);
                            PublicKey publicKey = privateKeyEntry.getCertificate().getPublicKey();
                            jsonWriter.name("algorithm").value(algorithm);
                            jsonWriter.name("size").value(keyInfo.getKeySize());
                            if (booleanExtra && (publicKey instanceof RSAPublicKey)) {
                                RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKey;
                                jsonWriter.name("modulus").value(rSAPublicKey.getModulus().toString(16));
                                jsonWriter.name("exponent").value(rSAPublicKey.getPublicExponent().toString(16));
                            }
                            if (booleanExtra && (publicKey instanceof ECPublicKey)) {
                                ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
                                jsonWriter.name("x").value(eCPublicKey.getW().getAffineX().toString(16));
                                jsonWriter.name("y").value(eCPublicKey.getW().getAffineY().toString(16));
                            }
                            jsonWriter.name("inside_secure_hardware").value(keyInfo.isInsideSecureHardware());
                            jsonWriter.name("user_authentication");
                            jsonWriter.beginObject();
                            jsonWriter.name("required").value(keyInfo.isUserAuthenticationRequired());
                            jsonWriter.name("enforced_by_secure_hardware");
                            jsonWriter.value(keyInfo.isUserAuthenticationRequirementEnforcedBySecureHardware());
                            int userAuthenticationValidityDurationSeconds = keyInfo.getUserAuthenticationValidityDurationSeconds();
                            if (userAuthenticationValidityDurationSeconds >= 0) {
                                jsonWriter.name("validity_duration_seconds").value(userAuthenticationValidityDurationSeconds);
                            }
                            jsonWriter.endObject();
                        }
                        jsonWriter.endObject();
                    }
                    jsonWriter.endArray();
                    break;
                default:
                    StringBuilder sb = new StringBuilder("Please grant the following permission");
                    ArrayList arrayList = (ArrayList) obj;
                    sb.append(arrayList.size() > 1 ? "s" : "");
                    sb.append(" (at Settings > Apps > Termux > Permissions) to use this command: ");
                    sb.append(TextUtils.join(", ", arrayList));
                    jsonWriter.beginObject().name("error").value(sb.toString()).endObject();
                    break;
            }
        }
    }

    static {
        SparseArray sparseArray = new SparseArray();
        streamMap = sparseArray;
        sparseArray.append(4, "alarm");
        sparseArray.append(3, "music");
        sparseArray.append(5, "notification");
        sparseArray.append(2, "ring");
        sparseArray.append(1, "system");
        sparseArray.append(0, "call");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onReceive(com.termux.app.TermuxService r4, android.content.Intent r5) {
        /*
            java.lang.String r0 = "audio"
            java.lang.Object r4 = r4.getSystemService(r0)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            java.lang.String r0 = r5.getAction()
            java.lang.String r1 = "set-volume"
            boolean r0 = r1.equals(r0)
            r1 = 0
            if (r0 == 0) goto L96
            java.lang.String r0 = "stream"
            java.lang.String r0 = r5.getStringExtra(r0)
            r2 = 7
            java.util.Objects.checkIndex(r1, r2)
            r2 = -1
            if (r0 != 0) goto L23
            goto L5f
        L23:
            java.lang.String r3 = "alarm"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L2d
            r3 = 4
            goto L60
        L2d:
            java.lang.String r3 = "call"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L37
            r3 = r1
            goto L60
        L37:
            java.lang.String r3 = "notification"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L41
            r3 = 5
            goto L60
        L41:
            java.lang.String r3 = "ring"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L4b
            r3 = 2
            goto L60
        L4b:
            java.lang.String r3 = "system"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L55
            r3 = 1
            goto L60
        L55:
            java.lang.String r3 = "music"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L5f
            r3 = 3
            goto L60
        L5f:
            r3 = r2
        L60:
            if (r3 != r2) goto L79
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r2 = "ERROR: Unknown stream: "
            r4.<init>(r2)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            com.termux.app.api.VolumeAPI$$ExternalSyntheticLambda0 r0 = new com.termux.app.api.VolumeAPI$$ExternalSyntheticLambda0
            r0.<init>(r4, r1)
            com.termux.app.api.SAFAPI.returnData(r5, r0)
            return
        L79:
            java.lang.String r0 = "volume"
            int r2 = r4.getStreamVolume(r3)
            int r0 = r5.getIntExtra(r0, r2)
            int r2 = r4.getStreamMaxVolume(r3)
            if (r0 > 0) goto L8b
            r0 = r1
            goto L8e
        L8b:
            if (r0 < r2) goto L8e
            r0 = r2
        L8e:
            r4.setStreamVolume(r3, r0, r1)
            r4 = 0
            com.termux.app.api.SAFAPI.returnData(r5, r4)
            return
        L96:
            com.termux.app.api.VolumeAPI$1 r0 = new com.termux.app.api.VolumeAPI$1
            r0.<init>(r1, r4)
            com.termux.app.api.SAFAPI.returnData(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.termux.app.api.VolumeAPI.onReceive(com.termux.app.TermuxService, android.content.Intent):void");
    }
}
