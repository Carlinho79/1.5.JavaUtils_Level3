package level3.app;

public class Main {
    public static void main(String[] args) {
        String key = "1234567890123456"; // 16-byte key for AES-128
        String inputFile = "resources/tree_configured.txt";
        String encryptedFile = "resources/encrypted_tree.aes";
        String decryptedFile = "resources/decrypted_tree.txt";

        try {
            // Encrypt the file
            level3.utils.Encryptor.encryptFile(inputFile, encryptedFile, key);

            // Decrypt the file
            level3.utils.Encryptor.decryptFile(encryptedFile, decryptedFile, key);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
