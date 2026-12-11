package simpleblockchain;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Date;

/**
 * Блок цепочки: данные, временная метка, nonce, хэш предыдущего блока
 * и собственный хэш SHA-256.
 */
public class Block {
    public String hash;
    public String previousHash;
    private String data;
    private long timeStamp;
    private int nonce; // Number used once for mining
    private int difficulty; // Difficulty the block was mined with

    // Block Constructor
    public Block(String data, String previousHash) {
        this.data = data;
        this.previousHash = previousHash;
        this.timeStamp = new Date().getTime();
        this.hash = calculateHash();
    }

    // 1. Hashing Algorithm (SHA-256)
    public String calculateHash() {
        String input = previousHash + Long.toString(timeStamp) + Integer.toString(nonce) + data;
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));

            // Convert byte array into hexadecimal string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 2. Consensus Algorithm (Proof of Work)
    public void mineBlock(int difficulty) {
        this.difficulty = difficulty;
        // Create a string with difficulty * "0" (e.g., "0000")
        String target = new String(new char[difficulty]).replace('\0', '0');

        // Keep changing nonce until the hash starts with the target number of zeros
        while (!hash.substring(0, difficulty).equals(target)) {
            nonce++;
            hash = calculateHash();
        }
    }

    // Getters and Setter for GUI interaction
    public String getData() { return data; }
    public void setData(String data) { this.data = data; } // Used to simulate tampering
    public int getNonce() { return nonce; }
    public int getDifficulty() { return difficulty; }
    public long getTimeStamp() { return timeStamp; }
}
