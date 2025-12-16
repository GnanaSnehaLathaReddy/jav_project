package src;

import java.util.Base64;//to convert bytes to string and back,

public class XorCipher implements MyCipher {
    private final byte key;

    public XorCipher(byte key) { this.key = key; }

    @Override
    public String encrypt(String data) {
        byte[] bytes = data.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] ^= key;
        }
        return Base64.getEncoder().encodeToString(bytes);
    }

    @Override
    public String decrypt(String data) {
        byte[] bytes = Base64.getDecoder().decode(data);
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] ^= key;
        }
        return new String(bytes);
    }
}
/*Very lightweight encryption.

Uses single byte key.

Reversible with the same key.

Stores data as Base64 string*/ 