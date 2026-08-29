package com.termux.app.api;

import android.content.Intent;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class KeystoreAPI$2 extends ResultReturner$WithInput {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object val$intent;

    public /* synthetic */ KeystoreAPI$2(int i, Object obj) {
        this.$r8$classId = i;
        this.val$intent = obj;
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public final void writeResult(PrintWriter printWriter) throws InterruptedException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        int i = this.$r8$classId;
        Object obj = this.val$intent;
        switch (i) {
            case 0:
                Intent intent = (Intent) obj;
                String stringExtra = intent.getStringExtra("alias");
                String stringExtra2 = intent.getStringExtra("algorithm");
                InputStream inputStream = this.in;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStore.getEntry(stringExtra, null);
                        Signature signature = Signature.getInstance(stringExtra2);
                        signature.initSign(privateKeyEntry.getPrivateKey());
                        signature.update(byteArray);
                        printWriter.write(Base64.encodeToString(signature.sign(), 2));
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                    break;
                }
                break;
            case 1:
                Intent intent2 = (Intent) obj;
                String stringExtra3 = intent2.getStringExtra("alias");
                String stringExtra4 = intent2.getStringExtra("algorithm");
                InputStream inputStream2 = this.in;
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[1024];
                while (true) {
                    int i3 = inputStream2.read(bArr2);
                    if (i3 <= 0) {
                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                        File file = new File(intent2.getStringExtra("signature"));
                        byte[] bArr3 = new byte[(int) file.length()];
                        if (file.length() != new FileInputStream(file).read(bArr3)) {
                            printWriter.println(false);
                        }
                        Signature signature2 = Signature.getInstance(stringExtra4);
                        KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                        keyStore2.load(null);
                        signature2.initVerify(keyStore2.getCertificate(stringExtra3).getPublicKey());
                        signature2.update(byteArray2);
                        printWriter.println(signature2.verify(bArr3));
                    } else {
                        byteArrayOutputStream2.write(bArr2, 0, i3);
                    }
                    break;
                }
                break;
            default:
                SpeechToTextAPI$SpeechToTextService speechToTextAPI$SpeechToTextService = (SpeechToTextAPI$SpeechToTextService) obj;
                while (true) {
                    Object objTake = speechToTextAPI$SpeechToTextService.queueu.take();
                    if (objTake == "") {
                        speechToTextAPI$SpeechToTextService.stopSelf();
                    } else {
                        printWriter.println(objTake);
                    }
                    break;
                }
                break;
        }
    }
}
