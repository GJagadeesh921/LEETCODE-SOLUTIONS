import java.util.*;

class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = buildTrie(words);
        List<String> result = new ArrayList<>();
        int m = board.length, n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dfs(board, i, j, root, result);
            }
        }

        return result;
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();

        for (String word : words) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) {
                    node.children[idx] = new TrieNode();
                }
                node = node.children[idx];
            }
            node.word = word;
        }

        return root;
    }

    private void dfs(char[][] board, int i, int j, TrieNode node, List<String> result) {
        char c = board[i][j];
        if (c == '#' || node.children[c - 'a'] == null) return;

        TrieNode next = node.children[c - 'a'];

        if (next.word != null) {
            result.add(next.word);
            next.word = null;
        }

        board[i][j] = '#';

        if (i > 0) dfs(board, i - 1, j, next, result);
        if (i < board.length - 1) dfs(board, i + 1, j, next, result);
        if (j > 0) dfs(board, i, j - 1, next, result);
        if (j < board[0].length - 1) dfs(board, i, j + 1, next, result);

        board[i][j] = c;
    }
}