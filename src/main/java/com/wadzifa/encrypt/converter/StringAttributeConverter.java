package com.wadzifa.encrypt.converter;

import java.security.Key;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import jakarta.persistence.AttributeConverter;

public class StringAttributeConverter implements AttributeConverter<String, String> {

    private static final String AES = "AES"; // algoritma
    private static final byte[] encryptKey = "this-is-test-key".getBytes(); // harus 16 byte

    private final Cipher encryptionCipher;
    private final Cipher decryptCipher;

    public StringAttributeConverter() throws Exception {
        Key key = new SecretKeySpec(encryptKey, AES);
        encryptionCipher = Cipher.getInstance(AES);
        encryptionCipher.init(Cipher.ENCRYPT_MODE, key);
        decryptCipher = Cipher.getInstance(AES);
        decryptCipher.init(Cipher.DECRYPT_MODE, key);
    }

    // encrypt
    @Override
    public String convertToDatabaseColumn(String attribute) {
        try {
            return Base64.getEncoder().encodeToString(encryptionCipher.doFinal(attribute.getBytes()));
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }

    // decrypt
    @Override
    public String convertToEntityAttribute(String dbData) {
        try {
            return new String(decryptCipher.doFinal(Base64.getDecoder().decode(dbData)));
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
    
}
