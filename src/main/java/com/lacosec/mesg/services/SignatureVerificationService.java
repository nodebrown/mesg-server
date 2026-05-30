package com.lacosec.mesg.services;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Service
public class SignatureVerificationService {


    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";

    /**
     * Verify signed payload
     *
     * @param payload           encrypted message payload
     * @param signatureBase64  base64 signature
     * @param publicKeyBase64  sender public key
     *
     * @return true if signature valid
     */
    public boolean verifySignature(
            String payload,
            String signatureBase64,
            String publicKeyBase64
    ) {

        try {

            PublicKey publicKey = loadPublicKey(publicKeyBase64);

            Signature signature =
                    Signature.getInstance(SIGNATURE_ALGORITHM);

            signature.initVerify(publicKey);

            signature.update(
                    payload.getBytes(StandardCharsets.UTF_8)
            );

            byte[] signatureBytes =
                    Base64.getDecoder()
                            .decode(signatureBase64);

            return signature.verify(signatureBytes);

        } catch (Exception e) {

            return false;
        }
    }

    /**
     * Verify challenge nonce ownership
     */
    public boolean verifyNonceOwnership(
            String nonce,
            String signedNonceBase64,
            String publicKeyBase64
    ) {

        return verifySignature(
                nonce,
                signedNonceBase64,
                publicKeyBase64
        );
    }

    /**
     * Convert Base64 public key into PublicKey object
     */
    private PublicKey loadPublicKey(String publicKeyBase64)
            throws Exception {

        byte[] decoded =
                Base64.getDecoder()
                        .decode(publicKeyBase64);

        X509EncodedKeySpec spec =
                new X509EncodedKeySpec(decoded);

        KeyFactory keyFactory =
                KeyFactory.getInstance("RSA");

        return keyFactory.generatePublic(spec);
    }
}
