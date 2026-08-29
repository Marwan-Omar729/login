package com.termux.app.api;

import android.content.Intent;
import android.security.keystore.KeyGenParameterSpec;
import com.termux.app.api.SAFAPI;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeystoreAPI$$ExternalSyntheticLambda0 implements ResultReturner$ResultWriter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Intent f$0;

    public /* synthetic */ KeystoreAPI$$ExternalSyntheticLambda0(int i, Intent intent) {
        this.$r8$classId = i;
        this.f$0 = intent;
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public final void writeResult(PrintWriter printWriter) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int i = this.$r8$classId;
        Intent intent = this.f$0;
        switch (i) {
            case 0:
                String stringExtra = intent.getStringExtra("alias");
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                keyStore.deleteEntry(stringExtra);
                break;
            case 1:
                String stringExtra2 = intent.getStringExtra("alias");
                String stringExtra3 = intent.getStringExtra("algorithm");
                int intExtra = intent.getIntExtra("purposes", 0);
                String[] stringArrayExtra = intent.getStringArrayExtra("digests");
                int intExtra2 = intent.getIntExtra("size", 2048);
                String stringExtra4 = intent.getStringExtra("curve");
                int intExtra3 = intent.getIntExtra("validity", 0);
                KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(stringExtra2, intExtra);
                builder.setDigests(stringArrayExtra);
                if (stringExtra3.equals("RSA")) {
                    builder.setAlgorithmParameterSpec(new RSAKeyGenParameterSpec(intExtra2, RSAKeyGenParameterSpec.F4));
                    builder.setSignaturePaddings("PKCS1");
                }
                if (stringExtra3.equals("EC")) {
                    builder.setAlgorithmParameterSpec(new ECGenParameterSpec(stringExtra4));
                }
                if (intExtra3 > 0) {
                    builder.setUserAuthenticationRequired(true);
                    builder.setUserAuthenticationValidityDurationSeconds(intExtra3);
                }
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(stringExtra3, "AndroidKeyStore");
                keyPairGenerator.initialize(builder.build());
                keyPairGenerator.generateKeyPair();
                break;
            default:
                int i2 = SAFAPI.SAFActivity.$r8$clinit;
                printWriter.println(intent.getDataString());
                break;
        }
    }
}
