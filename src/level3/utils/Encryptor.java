package level3.utils;

import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileOutputStream;
import java.security.SecureRandom;

public class Encryptor {

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";

    //Encrypt a file
    public static void encryptFile(String inputFilePath, String outputFilePath, String key) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), ALGORITHM);

        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        IvParameterSpec ivParams = new IvParameterSpec(iv);

        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivParams);

        try (java.io.FileInputStream fis = new java.io.FileInputStream(inputFilePath);
             java.io.FileOutputStream fos = new java.io.FileOutputStream(outputFilePath);
             CipherOutputStream cos = new CipherOutputStream(fos, cipher)) {

            fos.write(iv); // Write IV at the beginning of the file

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                    cos.write(buffer, 0, bytesRead);
            }
        }
        System.out.println("File encrypted successfully." + outputFilePath);
    }

    // Decrypt a file
    public static void decryptFile(String inputFilePath, String outputFilePath, String key) throws Exception {
        try (java.io.FileInputStream fis = new java.io.FileInputStream(inputFilePath)) {
            byte[] iv = new byte[16];
            fis.read(iv); // Read IV from the beginning of the file
            IvParameterSpec ivParams = new IvParameterSpec(iv);

            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, ivParams);

            try (CipherInputStream cis = new CipherInputStream(fis, cipher);
                 java.io.FileOutputStream fos = new FileOutputStream(outputFilePath)) {

                byte[] buffer = new byte[1024];
                int bytesRead;

                while ((bytesRead = cis.read(buffer)) != -1) {
                    fos.write(buffer, 0, bytesRead);
                }
            }
        }
        System.out.println("File decrypted successfully." + outputFilePath);
    }
}
