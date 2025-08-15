import java.util.HashMap;
import java.util.Scanner;

public class EmojiTranslator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Map letters to emoji letters (A-Z)
        HashMap<Character, String> letterEmojiMap = new HashMap<>();
        letterEmojiMap.put('a', "🅰️");
        letterEmojiMap.put('b', "🅱️");
        letterEmojiMap.put('c', "🌜");
        letterEmojiMap.put('d', "🌛");
        letterEmojiMap.put('e', "🎗️");
        letterEmojiMap.put('f', "🎏");
        letterEmojiMap.put('g', "🌀");
        letterEmojiMap.put('h', "♓");
        letterEmojiMap.put('i', "🎐");
        letterEmojiMap.put('j', "🎷");
        letterEmojiMap.put('k', "🎋");
        letterEmojiMap.put('l', "👢");
        letterEmojiMap.put('m', "〽️");
        letterEmojiMap.put('n', "🎵");
        letterEmojiMap.put('o', "⚽");
        letterEmojiMap.put('p', "🅿️");
        letterEmojiMap.put('q', "🍳");
        letterEmojiMap.put('r', "🌱");
        letterEmojiMap.put('s', "💲");
        letterEmojiMap.put('t', "🌴");
        letterEmojiMap.put('u', "⛎");
        letterEmojiMap.put('v', "✅");
        letterEmojiMap.put('w', "🔱");
        letterEmojiMap.put('x', "❎");
        letterEmojiMap.put('y', "🍸");
        letterEmojiMap.put('z', "⚡");

        System.out.println("💬 Enter a sentence:");
        String input = scanner.nextLine();

        StringBuilder translated = new StringBuilder();

        for (char ch : input.toCharArray()) {
            char lowerChar = Character.toLowerCase(ch);
            if (letterEmojiMap.containsKey(lowerChar)) {
                translated.append(letterEmojiMap.get(lowerChar));
            } else {
                translated.append(ch); // keep spaces, punctuation, etc.
            }
        }

        System.out.println("\n🔁 Emoji Translation:");
        System.out.println(translated.toString());

        scanner.close();
    }
}
