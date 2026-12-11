package simpleblockchain;

import java.util.ArrayList;

/**
 * Практика 8. Простейший блокчейн: майнинг трех блоков (Proof of Work)
 * и проверка целостности цепочки.
 */
public class SimpleBlockchain {

    public static ArrayList<Block> blockchain = new ArrayList<>();
    public static int difficulty = 4; // Number of leading zeros required

    public static void main(String[] args) {
        // Add Genesis Block (first block has previousHash "0")
        System.out.println("Mining block 1...");
        blockchain.add(new Block("First Block Data", "0"));
        blockchain.get(0).mineBlock(difficulty);
        System.out.println("Block Mined! : " + blockchain.get(0).hash);

        // Add Second Block
        System.out.println("Mining block 2...");
        blockchain.add(new Block("Second Block Data", blockchain.get(blockchain.size() - 1).hash));
        blockchain.get(1).mineBlock(difficulty);
        System.out.println("Block Mined! : " + blockchain.get(1).hash);

        // Add Third Block
        System.out.println("Mining block 3...");
        blockchain.add(new Block("Third Block Data", blockchain.get(blockchain.size() - 1).hash));
        blockchain.get(2).mineBlock(difficulty);
        System.out.println("Block Mined! : " + blockchain.get(2).hash);

        // Validate the blockchain integrity
        System.out.println("\nIs Blockchain Valid? : " + isChainValid());

        // Tamper test: change the data of block 2 after mining
        System.out.println("\nTampering with block 2 data...");
        blockchain.get(1).setData("Second Block Data (changed)");
        System.out.println("Is Blockchain Valid? : " + isChainValid());
    }

    // 3. Chain Validation Algorithm
    public static Boolean isChainValid() {
        Block currentBlock;
        Block previousBlock;
        String hashTarget = new String(new char[difficulty]).replace('\0', '0');

        for (int i = 1; i < blockchain.size(); i++) {
            currentBlock = blockchain.get(i);
            previousBlock = blockchain.get(i - 1);

            // Check if current hash is still valid
            if (!currentBlock.hash.equals(currentBlock.calculateHash())) {
                System.out.println("Current Hashes not equal");
                return false;
            }
            // Check if previous hash matches
            if (!previousBlock.hash.equals(currentBlock.previousHash)) {
                System.out.println("Previous Hashes not equal");
                return false;
            }
            // Check if block was actually mined
            if (!currentBlock.hash.substring(0, difficulty).equals(hashTarget)) {
                System.out.println("This block hasn't been mined");
                return false;
            }
        }
        return true;
    }
}
